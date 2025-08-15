package adminpage;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.Pane;
import java.io.IOException;
import authenticatorapp.AuthenticatorApp;

public class AdminManagementControl {

    private Pane ui;

    public AdminManagementControl(AuthenticatorApp app) { // <-- take app as parameter
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/adminpage/ManageReservations.fxml"));
            ui = loader.load();

            // Pass AuthenticatorApp reference to the controller
            ManageReservationsController controller = loader.getController();
            controller.setApp(app);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Pane getUI() {
        return ui;
    }
}
