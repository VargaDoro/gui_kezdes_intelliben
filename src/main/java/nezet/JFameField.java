package nezet;

import javax.swing.*;

public class JFameField {
    private JFrame frame;

    public JFameField() {
        this.frame = new JFrame("gui 2: \"gyerek\" ablak");
        frame.setSize(400,500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JButton b = new JButton("Klikk");
        frame.add(b);

        b.addActionListener((e) -> {
            onKlikk();
        });
    }

    public void mutat(){
        frame.setVisible(true);
    }

    private void onKlikk() {
        JOptionPane.showMessageDialog(frame, "kattintottál gui 2-ben");
    }

}
