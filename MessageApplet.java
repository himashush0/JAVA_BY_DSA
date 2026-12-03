import javax.swing.JFrame;
import javax.swing.JLabel;

public class MessageApplet {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Java Message");

        JLabel label = new JLabel("Welcome to Java Applet");

        frame.add(label);
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}