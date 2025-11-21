/**
 *
 * @author Bafana Bhuda
 */

package za.ac.tut.encryption;

import za.ac.tut.message.Message;

public class MessageEncryptor {
    public static Message encrypt(Message plainMessage) {
        String plainText = plainMessage.getContent();
        StringBuilder encryptedText = new StringBuilder();
        int shift = 3;

        for (int i = 0; i < plainText.length(); i++) {
            char currentChar = plainText.charAt(i);
            if (Character.isLetter(currentChar)) {
                char base = Character.isLowerCase(currentChar) ? 'a' : 'A';
                currentChar = (char) (((currentChar - base + shift) % 26) + base);
            }
            encryptedText.append(currentChar);
        }
        return new Message(encryptedText.toString());
    }
}