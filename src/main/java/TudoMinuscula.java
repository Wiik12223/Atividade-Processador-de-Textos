public final class TudoMinuscula extends ProcessadorTexto {
    @Override
    protected char[] converterCaracteres(char[] caracteres) {
        char[] resultado = caracteres.clone();
        for (int index = 0; index < resultado.length; index++) {
            resultado[index] = Character.toLowerCase(resultado[index]);
        }
        return resultado;
    }

    public static String converterTextoEmMinusculo(String entrada) {
        return new TudoMinuscula().converterTexto(entrada);
    }
}
