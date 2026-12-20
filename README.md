# Formações da DIO em Kotlin

Solução do [desafio de orientação a objetos da DIO](https://github.com/digitalinnovationone/aprenda-kotlin-com-exemplos-lab). O programa cria duas formações, matricula alunos e imprime a grade, a carga horária e os inscritos de cada turma.

## Como executar

Abra `desafio.kt` em um projeto Kotlin/JVM do IntelliJ IDEA e execute `main`. Outra opção, com o JDK e o compilador Kotlin no PATH, é usar o terminal nesta pasta.

```powershell
kotlinc desafio.kt -include-runtime -d formacoes.jar
java -jar formacoes.jar
```

## Como funciona

- `Nivel` limita a escolha a básico, intermediário ou avançado.
- `ConteudoEducacional` guarda o título e a duração em minutos. O valor padrão é 60.
- `Aluno` tem nome e ID. Dois alunos podem ter o mesmo nome.
- `Formacao` mantém as matrículas em um mapa privado por ID. A matrícula individual retorna um booleano. Em lote, o retorno é o número de novas matrículas.

## Exemplo e testes

Ana entra primeiro na turma de Kotlin. Uma segunda tentativa com o mesmo ID é recusada, mesmo com outro nome. No lote com Ana, Bruno e Clara, apenas dois registros são adicionados. Ana também pode cursar Git.

| Formação | Minutos | Inscritos esperados |
| --- | ---: | --- |
| Kotlin Back-End Developer | 180 | Ana, Bruno, Clara |
| Git e GitHub | 45 | Ana |

Ao executar o programa, nove verificações com `check` cobrem as matrículas, a carga horária e entradas inválidas. Uma falha interrompe a execução. Se todas passarem, a última linha será `Todas as verificações passaram.`
