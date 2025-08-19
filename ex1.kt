fun main(args: Array<String>){
    println("Inisra a Massa: ") //Mostra uma mensagem na tela do Usuario
    val massa : Double = readln().toDouble() //Atribui o valor enviado na pelo usuario na varial massa
    println("Insira a Acelereação: ") //Mostra uma mensagem na tela do Usuario
    val aceleracao : Double = readln().toDouble() //Atribui a variavel aceleracao o valor digitado
    println(forca(massa, aceleracao)) //Imprime o retorno da funcao forca
}

fun forca(massa:Double, aceleracao:Double): Double{ //inicializa a funcao forca
    return massa * aceleracao //multiplica os valores dos argumentos passados e retorna
}