package pe.edu.upeu.asistencia.control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import pe.edu.upeu.asistencia.modelo.Usuario;
import pe.edu.upeu.asistencia.servicio.UsuarioService;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class AsistenciaController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtDni;
    @FXML private Label lblResultado;
    @FXML private TextArea txtAreaUsuarios;

    @Autowired
    private UsuarioService usuarioService;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @FXML
    public void initialize() {
        cargarUsuarios();
    }


    @FXML
    private void enviarDatos(ActionEvent event) {
        String nombre = txtNombre.getText().trim();
        String codigo = txtCodigo.getText().trim();
        String dni = txtDni.getText().trim();

        if(nombre.isEmpty() || codigo.isEmpty() || dni.isEmpty()) {
            lblResultado.setText("Por favor, complete todos los campos.");
            lblResultado.setStyle("-fx-text-fill: red;");
            return;
        }

        Usuario usuario = usuarioService.login(nombre, dni, codigo);

        if(usuario != null) {
            lblResultado.setText("✅ Bienvenido " + usuario.getNombre());
            lblResultado.setStyle("-fx-text-fill: green;");


            try {
                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/fxml/main_participante.fxml"));
                javafx.scene.Parent root = loader.load();


                javafx.stage.Stage stage = (javafx.stage.Stage) txtNombre.getScene().getWindow();

                stage.getScene().setRoot(root);
                stage.setTitle("Participante - " + usuario.getNombre());
            } catch (Exception e) {
                e.printStackTrace();
                lblResultado.setText("Error al cargar la pantalla de participante");
                lblResultado.setStyle("-fx-text-fill: red;");
            }

        } else {
            lblResultado.setText(" Usuario no encontrado o credenciales incorrectas");
            lblResultado.setStyle("-fx-text-fill: red;");
        }


        txtNombre.clear();
        txtCodigo.clear();
        txtDni.clear();
    }


    private void cargarUsuarios() {
        txtAreaUsuarios.clear();


        List<Usuario> lista = usuarioService.obtenerTodosUsuarios();

        for (Usuario u : lista) {


            txtAreaUsuarios.appendText(
                    "Nombre: " + u.getNombre() +
                            ", Código: " + u.getCodigo() +
                            ", DNI: " + u.getDni() + "\n"
            );
        }
    }
}
