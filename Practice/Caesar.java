public class Caesar {
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        
        shift %= 26;

        for (char character : text.toCharArray()) {
            if (Character.isLetter(character)) {
                // Determine starting Unicode value: 'A' (65) for uppercase, 'a' (97) for lowercase
                char base = Character.isUpperCase(character) ? 'A' : 'a';

                int shiftedUnicode = (character - base + shift + 26) % 26 + base;

                result.append((char) shiftedUnicode);
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }
    public static void main(String[] args){
        String message = "Hello, World! Z";
        int shiftKey = 3;

        String encrypted = encrypt(message, shiftKey);
        System.out.println("Encrypted: " + encrypted);

        // Decrypt by passing a negative shift
        String decrypted = encrypt(encrypted, -shiftKey);
        System.out.println("Decrypted: " + decrypted);
    }
}
