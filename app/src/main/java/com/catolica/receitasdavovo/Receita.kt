package com.catolica.receitasdavovo

/**
 * MODELO DE DADOS: Receita
 * Esta é uma 'data class', que serve apenas para guardar as informações de cada receita.
 * 
 * @property id Identificador único para salvar o progresso de cada receita.
 * @property nome Nome do prato que aparece na lista e na tela de preparo.
 * @property categoria Categoria culinária (Bolo, Salgado, etc.).
 * @property imagemResId ID da imagem que será exibida (no caso, ícone do Android).
 * @property ingredientes Lista de strings com os itens necessários.
 * @property passos Lista de strings com as etapas do modo de preparo.
 */
data class Receita(
    val id: Int,
    val nome: String,
    val categoria: String,
    val imagemResId: Int,
    val ingredientes: ArrayList<String>,
    val passos: ArrayList<String>
)
