import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import javax.swing.table.DefaultTableModel;

import com.mongodb.client.model.Filters;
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
    private JCheckBox showAdoptedCheckBox;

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
//dodavanje psa
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new AddDog(PawPal.this).setVisible(true);
            }
        });
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = mainTable.getSelectedRow();
                if (selectedRow != -1) {
                    int id = (int) mainTable.getValueAt(selectedRow, 0);
                    int result = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to delete this dog?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        deleteDog(id);
                    }
                } else {
                    JOptionPane.showMessageDialog(mainPanel, "Please select a dog to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }
//ucitaj podatke iz baze i prikazi u tabeli
    public void osvjeziTabelu() {
        String[] kolone = {"ID", "Ime", "Pasmina", "Spol", "Težina", "Status"};
        DefaultTableModel model = new DefaultTableModel(kolone, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        FindIterable<Document> psi = showAdoptedCheckBox.isSelected()
                ? collection.find()
                : collection.find(Filters.ne("state", "Adopted"));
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
//metoda za dodavanje psa
    public void AddDog(Dog dog) {
        collection.insertOne(dog.toDocument());
        osvjeziTabelu();

    }
    //brisanje psa
    public void deleteDog(int id) {
        collection.deleteOne(new Document("Id", id));
        osvjeziTabelu();
    }
}


