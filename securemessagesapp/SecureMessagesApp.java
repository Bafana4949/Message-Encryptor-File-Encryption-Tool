/**
 *
 * @author Bafana Bhuda
 */

package securemessagesapp;

import za.ac.tut.ui.SecureMessagesFrame;

public class SecureMessagesApp {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new SecureMessagesFrame();
            }
        });
    }
}
