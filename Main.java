
import javax.swing.JFrame;

public class Main {
  public static void main(String[] args) {
    CardLayoutFrame frame = new CardLayoutFrame();

    frame.setTitle("Trivia Game");
    frame.setSize(1200, 900);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
  }
}
