package com.catolica.receitasdavovo

import android.content.Context
import android.graphics.Paint
import android.os.Bundle
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.catolica.receitasdavovo.databinding.ActivityPrepararBinding

/**
 * ACTIVITY: PrepararActivity
 * Esta tela exibe os detalhes de preparo da receita selecionada.
 */
class PrepararActivity : AppCompatActivity() {

    // Constantes para passar parâmetros via Intent e chaves de SharedPreferences
    companion object {
        const val EXTRA_RECEITA_ID   = "receita_id"
        const val EXTRA_TITULO       = "titulo"
        const val EXTRA_INGREDIENTES = "ingredientes"
        const val EXTRA_PASSOS       = "passos"
        
        // Prefixo para identificar os dados desta receita nas SharedPreferences
        private const val PREFS_PREFIX = "prefs_receita_"
    }

    // Variáveis globais da classe
    private lateinit var binding: ActivityPrepararBinding // Vinculação do layout (ViewBinding)
    private var receitaId: Int = -1                        // ID único para controle de salvamento

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        /**
         * Inicialização do ViewBinding:
         * Infla o XML da tela de preparo.
         */
        binding = ActivityPrepararBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /**
         * REQUISITO: Parâmetros entre Activities (Recuperação de dados)
         * Aqui pegamos as informações que a MainActivity mandou empacotadas na Intent.
         */
        receitaId = intent.getIntExtra(EXTRA_RECEITA_ID, -1) // Pega o ID (padrão -1 se não existir)
        val titulo = intent.getStringExtra(EXTRA_TITULO) ?: "Receita" // Pega o título (padrão "Receita")
        
        // Recupera listas de strings de ingredientes e passos
        @Suppress("UNCHECKED_CAST")
        val ingredientes = intent.getSerializableExtra(EXTRA_INGREDIENTES) as? ArrayList<String> ?: arrayListOf()
        @Suppress("UNCHECKED_CAST")
        val passos = intent.getSerializableExtra(EXTRA_PASSOS) as? ArrayList<String> ?: arrayListOf()

        // Coloca o título da receita no topo da tela
        binding.tvTitulo.text = titulo
        
        /**
         * FUNÇÃO DE VOLTAR: Botão Voltar
         * Utiliza o padrão moderno do Android para voltar à tela anterior usando o OnBackPressedDispatcher.
         */
        binding.btnVoltar.setOnClickListener {
            finish()
        }
        
        // Habilita a seta de voltar nativa caso a ActionBar seja ativada futuramente
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Chama as funções para colocar os textos na tela
        preencherIngredientes(ingredientes)
        preencherPassos(passos)
    }

    /**
     * MÉTODO: preencherIngredientes
     * Cria e adiciona TextViews dinamicamente (pelo código) para cada ingrediente.
     */
    private fun preencherIngredientes(ingredientes: List<String>) {
        ingredientes.forEach { ingrediente ->
            // Cria um novo TextView (objeto de texto do Android)
            val tv = TextView(this).apply {
                text = "• $ingrediente" // Texto com marcador de bolinha
                textSize = 16f         // Tamanho da fonte
                setPadding(0, 4, 0, 4) // Espaçamento interno
            }
            
            // Adiciona o novo texto dentro do layoutIngredientes do XML
            binding.layoutIngredientes.addView(tv)
        }
    }

    /**
     * MÉTODO: preencherPassos
     * Gera os CheckBoxes dinamicamente para cada passo do modo de preparo.
     */
    private fun preencherPassos(passos: List<String>) {
        /**
         * REQUISITO: SharedPreferences (Acesso)
         * O getSharedPreferences() acessa um arquivo interno para salvar dados persistentes (chave-valor).
         * Ele é usado aqui para salvar quais passos o usuário já concluiu.
         */
        val prefs = getSharedPreferences(PREFS_PREFIX + receitaId, Context.MODE_PRIVATE)

        passos.forEachIndexed { index, passo ->
            val chaveStep = "step_$index" // Chave única para cada passo (ex: step_0, step_1)
            
            /**
             * REQUISITO: CheckBox (Criação Dinâmica)
             * O CheckBox é um componente que o usuário pode marcar (V) ou desmarcar.
             */
            val checkBox = CheckBox(this).apply {
                text = passo       // Texto do passo do preparo
                textSize = 16f     // Tamanho da letra
                
                /**
                 * REQUISITO: SharedPreferences (Recuperação)
                 * Carrega do arquivo se este passo já estava marcado (padrão 'false' se não existir).
                 */
                isChecked = prefs.getBoolean(chaveStep, false)
                
                // Aplica o estilo inicial (se estiver marcado, risca o texto)
                aplicarEstiloCheckbox(this, isChecked)

                /**
                 * OnClickListener: Monitora o clique no CheckBox
                 */
                setOnClickListener {
                    val marcado = isChecked // Vê se o usuário acabou de marcar ou desmarcar
                    
                    /**
                     * REQUISITO: SharedPreferences (Salvamento)
                     * Salva o novo estado (marcado ou desmarcado) permanentemente no arquivo.
                     */
                    prefs.edit().putBoolean(chaveStep, marcado).apply()
                    
                    // Aplica efeito visual de riscar ou desriscar o texto
                    aplicarEstiloCheckbox(this, marcado)

                    /**
                     * REQUISITO: Toast (Feedback Visual)
                     * Uma pequena mensagem que aparece por alguns segundos na tela do usuário.
                     */
                    val msg = if (marcado) "Etapa concluída!" else "Etapa desmarcada!"
                    Toast.makeText(this@PrepararActivity, msg, Toast.LENGTH_SHORT).show()
                }
            }
            
            // Adiciona o novo CheckBox dentro do layoutPassos que está no XML (dentro do ScrollView)
            binding.layoutPassos.addView(checkBox)
        }
    }

    /**
     * MÉTODO: aplicarEstiloCheckbox
     * Risca o texto do CheckBox (tachado) se o passo estiver marcado.
     */
    private fun aplicarEstiloCheckbox(checkBox: CheckBox, concluido: Boolean) {
        if (concluido) {
            // Se concluído, adiciona a flag de riscar texto (STRIKE_THRU) e muda a cor para cinza
            checkBox.paintFlags = checkBox.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            checkBox.setTextColor(ContextCompat.getColor(this, android.R.color.darker_gray))
        } else {
            // Se não concluído, remove a flag de riscar texto e volta para preto
            checkBox.paintFlags = checkBox.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            checkBox.setTextColor(ContextCompat.getColor(this, android.R.color.black))
        }
    }

    /**
     * MÉTODO: onSupportNavigateUp
     * Liga a seta nativa de voltar (na ActionBar superior) à ação de voltar nativa do celular.
     */
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}