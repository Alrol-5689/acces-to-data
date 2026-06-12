package dam.aad.simulations.service;

public class AsciiCipher {

    private static final int SHIFT = 3;

    private AsciiCipher() {
    }

    public static String encrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (char character : text.toCharArray()) {
            result.append((char) (character + SHIFT));
        }

        return result.toString();
    }

    public static String decrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (char character : text.toCharArray()) {
            result.append((char) (character - SHIFT));
        }

        return result.toString();
    }
}
