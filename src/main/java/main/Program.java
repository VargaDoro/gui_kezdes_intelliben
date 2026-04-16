package main;

import nezet.JFameField;
import nezet.JFrameExtends;

import javax.swing.*;

public class Program {
    public static void main(String[] args) {
        //lamda kifejezessel
        SwingUtilities.invokeLater(() -> {
            new JFrameExtends().setVisible(true);
            new JFameField().mutat();
        });

        //hosszabb legeneralva
//        SwingUtilities.invokeLater(new Runnable() {
//            @Override
//            public void run() {
//                new JFrameExtends().setVisible(true);
//            }
//        });
    }
}
