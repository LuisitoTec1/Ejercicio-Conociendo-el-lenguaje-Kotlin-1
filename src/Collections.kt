//Ejercicio 1
fun main() {
    val greenNumbers = listOf(1, 4, 23)
    val redNumbers = listOf(17, 2)
    val totalCount = greenNumbers.count() + redNumbers.count()
    println(totalCount)
}
/*
    obtenemos el tamaño de las listas
    y los sumamos e imprimimos
 */

//Ejercicio 2
fun main() {
    val SUPPORTED = setOf("HTTP", "HTTPS", "FTP")
    val requested = "smtp"
    val isSupported = requested.uppercase() in SUPPORTED
    println("Support for $requested: $isSupported")
}
/*
    preguntamos si request se encuentra en el set
    y regresamos un valor booleano
 */
//Ejercicio 3
fun main() {
    val number2word = mapOf(1 to "one", 2 to "two", 3 to "three")
    val n = 2
    println("$n is spelt as '${number2word[n]}'")
}
/*  El mapa esta compuesto por Claves y Valores
    donde 1 es la clave y "one" es lo que vale clave

 */