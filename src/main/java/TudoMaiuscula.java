public final class TudoMaiuscula extends ProcessadorTexto {
    @Override
    protected char[] converterCaracteres(char[] caracteres) {
        char[] resultado = caracteres.clone();
        for (int index = 0; index < resultado.length; index++) {
            resultado[index] = Character.toUpperCase(resultado[index]);
        }
        return resultado;
    }

    public static String converterTextoEmMaiusculo(String entrada) {
        return new TudoMaiuscula().converterTexto(entrada);
    }
}
