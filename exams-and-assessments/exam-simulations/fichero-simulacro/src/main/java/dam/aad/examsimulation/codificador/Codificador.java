package dam.aad.examsimulation.codificador;

public class Codificador {

    private static final int COD = 13;

    public static String codificar(String mensajeACodificar) {

        StringBuilder sb = new StringBuilder();
        for (char c : mensajeACodificar.toCharArray()) {
            sb.append((char) (c + COD));
        }
        return sb.toString();
    }

    public static String desCodificar(String mensajeCodificar) {
        StringBuilder sb = new StringBuilder();
        for (char c : mensajeCodificar.toCharArray()) {
            sb.append((char) (c - COD));
        }
        return sb.toString();
    }
}
