package mx.pitalla.controldeasistencia;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginJD login = new LoginJD(null, true);
            login.setLocationRelativeTo(null);
            login.setVisible(true);

            if (login.isAutenticado()) {
                MainJF mainWindow = new MainJF(login.getIdUsuario());
                mainWindow.setLocationRelativeTo(null);
                mainWindow.setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }
}