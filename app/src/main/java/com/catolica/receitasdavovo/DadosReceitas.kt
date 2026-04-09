package com.catolica.receitasdavovo

/**
 * OBJETO: DadosReceitas
 * Funciona como um banco de dados simples para o nosso aplicativo.
 * Contém a lista de todas as receitas disponíveis.
 */
object DadosReceitas {

    /**
     * Lista fixa com 3 receitas principais conforme solicitado.
     * Cada receita possui ID, nome, categoria, imagem e as listas de ingredientes e passos.
     */
    val todas: List<Receita> = listOf(
        // RECEITA 1: Bolo de Cenoura
        Receita(
            id = 1,
            nome = "Bolo de Cenoura",
            categoria = "Bolos",
            imagemResId = android.R.drawable.ic_menu_gallery, // Ícone padrão do Android
            ingredientes = arrayListOf("3 cenouras", "3 ovos", "1 xícara de óleo", "2 xícaras de açúcar", "2 xícaras de farinha"),
            passos = arrayListOf("Bata tudo no liquidificador", "Misture a farinha", "Asse por 40 min")
        ),
        
        // RECEITA 2: Coxinha de Frango
        Receita(
            id = 4,
            nome = "Coxinha de Frango",
            categoria = "Salgados",
            imagemResId = android.R.drawable.ic_menu_gallery,
            ingredientes = arrayListOf("Frango desfiado", "Massa de coxinha", "Óleo para fritar"),
            passos = arrayListOf("Prepare o recheio", "Modele as coxinhas", "Frite em óleo quente")
        ),
        
        // RECEITA 3: Brigadeiro
        Receita(
            id = 10,
            nome = "Brigadeiro",
            categoria = "Doces",
            imagemResId = android.R.drawable.ic_menu_gallery,
            ingredientes = arrayListOf("Leite condensado", "Achocolatado", "Manteiga"),
            passos = arrayListOf("Misture na panela", "Mexa até desgrudar do fundo", "Enrole e passe no granulado")
        )
    )
}