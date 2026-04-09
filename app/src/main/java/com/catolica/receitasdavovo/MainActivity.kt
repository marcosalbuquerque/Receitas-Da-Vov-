package com.catolica.receitasdavovo

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.catolica.receitasdavovo.databinding.ActivityMainBinding

/**
 * CLASSE PRINCIPAL: MainActivity
 * Esta é a tela inicial onde as receitas são listadas.
 * 
 * REQUISITO: ViewBinding
 * O ViewBinding é uma funcionalidade que permite interagir com as views (componentes do XML) de forma segura.
 * Ele gera uma classe de vinculação (ActivityMainBinding) que contém referências diretas a todos os IDs do layout.
 * 
 * REQUISITO: View.OnClickListener
 * A Activity implementa esta interface para poder "escutar" e tratar cliques em seus componentes de forma centralizada.
 */
class MainActivity : AppCompatActivity(), View.OnClickListener {

    // Declaração da variável que guardará a vinculação com o layout XML
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        /**
         * Inicialização do ViewBinding:
         * O inflate() infla o layout (transforma XML em objetos Java/Kotlin) e cria a instância de binding.
         */
        binding = ActivityMainBinding.inflate(layoutInflater)
        
        // Define que a interface visual desta Activity será a raiz do binding (rootLayout do XML)
        setContentView(binding.root)

        /**
         * REQUISITO: View.OnClickListener (Atribuição de Listener)
         * Aqui estamos dizendo para o Android que, quando os botões de card no XML forem clicados,
         * o método onClick(v: View?) desta classe deve ser executado.
         */
        binding.cardBoloCenoura.setOnClickListener(this)
        binding.cardCoxinha.setOnClickListener(this)
        binding.cardBrigadeiro.setOnClickListener(this)
    }

    /**
     * MÉTODO: onClick
     * Este método captura todos os cliques que foram registrados acima com o setOnClickListener.
     */
    override fun onClick(v: View?) {
        // Escolhe o ID da receita com base em qual componente do XML (View) foi tocado
        val receitaId = when (v?.id) {
            R.id.cardBoloCenoura -> 1 // ID para o Bolo de Cenoura
            R.id.cardCoxinha -> 4     // ID para a Coxinha de Frango
            R.id.cardBrigadeiro -> 10  // ID para o Brigadeiro
            else -> 1                  // Padrão caso algo dê errado
        }
        
        /**
         * Busca a receita completa dentro da nossa "lista de dados" (DadosReceitas) 
         * procurando pelo ID que acabamos de identificar.
         */
        val receita = DadosReceitas.todas.find { it.id == receitaId }
        
        // Se a receita foi encontrada, abre a tela de preparo
        if (receita != null) {
            abrirPreparo(receita)
        }
    }

    /**
     * MÉTODO: abrirPreparo
     * Responsável pela transição de telas no Android.
     */
    private fun abrirPreparo(receita: Receita) {
        /**
         * REQUISITO: Parâmetros entre Activities (Intent)
         * A Intent é o objeto usado para iniciar uma nova Activity (PrepararActivity).
         * Os métodos .apply { putExtra(...) } servem para empacotar dados que queremos enviar para a outra tela.
         */
        val intent = Intent(this, PrepararActivity::class.java).apply {
            putExtra(PrepararActivity.EXTRA_RECEITA_ID, receita.id)      // ID para SharedPreferences
            putExtra(PrepararActivity.EXTRA_TITULO, receita.nome)       // Nome do prato
            putExtra(PrepararActivity.EXTRA_INGREDIENTES, receita.ingredientes) // Lista de ingredientes
            putExtra(PrepararActivity.EXTRA_PASSOS, receita.passos)      // Lista de passos do preparo
        }
        
        // Inicia de fato a transição de tela
        startActivity(intent)
    }
}