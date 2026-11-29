public final class ProcessadorTextoTest {
    private ProcessadorTextoTest() {
    }

    public static void main(String[] args) {
        testaMaiusculas();
        testaMinusculas();
        testaEntradasVazias();
        testaEntradasNulas();
        testaMetodosEstaticosDoEnunciado();
        System.out.println("Todos os testes do processador de textos passaram.");
    }

    private static void testaMaiusculas() {
        String resultado = new TudoMaiuscula().converterTexto("Olá, Mundo! 123");

        assertEquals("OLÁ, MUNDO! 123", resultado, "conversão para maiúsculas");
    }

    private static void testaMinusculas() {
        String resultado = new TudoMinuscula().converterTexto("Olá, MUNDO! 123");

        assertEquals("olá, mundo! 123", resultado, "conversão para minúsculas");
    }

    private static void testaEntradasVazias() {
        assertEquals("", new TudoMaiuscula().converterTexto(""), "maiúsculas com texto vazio");
        assertEquals("", new TudoMinuscula().converterTexto(""), "minúsculas com texto vazio");
    }

    private static void testaEntradasNulas() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TudoMaiuscula().converterTexto(null),
                "maiúsculas com entrada nula");
        assertThrows(
                IllegalArgumentException.class,
                () -> new TudoMinuscula().converterTexto(null),
                "minúsculas com entrada nula");
    }

    private static void testaMetodosEstaticosDoEnunciado() {
        assertEquals(
                "PADRÕES DE PROJETO",
                TudoMaiuscula.converterTextoEmMaiusculo("Padrões de Projeto"),
                "método estático de maiúsculas");
        assertEquals(
                "padrões de projeto",
                TudoMinuscula.converterTextoEmMinusculo("Padrões de Projeto"),
                "método estático de minúsculas");
    }

    private static void assertEquals(Object expected, Object actual, String description) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(
                    description + " - esperado: " + expected + ", atual: " + actual);
        }
    }

    private static <T extends Throwable> T assertThrows(
            Class<T> type,
            ThrowingRunnable action,
            String description) {
        try {
            action.run();
        } catch (Throwable exception) {
            if (type.isInstance(exception)) {
                return type.cast(exception);
            }
            throw new AssertionError(
                    description + " - tipo inesperado: " + exception.getClass().getName(),
                    exception);
        }
        throw new AssertionError(description + " - nenhuma exceção foi lançada");
    }

    @FunctionalInterface
    private interface ThrowingRunnable {
        void run();
    }
}
