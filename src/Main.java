import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import javax.swing.*;
import java.time.LocalDate;
public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("PawPal");
        frame.setContentPane(new PawPal().getMainPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 550);
        frame.setVisible(true);
    }
}

