import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import javax.swing.table.DefaultTableModel;

import org.bson.Document;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PawPal {
    private JTable mainTable;
    private JButton addButton;
    private JButton deleteButton;
    private JPanel mainPanel;
    private JCheckBox showAdoptedCheckBox;
    private JCheckBox showDeceasedCheckBox;
    private JButton adoptButton;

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
        //brisanje psa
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
        mainTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openUpdate();
                }
            }
        });
        showAdoptedCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                osvjeziTabelu();
            }
        });
        showDeceasedCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                osvjeziTabelu();
            }
        });
    }

    //ucitaj podatke iz baze i prikazi u tabeli
    public void osvjeziTabelu() {
        String[] kolone = {"ID", "Ime", "Pasmina", "Spol", "Težina", "Status"};
        DefaultTableModel model = new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        //prikazi usvojene ako je checkbox označen
        for (Document d : collection.find()) {
            String state = d.getString("state");

            if (!showAdoptedCheckBox.isSelected() && "Adopted".equals(state)) {
                continue;
            }
            if (!showDeceasedCheckBox.isSelected() && "Deceased".equals(state)) {
                continue;
            }

            model.addRow(new Object[]{
                    d.getInteger("Id"),
                    d.getString("name"),
                    d.getString("breed"),
                    d.getString("gender"),
                    d.getDouble("weight"),
                    state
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

    //update psa
    public void openUpdate() {
        int row = mainTable.getSelectedRow();
        int id = (int) mainTable.getValueAt(row, 0);
        Document doc = collection.find(new Document("Id", id)).first();

        if (doc == null) {
            osvjeziTabelu();
            return;
        }

        new UpdateDogg(PawPal.this, doc);
    }

    public void updateDog(int id, Document updatedDocument) {
        collection.updateOne(new Document("Id", id), new Document("$set", updatedDocument));
        osvjeziTabelu();
    }
}



