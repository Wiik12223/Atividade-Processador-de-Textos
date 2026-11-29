# Registro do uso de IA

O enunciado exige que a utilização de IA e os ajustes realizados sejam
documentados. Este arquivo resume o processo aplicado nesta atividade.

## Prompt utilizado

> Seguindo a mesma fórmula das atividades anteriores, leia as instruções do
> PDF e implemente a atividade de Processador de Textos usando Spec Driven
> Development, com commits organizados por etapa.

## Etapas aplicadas

1. Ler a seção “Processador de Textos” do PDF e identificar o algoritmo comum e
   as duas variações.
2. Transformar as regras em uma especificação/tutorial e em critérios de
   aceitação.
3. Criar testes para maiúsculas, minúsculas, acentos, entradas vazias e nulas.
4. Implementar a classe-base Template Method, as subclasses e a demonstração.
5. Compilar, executar os testes e conferir a saída das duas conversões.

## Decisões e ajustes

- O método `converterTexto` ficou `final` na classe-base para impedir que as
  subclasses alterem a ordem extrair -> converter -> juntar.
- `extrairCaracteres` e `juntarCaracteres` foram implementados uma única vez na
  classe-base; somente `converterCaracteres` varia nas subclasses.
- Os métodos estáticos `converterTextoEmMaiusculo` e
  `converterTextoEmMinusculo` foram mantidos para preservar a forma de uso do
  enunciado, delegando internamente ao método template.
- A entrada nula gera erro explícito e a entrada vazia continua válida.
- O array de caracteres é clonado antes da conversão para evitar efeitos
  colaterais na etapa anterior.
- A solução foi mantida compatível com Java 8 e não usa bibliotecas externas.

## Resultado validado

- `TudoMaiuscula` converte corretamente letras, acentos, espaços e pontuação.
- `TudoMinuscula` realiza a conversão equivalente.
- Os testes passam e a demonstração imprime as duas versões.
- O PDF e os artefatos de compilação ficam fora do repositório por meio do
  `.gitignore`.
