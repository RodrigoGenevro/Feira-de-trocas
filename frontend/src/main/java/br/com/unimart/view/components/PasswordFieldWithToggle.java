package br.com.unimart.view.components;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JToggleButton;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import br.com.unimart.util.Theme;

public final class PasswordFieldWithToggle extends JPanel {

    private static final int FIELD_HEIGHT = 34;
    private static final int ICON_SIZE = 18;

    private final char echoChar;

    public PasswordFieldWithToggle(JPasswordField passwordField) {
        super(new BorderLayout());
        echoChar = passwordField.getEchoChar();
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER_COLOR, 1, true),
                new EmptyBorder(0, 5, 0, 5)
        ));
        setPreferredSize(new Dimension(100, FIELD_HEIGHT));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, FIELD_HEIGHT));
        setAlignmentX(LEFT_ALIGNMENT);

        passwordField.setBorder(new EmptyBorder(5, 10, 5, 0));
        passwordField.setBackground(Color.WHITE);
        add(passwordField, BorderLayout.CENTER);

        JToggleButton visibilityButton = new JToggleButton();
        visibilityButton.setIcon(new EyeIcon(false));
        visibilityButton.setSelectedIcon(new EyeIcon(true));
        visibilityButton.setToolTipText("Mostrar senha");
        visibilityButton.getAccessibleContext().setAccessibleName("Mostrar senha");
        visibilityButton.setFocusable(true);
        visibilityButton.setFocusPainted(false);
        visibilityButton.setBorderPainted(false);
        visibilityButton.setContentAreaFilled(false);
        visibilityButton.setPreferredSize(new Dimension(28, FIELD_HEIGHT));
        visibilityButton.addActionListener(event -> {
            boolean visible = visibilityButton.isSelected();
            passwordField.setEchoChar(visible ? (char) 0 : echoChar);
            String accessibleName = visible ? "Ocultar senha" : "Mostrar senha";
            visibilityButton.setToolTipText(accessibleName);
            visibilityButton.getAccessibleContext().setAccessibleName(accessibleName);
        });
        add(visibilityButton, BorderLayout.EAST);
    }

    private static final class EyeIcon implements Icon {

        private final boolean visible;

        private EyeIcon(boolean visible) {
            this.visible = visible;
        }

        @Override
        public void paintIcon(Component component, Graphics graphics, int x, int y) {
            Graphics2D graphics2D = (Graphics2D) graphics.create();
            graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics2D.setColor(Theme.TEXT_MUTED);
            graphics2D.setStroke(new BasicStroke(1.5f));

            Path2D eye = new Path2D.Double();
            eye.moveTo(x + 1, y + ICON_SIZE / 2.0);
            eye.curveTo(x + 5, y + 2, x + 13, y + 2, x + ICON_SIZE - 1, y + ICON_SIZE / 2.0);
            eye.curveTo(x + 13, y + ICON_SIZE - 2, x + 5, y + ICON_SIZE - 2, x + 1, y + ICON_SIZE / 2.0);
            graphics2D.draw(eye);
            graphics2D.draw(new Ellipse2D.Double(x + 6.5, y + 6.5, 5, 5));

            if (!visible) {
                graphics2D.setStroke(new BasicStroke(1.8f));
                graphics2D.drawLine(x + 3, y + ICON_SIZE - 1, x + ICON_SIZE - 3, y + 1);
            }
            graphics2D.dispose();
        }

        @Override
        public int getIconWidth() {
            return ICON_SIZE;
        }

        @Override
        public int getIconHeight() {
            return ICON_SIZE;
        }
    }
}
