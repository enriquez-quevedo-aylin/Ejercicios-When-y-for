//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   val numero = 2
    when (numero) {
        1 -> print("Lunes")
        2 ->print("Martes ")
        3 ->print("Miercoles")
        else -> print("Dia invalido")
    }

    println("\n")
    val calificaccion =  7
    when (calificaccion) {
        18 -> print("Excelente ")
        9-> print("Muy bien")
        8 -> print("Bien")
        else -> print("Reprobado")
    }

    println("\n")
    val semaforo = "azul"
    when (semaforo) {
        "rojo" ->println("Alto")
        "amarillo"->println("Precaucion")
        "verde"->println("Avanza")
        else-> println("Color invalido")
    }

    println("\n")
    val usuario = "hola"
    when (semaforo) {
        "admin" ->println("Acceso total")
        "user"->println("Accesolimitado")
        "invitado"->println("Solo lectura ")
        else-> println("Rol desconocido")
    }

    println("\n")
    for (i in 1..5) {
        print("$i \n")
    }

    for (i in 1..3) {
        print("HOla kotlin \n")
    }

    val nombres = arrayOf("Ana", "Luis", "Carlos")
    for (i in nombres) {
        print("$i \n")
    }

    val numeros = arrayOf(10, 20, 30)
    for (i in 0 until numeros.size) {
        print("indice $i\n")
    }
}