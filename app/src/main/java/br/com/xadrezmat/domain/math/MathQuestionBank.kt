package br.com.xadrezmat.domain.math

data class MathQuestion(val id: String, val grade: Int, val title: String, val question: String, val answer: Int, val explanation: String)

object MathQuestionBank {
    val questions = listOf(
        MathQuestion("1a",1,"Casas do tabuleiro","Quantas casas há em uma fileira do tabuleiro?",8,"Cada fileira tem 8 casas."),
        MathQuestion("1b",1,"Contando peças","Você tem 2 torres e 2 cavalos. Quantas peças são?",4,"2 + 2 = 4."),
        MathQuestion("1c",1,"Passos da torre","A torre anda 3 casas e depois 2. Quantas casas percorreu?",5,"3 + 2 = 5."),
        MathQuestion("2a",2,"Contagem","Quantas casas existem em duas fileiras completas?",16,"8 + 8 = 16."),
        MathQuestion("2b",2,"Subtração","De 8 peões, 3 foram capturados. Quantos restam?",5,"8 - 3 = 5."),
        MathQuestion("2c",2,"Peças","Cada lado começa com 8 peões. Quantos peões há ao todo?",16,"8 + 8 = 16."),
        MathQuestion("3a",3,"Multiplicação","Quantas casas existem em 4 fileiras de 8 casas?",32,"4 × 8 = 32."),
        MathQuestion("3b",3,"Divisão","Divida as 64 casas em 8 fileiras iguais. Quantas casas por fileira?",8,"64 ÷ 8 = 8."),
        MathQuestion("3c",3,"Peões","Quatro jogadores têm 8 peões cada. Quantos peões?",32,"4 × 8 = 32."),
        MathQuestion("4a",4,"Área","Qual é a área, em unidades quadradas, de um tabuleiro 8 por 8?",64,"8 × 8 = 64."),
        MathQuestion("4b",4,"Perímetro","Qual é o perímetro de um quadrado de lado 8 unidades?",32,"4 × 8 = 32."),
        MathQuestion("4c",4,"Diagonal","Quantas casas há na diagonal a1–h8, contando as pontas?",8,"Uma diagonal principal tem 8 casas."),
        MathQuestion("5a",5,"Frações","Metade das 64 casas do tabuleiro corresponde a quantas casas?",32,"64 ÷ 2 = 32."),
        MathQuestion("5b",5,"Frações","Um quarto das 64 casas corresponde a quantas casas?",16,"64 ÷ 4 = 16."),
        MathQuestion("5c",5,"Porcentagem","25% das 64 casas são quantas casas?",16,"25% = 1/4; 64 ÷ 4 = 16."),
        MathQuestion("6a",6,"Coordenadas","Da casa b2 até b7, quantas casas de deslocamento vertical?",5,"7 - 2 = 5."),
        MathQuestion("6b",6,"Inteiros","Uma peça sai da coluna 2 e vai à coluna 6. Qual é a variação positiva?",4,"6 - 2 = 4."),
        MathQuestion("6c",6,"Geometria","Quantos quadrados 2 × 2 cabem sem sobreposição no tabuleiro 8 × 8?",16,"4 por linha × 4 por coluna = 16."),
        MathQuestion("7a",7,"Proporção","Se 3 desafios rendem 30 pontos, quantos pontos rendem 5 desafios iguais?",50,"Cada desafio vale 10 pontos."),
        MathQuestion("7b",7,"Expressões","Uma torre vale 5 pontos. Quanto valem 2 torres e 1 peão de 1 ponto?",11,"2 × 5 + 1 = 11."),
        MathQuestion("7c",7,"Equação","Se 2x + 4 = 16, qual é o valor de x?",6,"2x = 12; x = 6."),
        MathQuestion("8a",8,"Equações","Resolva 3x - 5 = 16.",7,"3x = 21; x = 7."),
        MathQuestion("8b",8,"Sequências","Uma sequência de pontos é 2, 5, 8, 11. Qual o próximo termo?",14,"Aumenta de 3 em 3."),
        MathQuestion("8c",8,"Probabilidade","Entre 8 casas da primeira fileira, 2 estão marcadas. Qual a porcentagem marcada?",25,"2/8 = 1/4 = 25%."),
        MathQuestion("9a",9,"Funções","Se f(x) = 2x + 3, quanto vale f(5)?",13,"2 × 5 + 3 = 13."),
        MathQuestion("9b",9,"Contagem","Quantos pares ordenados (linha,coluna) existem em um tabuleiro 8 × 8?",64,"8 × 8 = 64."),
        MathQuestion("9c",9,"Equação quadrática","Qual é a raiz positiva de x² - 9 = 0?",3,"x² = 9; x = 3 ou -3.")
    )
    fun forGrade(grade: Int): List<MathQuestion> = questions.filter { it.grade == grade }
}
