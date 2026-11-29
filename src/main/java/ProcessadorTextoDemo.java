public final class ProcessadorTextoDemo {
    private ProcessadorTextoDemo() {
    }

    public static void main(String[] args) {
        String texto = "Padrões de Projeto";
        System.out.println(TudoMaiuscula.converterTextoEmMaiusculo(texto));
        System.out.println(TudoMinuscula.converterTextoEmMinusculo(texto));
    }
}
