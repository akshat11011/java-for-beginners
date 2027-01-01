public class SecretCode {
    static String shift(String text, int by) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                // 0 to 25, moved along, wrapping round from Z to A
                int position = (c - 'A' + by + 26) % 26;
                c = (char) ('A' + position);
            }
            result += c;
        }
        return result;
    }

    public static void main(String[] args) {
        String secret = shift("JAVA IS FUN", 1);
        System.out.println("Secret: " + secret);
        System.out.println("Decoded: " + shift(secret, -1));
    }
}
