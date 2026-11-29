public abstract class ProcessadorTexto {
    /**
     * Método template: define a ordem fixa do algoritmo de conversão.
     */
    public final String converterTexto(String entrada) {
        if (entrada == null) {
            throw new IllegalArgumentException("O texto de entrada não pode ser nulo");
        }

        char[] caracteres = extrairCaracteres(entrada);
        char[] caracteresConvertidos = converterCaracteres(caracteres);
        return juntarCaracteres(caracteresConvertidos);
    }

    protected final char[] extrairCaracteres(String texto) {
        return texto.toCharArray();
    }

    protected abstract char[] converterCaracteres(char[] caracteres);

    protected final String juntarCaracteres(char[] caracteres) {
        return new String(caracteres);
    }
}
