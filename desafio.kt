enum class Nivel { BASICO, INTERMEDIARIO, AVANCADO }

data class Aluno(val id: Int, val nome: String) {
    init {
        require(id > 0) { "O ID deve ser positivo." }
        require(nome.isNotBlank()) { "Informe o nome do aluno." }
    }
}

data class ConteudoEducacional(val nome: String, val duracao: Int = 60) {
    init {
        require(nome.isNotBlank()) { "Informe o título do conteúdo." }
        require(duracao > 0) { "A duração em minutos deve ser positiva." }
    }
}

class Formacao(
    val nome: String,
    val nivel: Nivel,
    conteudos: List<ConteudoEducacional>
) {
    private val grade = conteudos.toList()
    private val matriculas = mutableMapOf<Int, Aluno>()

    init {
        require(nome.isNotBlank()) { "Informe o nome da formação." }
        require(grade.isNotEmpty()) { "Inclua pelo menos um conteúdo." }
    }

    val conteudosEducacionais: List<ConteudoEducacional> get() = grade.toList()
    val inscritos: List<Aluno> get() = matriculas.values.toList()
    val cargaHoraria: Long get() = grade.fold(0L) { total, item -> total + item.duracao }

    // O mesmo ID pode participar de outras formações, mas só uma vez nesta.
    fun matricular(aluno: Aluno): Boolean {
        if (aluno.id in matriculas) return false
        matriculas[aluno.id] = aluno
        return true
    }

    fun matricular(vararg alunos: Aluno): Int = alunos.count { matricular(it) }
}

fun main() {
    val kotlin = Formacao("Kotlin Back-End Developer", Nivel.INTERMEDIARIO, listOf(
        ConteudoEducacional("Fundamentos de Kotlin"),
        ConteudoEducacional("Orientação a objetos", 90),
        ConteudoEducacional("Tratamento de exceções", 30)
    ))
    val git = Formacao("Git e GitHub", Nivel.BASICO, listOf(
        ConteudoEducacional("Versionamento com Git", 45)
    ))

    val ana = Aluno(1, "Ana")
    val bruno = Aluno(2, "Bruno")
    val clara = Aluno(3, "Clara")

    check(kotlin.inscritos.isEmpty())
    check(kotlin.matricular(ana))
    check(!kotlin.matricular(ana.copy(nome = "Ana Silva")))
    check(kotlin.matricular(ana, bruno, clara) == 2)
    check(kotlin.inscritos == listOf(ana, bruno, clara))
    check(kotlin.cargaHoraria == 180L)
    check(git.matricular(ana) && git.inscritos == listOf(ana))
    check(runCatching { ConteudoEducacional("Teste", 0) }.exceptionOrNull() is IllegalArgumentException)
    check(runCatching { Formacao("Vazia", Nivel.BASICO, emptyList()) }.exceptionOrNull() is IllegalArgumentException)

    for (curso in listOf(kotlin, git)) {
        println("${curso.nome} (${curso.nivel}) • ${curso.cargaHoraria} min")
        for (item in curso.conteudosEducacionais) println("  - ${item.nome}: ${item.duracao} min")
        println("Inscritos: " + curso.inscritos.joinToString { it.nome })
    }
    println("Todas as verificações passaram.")
}
