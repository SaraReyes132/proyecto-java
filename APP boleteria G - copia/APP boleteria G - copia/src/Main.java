import gui.LoginDialog;
import gui.VentanaPrincipal;
import logic.SistemaBoleteria;

public class Main {
    public static void main(String[] args) {
        SistemaBoleteria sistema = new SistemaBoleteria();

        // 1. Abrir Login
        LoginDialog login = new LoginDialog(sistema);
        login.setVisible(true);

        // 2. Si se logueó, abrir principal
        if (sistema.obtenerUsuarioActual() != null) {
            VentanaPrincipal ventana = new VentanaPrincipal(sistema);
            ventana.setVisible(true);
        }
    }
}