package org.picsariot.gui;

import javax.swing.*;

public class PicsariotFrame extends JFrame {
    private static final int HEIGHT = 800;
    private static final int WIDTH = 1000;
    private static final String TITLE = "picsariot";

    public void init() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setTitle(TITLE);
        setVisible(true);
    }
}
