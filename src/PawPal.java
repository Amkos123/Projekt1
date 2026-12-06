import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDateTime;

import org.bson.Document;
import javax.swing.*;
import java.awt.event.*;
import java.io.FileWriter;

public class PawPal {
    private JTable mainTable;
    private JButton addButton;
    private JButton deleteButton;
    private JPanel mainPanel;
    private JCheckBox showAdoptedCheckBox;
    private JCheckBox showDeceasedCheckBox;
    private JButton adoptButton;
    private JTextField searchTextField;
    private JButton searchButton;
    private JButton exportStatsButton;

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
        addButton.addActionListener(_ -> new AddDog(PawPal.this).setVisible(true));
        //brisanje psa
        deleteButton.addActionListener(_ -> {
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
        });
        mainTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openUpdate();
                }
            }
        });
        showAdoptedCheckBox.addActionListener(_ -> osvjeziTabelu());
        showDeceasedCheckBox.addActionListener(_ -> osvjeziTabelu());
        //dugme adopt
        adoptButton.addActionListener(_ -> {
            int selectedRow = mainTable.getSelectedRow();
            if (selectedRow != -1) {
                int id = (int) mainTable.getValueAt(selectedRow, 0);
                String state = (String) mainTable.getValueAt(selectedRow, 5);
                if ("Adopted".equals(state)) {
                    JOptionPane.showMessageDialog(mainPanel, "This dog is already adopted.", "Already Adopted", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                if ("Deceased".equals(state)) {
                    JOptionPane.showMessageDialog(mainPanel, "This dog is deceased and cannot be adopted.", "Deceased Dog", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                int result = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to mark this dog as adopted?", "Confirm Adoption", JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    Document updatedDocument = new Document("state", "Adopted");
                    updateDog(id, updatedDocument);
                }
            }
        });
//pretraga po imenu
        searchButton.addActionListener(_ -> osvjeziTabelu());
        exportStatsButton.addActionListener(_ -> {
            countDogs();
            logAction();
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

        String trazi = searchTextField.getText().trim().toLowerCase();

        for (Document d : collection.find()) {
            String state = d.getString("state");
            String name = d.getString("name");
            Integer id = d.getInteger("Id");
//filteri
            if (!showAdoptedCheckBox.isSelected() && "Adopted".equals(state)) {
                continue;
            }
            if (!showDeceasedCheckBox.isSelected() && "Deceased".equals(state)) {
                continue;
            }
//pretrage
            if (!trazi.isEmpty()) {
                boolean poImenu = name != null && name.toLowerCase().contains(trazi);
                boolean poIdu = id != null && String.valueOf(id).equals(trazi);
                if (!poImenu && !poIdu) {
                    continue;
                }
            }

            model.addRow(new Object[]{
                    id,
                    name,
                    d.getString("breed"),
                    d.getString("gender"),
                    ((Number) d.get("weight")).doubleValue(),
                    state
            });
        }
        mainTable.setModel(model);
    }

    //metoda za dodavanje psa
    public void AddDog(Dog dog) {
        collection.insertOne(dog.toDocument());
        logAction("Added ", dog.getId());
        osvjeziTabelu();

    }

    //brisanje psa
    public void deleteDog(int id) {
        collection.deleteOne(new Document("Id", id));
        logAction("Deleted ", id);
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
        logAction("Updated ", id);
        osvjeziTabelu();
    }
//metoda za brojanje pasa i export u txt fajl
    public void countDogs() {

        int totalDogs = (int) collection.countDocuments();
        int adoptedDogs = (int) collection.countDocuments(new Document("state", "Adopted"));
        int deceasedDogs = (int) collection.countDocuments(new Document("state", "Deceased"));
        int availableDogs = (int) collection.countDocuments(new Document("state", "Available"));
        int sickDogs = (int) collection.countDocuments(new Document("state", "Sick"));
        int vaccinatedDogs = (int) collection.countDocuments(new Document("isVaccinated", true));
        int neuteredDogs = (int) collection.countDocuments(new Document("isNeutered", true));
        int smallDogs = (int) collection.countDocuments(new Document("size", "Small"));
        int mediumDogs = (int) collection.countDocuments(new Document("size", "Medium"));
        int largeDogs = (int) collection.countDocuments(new Document("size", "Large"));
        int maleDogs = (int) collection.countDocuments(new Document("gender", "Male"));
        int femaleDogs = (int) collection.countDocuments(new Document("gender", "Female"));
        String stats = "Total Dogs: " + totalDogs + "\n" +
                "___________________________"+"\n"+
                "By State:\n" +
                "__________________________"+"\n"+
                "Adopted Dogs: " + adoptedDogs + "\n" +
                "Deceased Dogs: " + deceasedDogs + "\n" +
                "Available Dogs: " + availableDogs + "\n" +
                "Sick Dogs: " + sickDogs + "\n" +
                "__________________________"+"\n"+
                "By Attributes:\n" +
                "__________________________"+"\n"+
                "Vaccinated Dogs: " + vaccinatedDogs + "\n" +
                "Neutered Dogs: " + neuteredDogs + "\n" +
                "Small Dogs: " + smallDogs + "\n" +
                "Medium Dogs: " + mediumDogs + "\n" +
                "Large Dogs: " + largeDogs + "\n" +
                "__________________________"+"\n"+
                "By Gender:\n" +
                "__________________________"+"\n"+
                "Male Dogs: " + maleDogs + "\n" +
                "Female Dogs: " + femaleDogs + "\n" +
                "__________________________";


        try (FileWriter writer = new FileWriter("dog_stats.txt")) {
            writer.write(stats);
            JOptionPane.showMessageDialog(mainPanel, "Dog statistics exported to dog_stats.txt", "Export Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(mainPanel, "Error exporting dog statistics: " + e.getMessage(), "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    //logovi
    public void logAction(String action,int id) {
        try (FileWriter writer = new FileWriter("action_log.txt", true)) {
            writer.write(action + "dog  id: " + id +" at " + LocalDateTime.now() + "\n");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(mainPanel, "Error logging action: " + e.getMessage(), "Log Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void logAction() {
        try (FileWriter writer = new FileWriter("action_log.txt", true)) {
            writer.write("Statistics exported at " + LocalDateTime.now() + "\n");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(mainPanel, "Error logging action: " + e.getMessage(), "Log Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}


