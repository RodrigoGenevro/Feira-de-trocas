package br.com.unimart.view.components;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.awt.Component;

import javax.swing.JPasswordField;
import javax.swing.JToggleButton;
import javax.swing.SwingUtilities;

import org.junit.jupiter.api.Test;

class PasswordFieldWithToggleTest {

    @Test
    void togglesPasswordVisibilityAndRestoresTheOriginalEchoCharacter() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            JPasswordField passwordField = new JPasswordField();
            char originalEchoChar = passwordField.getEchoChar();
            PasswordFieldWithToggle control = new PasswordFieldWithToggle(passwordField);
            JToggleButton visibilityButton = localizarBotaoVisibilidade(control);

            assertNotNull(visibilityButton);
            assertEquals("Mostrar senha", visibilityButton.getAccessibleContext().getAccessibleName());

            visibilityButton.doClick();
            assertEquals((char) 0, passwordField.getEchoChar());
            assertEquals("Ocultar senha", visibilityButton.getAccessibleContext().getAccessibleName());

            visibilityButton.doClick();
            assertEquals(originalEchoChar, passwordField.getEchoChar());
            assertEquals("Mostrar senha", visibilityButton.getAccessibleContext().getAccessibleName());
        });
    }

    private JToggleButton localizarBotaoVisibilidade(PasswordFieldWithToggle control) {
        for (Component component : control.getComponents()) {
            if (component instanceof JToggleButton button) {
                return button;
            }
        }
        return null;
    }
}
