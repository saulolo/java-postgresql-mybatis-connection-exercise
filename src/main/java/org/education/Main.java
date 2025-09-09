package org.education;

import org.education.view.ConnectionView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(ConnectionView::new);

    }
}