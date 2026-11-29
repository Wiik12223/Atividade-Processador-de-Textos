# Tutorial - Processador de Textos com Template Method

Este tutorial mostra, passo a passo, como resolver a atividade de Processador
de Textos usando o padrão de projeto Template Method.

## 1. Entenda o problema

Existem dois processadores que fazem praticamente o mesmo algoritmo:

1. extrair os caracteres da entrada;
2. converter os caracteres;
3. juntar os caracteres novamente em uma `String`.

A única diferença é a etapa 2: um processador converte para maiúsculas e o
outro para minúsculas. Repetir o algoritmo completo nas duas classes aumenta a
duplicação e dificulta a manutenção.

O Template Method resolve isso colocando o algoritmo fixo em uma classe-base e
deixando a etapa variável para as subclasses.

```text
ProcessadorTexto.converterTexto()
    1. extrairCaracteres()
    2. converterCaracteres()  <- varia na subclasse
    3. juntarCaracteres()
```

## 2. Crie a classe abstrata

Crie `ProcessadorTexto` para representar o esqueleto do algoritmo.

O método `converterTexto` deve ser `final`, pois as subclasses não podem alterar
a ordem das etapas. Os métodos de extração e junção são comuns e podem ser
implementados na classe-base. A conversão é o hook abstrato:

```java
public abstract class ProcessadorTexto {
    public final String converterTexto(String entrada) {
        char[] caracteres = extrairCaracteres(entrada);
        char[] convertidos = converterCaracteres(caracteres);
        return juntarCaracteres(convertidos);
    }

    protected final char[] extrairCaracteres(String texto) {
        return texto.toCharArray();
    }

    protected abstract char[] converterCaracteres(char[] chars);

    protected final String juntarCaracteres(char[] chars) {
        return new String(chars);
    }
}
```

Antes de extrair os caracteres, trate uma entrada nula com uma exceção clara.
Uma entrada vazia, por outro lado, é válida e deve resultar em uma string vazia.

## 3. Implemente a conversão para maiúsculas

`TudoMaiuscula` herda o algoritmo e implementa somente o hook:

```java
public final class TudoMaiuscula extends ProcessadorTexto {
    @Override
    protected char[] converterCaracteres(char[] chars) {
        char[] resultado = chars.clone();
        for (int i = 0; i < resultado.length; i++) {
            resultado[i] = Character.toUpperCase(resultado[i]);
        }
        return resultado;
    }

    public static String converterTextoEmMaiusculo(String entrada) {
        return new TudoMaiuscula().converterTexto(entrada);
    }
}
```

O clone evita modificar o array recebido pela etapa anterior.

## 4. Implemente a conversão para minúsculas

`TudoMinuscula` tem a mesma estrutura, mas usa `Character.toLowerCase`:

```java
public final class TudoMinuscula extends ProcessadorTexto {
    @Override
    protected char[] converterCaracteres(char[] chars) {
        char[] resultado = chars.clone();
        for (int i = 0; i < resultado.length; i++) {
            resultado[i] = Character.toLowerCase(resultado[i]);
        }
        return resultado;
    }

    public static String converterTextoEmMinusculo(String entrada) {
        return new TudoMinuscula().converterTexto(entrada);
    }
}
```

Os métodos estáticos preservam a forma de uso apresentada no enunciado, mas a
execução real passa pelo método template da classe-base.

## 5. Relacione a solução ao código original

Os métodos que estavam vazios no enunciado foram distribuídos assim:

| Método original | Solução com Template Method |
| --- | --- |
| `extrairCaracteres` | implementado uma única vez na classe-base |
| `converterCaracteresEmMaiusculo` | hook de `TudoMaiuscula` |
| `converterCaracteresEmMinusculo` | hook de `TudoMinuscula` |
| `juntarCaracteresAgoraMaisculo` | implementado uma única vez na classe-base |
| `juntarCaracteresAgoraMinusculo` | implementado uma única vez na classe-base |

Isso unifica os passos repetidos sem remover as duas funcionalidades pedidas.

## 6. Crie a demonstração

Crie `ProcessadorTextoDemo` com `main()`:

```java
public class ProcessadorTextoDemo {
    public static void main(String[] args) {
        String texto = "Padrões de Projeto";
        System.out.println(TudoMaiuscula.converterTextoEmMaiusculo(texto));
        System.out.println(TudoMinuscula.converterTextoEmMinusculo(texto));
    }
}
```

Saída esperada:

```text
PADRÕES DE PROJETO
padrões de projeto
```

## 7. Crie os testes

Use uma classe executável sem dependências externas para verificar:

1. conversão completa para maiúsculas;
2. conversão completa para minúsculas;
3. preservação de espaços, pontuação e acentos;
4. entrada vazia;
5. rejeição de entrada nula;
6. uso dos métodos estáticos apresentados no enunciado.

Os testes devem chamar tanto os métodos estáticos quanto o método template por
meio das subclasses. Assim, comprovam o comportamento final e a reutilização do
algoritmo comum.

## 8. Compile e execute

Abra o PowerShell na raiz do repositório:

```powershell
java -version
javac -version
New-Item -ItemType Directory -Force out
$files = Get-ChildItem .\src -Recurse -Filter *.java
javac --release 8 -encoding UTF-8 -d .\out $files.FullName
```

Se o `javac` for Java 8 e não reconhecer `--release`, remova essa opção do
comando de compilação.

Execute os testes:

```powershell
java -cp .\out ProcessadorTextoTest
```

Execute a demonstração:

```powershell
java -cp .\out ProcessadorTextoDemo
```

## 9. Checklist de aceitação

- [ ] Existe uma classe-base abstrata para o algoritmo comum.
- [ ] O método template mantém a ordem extrair -> converter -> juntar.
- [ ] O método template não pode ser sobrescrito.
- [ ] `TudoMaiuscula` converte todos os caracteres para maiúsculas.
- [ ] `TudoMinuscula` converte todos os caracteres para minúsculas.
- [ ] Os métodos que estavam vazios foram implementados.
- [ ] Entradas vazias funcionam e entradas nulas geram erro claro.
- [ ] Existe uma classe com `main()` demonstrando as duas conversões.
- [ ] Os testes passam sem bibliotecas externas.

## 10. Fluxo de Spec Driven Development

Organize a evolução em commits curtos:

1. especificação/tutorial e critérios de aceitação;
2. testes para maiúsculas, minúsculas e entradas-limite;
3. classe-base, subclasses e demonstração;
4. README, registro do uso da IA e exclusão de artefatos locais.

O histórico final deve deixar claro como a duplicação original foi substituída
por um algoritmo comum com uma etapa variável.
