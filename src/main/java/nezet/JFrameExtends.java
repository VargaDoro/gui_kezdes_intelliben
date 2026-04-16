package nezet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JFrameExtends extends JFrame {
    public JFrameExtends() {
        setTitle("gui 1: fő ablak");
        setSize(400,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton b = new JButton("Klikk");
        add(b);

        //lamda - jo a sima  this
//        b.addActionListener((e) -> {
//            JOptionPane.showMessageDialog(this, "kattintottál");
//        });

        //meg rovidebb lamda metodussal
        b.addActionListener((e) -> {
            onKlikk();
        });

        //hossszan esseménykezelővel
//        b.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                JOptionPane.showMessageDialog(JFrameExtends.this, "kattintottál");
//            }
//        });
    }

    private void onKlikk() {
        JOptionPane.showMessageDialog(this, "kattintottál gui 1-ben");
    }
}
