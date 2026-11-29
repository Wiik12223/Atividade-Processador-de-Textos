# Atividade - Processador de Textos

Solução da atividade de Processador de Textos da Lista Avaliativa II de Padrões
de Projetos Orientados a Objetos. A implementação usa o padrão Template Method
para compartilhar o algoritmo e variar somente a conversão dos caracteres.

## Estrutura

- `specs/processador-textos.md`: tutorial, fluxo e critérios de aceitação.
- `src/main/java`: classe-base, subclasses e demonstração.
- `src/test/java`: testes executáveis sem dependências externas.
- `docs/uso-ia.md`: registro do uso da IA e das decisões de implementação.

## Como executar

A solução usa somente a biblioteca padrão e é compatível com Java 8 ou
superior. Execute a partir da raiz do repositório:

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem .\src -Recurse -Filter *.java
javac --release 8 -encoding UTF-8 -d .\out $files.FullName
java -cp .\out ProcessadorTextoTest
java -cp .\out ProcessadorTextoDemo
```

Se o `javac` for Java 8 e não reconhecer `--release`, remova essa opção do
comando de compilação.

A demonstração imprime uma linha em maiúsculas e outra em minúsculas:

```text
PADRÕES DE PROJETO
padrões de projeto
```
