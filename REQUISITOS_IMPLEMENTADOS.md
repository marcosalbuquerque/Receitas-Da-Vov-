# Requisitos Implementados - Receitas da Vovó (Versão Atualizada)

Este documento detalha como cada um dos 11 requisitos técnicos obrigatórios foi implementado no código final do aplicativo "Receitas da Vovó".

---

## 1. LinearLayout
*   **O que é:** Um ViewGroup que alinha seus filhos em uma única direção (horizontal ou vertical).
*   **Como foi usado:** Serve como a estrutura principal de todas as telas. Na `MainActivity`, organiza o cabeçalho e a lista de receitas verticalmente. Na `PrepararActivity`, organiza as seções de ingredientes e modo de preparo.
*   **Localização:** `activity_main.xml` e `activity_preparar.xml`.

## 2. ScrollView
*   **O que é:** Um contêiner que permite a rolagem vertical de uma única view filha.
*   **Como foi usado:** Envolve a lista de receitas na tela principal e o conteúdo detalhado na tela de preparo, garantindo que o usuário consiga ler toda a receita mesmo em telas pequenas.
*   **Localização:** `activity_main.xml` e `activity_preparar.xml`.

## 3. CheckBox
*   **O que é:** Um componente de interface que permite ao usuário marcar/desmarcar opções.
*   **Como foi usado:** Os passos do modo de preparo são gerados como CheckBoxes dinâmicos. Ao marcar um passo, o aplicativo risca o texto visualmente para indicar conclusão.
*   **Localização:** `PrepararActivity.kt` (geração via código).

## 4. HorizontalScrollView
*   **O que é:** Um contêiner que permite a rolagem horizontal de seu conteúdo.
*   **Como foi usado:** Localizado no topo da tela principal, permitindo que o usuário deslize para o lado para ver todas as categorias de pratos disponíveis.
*   **Localização:** `activity_main.xml`.

## 5. ImageView
*   **O que é:** Componente para exibição de imagens ou ícones.
*   **Como foi usado:** Inserido dentro de cada card de receita na tela principal para exibir a ilustração do prato (atualmente usando o ícone padrão `ic_menu_gallery`).
*   **Localização:** `activity_main.xml`.

## 6. Parâmetros entre Activities (Intent)
*   **O que é:** Mecanismo para abrir novas telas e transferir dados entre elas.
*   **Como foi usado:** A `MainActivity` envia o ID, Título, Ingredientes e Passos da receita selecionada através de uma `Intent`. A `PrepararActivity` recebe esses dados para montar a tela corretamente.
*   **Localização:** `MainActivity.kt` (envio) e `PrepararActivity.kt` (recebimento).

## 7. View.OnClickListener
*   **O que é:** Interface que captura eventos de toque do usuário.
*   **Como foi usado:** A `MainActivity` implementa esta interface para tratar os cliques nos cards de receita. Na `PrepararActivity`, é usado para o botão de "Voltar" e para os CheckBoxes.
*   **Localização:** `MainActivity.kt` e `PrepararActivity.kt`.

## 8. Toast
*   **O que é:** Pequena mensagem de feedback que aparece e desaparece automaticamente.
*   **Como foi usado:** Exibido sempre que o usuário marca ou desmarca um passo da receita, confirmando a ação com mensagens como "Etapa concluída!".
*   **Localização:** `PrepararActivity.kt`.

## 9. RelativeLayout
*   **O que é:** Contêiner que posiciona elementos de forma relativa uns aos outros.
*   **Como foi usado:** Utilizado para criar o design de cada "card" de receita na lista, permitindo alinhar a imagem à esquerda e o texto ao centro do card de forma precisa.
*   **Localização:** `activity_main.xml`.

## 10. ViewBinding
*   **O que é:** Funcionalidade que gera classes para acessar os componentes do XML de forma segura e rápida.
*   **Como foi usado:** Substitui o antigo `findViewById`, permitindo acessar botões e textos diretamente através do objeto `binding` em ambas as Activities.
*   **Localização:** `MainActivity.kt` e `PrepararActivity.kt`.

## 11. SharedPreferences
*   **O que é:** API para salvar pequenos dados de forma permanente no celular.
*   **Como foi usado:** Salva o estado (marcado ou não) de cada CheckBox. Assim, se o usuário fechar o aplicativo e voltar depois, o progresso da receita continuará salvo.
*   **Localização:** `PrepararActivity.kt`.
