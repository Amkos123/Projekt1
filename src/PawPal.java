import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import javax.swing.table.DefaultTableModel;
import org.bson.Document;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PawPal {
    private JTable mainTable;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JPanel mainPanel;

    public JPanel getMainPanel() {
        return mainPanel;
    }

    private MongoCollection<Document> collection;

    public PawPal() {

        MongoDatabase db = MongoDBConnection.connect();
        if (db != null) {
            collection = db.getCollection("dogs");
            osvjeziTabelu();
        }

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new AddDog(PawPal.this).setVisible(true);
            }
        });
    }

    public void osvjeziTabelu() {
        String[] kolone = {"ID", "Ime", "Pasmina", "Spol", "Težina", "Status"};
        DefaultTableModel model = new DefaultTableModel(kolone, 0);

        for (Document d : collection.find()) {
            model.addRow(new Object[]{
                    d.getInteger("Id"),
                    d.getString("name"),
                    d.getString("breed"),
                    d.getString("gender"),
                    d.getDouble("weight"),
                    d.getString("state")
            });
        }
        mainTable.setModel(model);
    }

    public void AddDog(Dog dog) {
        collection.insertOne(dog.toDocument());
        osvjeziTabelu();

    }
}


