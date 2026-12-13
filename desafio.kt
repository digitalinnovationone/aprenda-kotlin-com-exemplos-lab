enum class Nivel { BASICO, INTERMEDIARIO, AVANCADO }

class Usuario(val nome: String, val nivel: Nivel)

data class ConteudoEducacional(var nome: String, val duracao: Int = 60)

data class Formacao(
    val nome: String,
    val nivel: Nivel,
    var conteudos: List<ConteudoEducacional>
) {
    val inscritos = mutableListOf<Usuario>()

    fun matricular(usuario: Usuario) {
        if (inscritos.any { it.nome == usuario.nome }) {
            println("${usuario.nome} já está matriculado na formação $nome.")
            return
        }
        inscritos.add(usuario)
        println("${usuario.nome} foi matriculado na formação $nome.")
    }

    val cargaHorariaTotal: Int
        get() = conteudos.sumOf { it.duracao }
}

fun main() {
    val htmlBasico = ConteudoEducacional("HTML Básico", 120)
    val cssBasico = ConteudoEducacional("CSS Básico", 90)
    val kotlinBasico = ConteudoEducacional("Kotlin Básico")

    val formacaoWeb = Formacao(
        "Desenvolvimento Web",
        Nivel.BASICO,
        listOf(htmlBasico, cssBasico, kotlinBasico)
    )

    val usuario1 = Usuario("Alice", Nivel.BASICO)
    val usuario2 = Usuario("Bob", Nivel.INTERMEDIARIO)
    val usuario3 = Usuario("Charlie", Nivel.AVANCADO)

    formacaoWeb.matricular(usuario1)
    formacaoWeb.matricular(usuario2)
    formacaoWeb.matricular(usuario3)
    formacaoWeb.matricular(usuario1) // matrícula duplicada é ignorada

    println("Usuários inscritos na formação ${formacaoWeb.nome} (Nível: ${formacaoWeb.nivel}):")
    for (usuario in formacaoWeb.inscritos) {
        println("- ${usuario.nome} (Nível: ${usuario.nivel})")
    }
    println("Carga horária total: ${formacaoWeb.cargaHorariaTotal} minutos")
}
