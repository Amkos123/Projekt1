import com.mongodb.client.MongoCollection;
import org.bson.Document;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AddDog extends JFrame {
    private JTextField nameField;
    private JTextField weightField;
    private JTextField notesField;
    private JComboBox breedComboBox;
    private JComboBox genderComboBox;
    private JComboBox stateComboBox;
    private JCheckBox vaccinatedCheckBox;
    private JCheckBox neuteredCheckBox;
    private JButton addButton;
    private JButton cancelButon;
    private JPanel addDogPanel;
    private JTextField dateOfBirthField;
    private JComboBox sizeComboBox;
    private MongoCollection<Document> collection;

    public AddDog(PawPal pawPal) {
        setTitle("Add Dog");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setContentPane(addDogPanel);
        pack();
        setMinimumSize(new Dimension(400, 350));
        setVisible(true);
        genderComboBox.addItem("M");
        genderComboBox.addItem("F");
        stateComboBox.addItem("Available");
        stateComboBox.addItem("Sick");
        breedComboBox.addItem("Mixed Breed");
        breedComboBox.addItem("Labrador");
        breedComboBox.addItem("German Shepherd");
        breedComboBox.addItem("Golden Retriever");
        breedComboBox.addItem("Bulldog");
        breedComboBox.addItem("Beagle");
        breedComboBox.addItem("Poodle");
        breedComboBox.addItem("Rottweiler");
        breedComboBox.addItem("Yorkshire Terrier");
        breedComboBox.addItem("Cocker Spaniel");
        sizeComboBox.addItem("Small");
        sizeComboBox.addItem("Medium");
        sizeComboBox.addItem("Large");

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CreateDog(pawPal);
            }
        });
    }
//kreiranje psa
    public void CreateDog(PawPal pawPal) {
        try {


            String name = nameField.getText();
            LocalDate dateOfBirth = dateOfBirthField.getText().isEmpty() ? null : LocalDate.parse(dateOfBirthField.getText());
            String breed = (String) breedComboBox.getSelectedItem();
            String gender = (String) genderComboBox.getSelectedItem();
            double weight = Double.parseDouble(weightField.getText());
            boolean isVaccinated = vaccinatedCheckBox.isSelected();
            boolean isNeutered = neuteredCheckBox.isSelected();
            String size = (String) sizeComboBox.getSelectedItem();
            String state = (String) stateComboBox.getSelectedItem();
            Dog dog = new Dog(name, dateOfBirth, breed, gender, weight, isVaccinated, isNeutered, size, state);
            dog.setNotes(notesField.getText());
            pawPal.AddDog(dog);
            dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for weight.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid date in the format YYYY-MM-DD.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
