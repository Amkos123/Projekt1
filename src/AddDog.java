

import javax.swing.*;
import java.awt.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AddDog extends JFrame {
    private JTextField nameField;
    private JTextField weightField;
    private JTextField notesField;
    private JComboBox<String> breedComboBox;
    private JComboBox<String> genderComboBox;
    private JComboBox<String> stateComboBox;
    private JCheckBox vaccinatedCheckBox;
    private JCheckBox neuteredCheckBox;
    private JButton addButton;
    private JButton cancelButon;
    private JPanel addDogPanel;
    private JTextField dateOfBirthField;
    private JComboBox<String> sizeComboBox;
    private JLabel breedPic;


    public AddDog(PawPal pawPal) {
        setTitle("Add Dog");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setContentPane(addDogPanel);
        pack();
        setMinimumSize(new Dimension(400, 350));
        setVisible(true);
        genderComboBox.addItem("Male");
        genderComboBox.addItem("Female");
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
        breedComboBox.addItem("Husky");
        sizeComboBox.addItem("Small");
        sizeComboBox.addItem("Medium");
        sizeComboBox.addItem("Large");
        breedPic.setIcon(new ImageIcon("Pics/mixed_breed.png"));
        addButton.addActionListener(_ -> CreateDog(pawPal));
        cancelButon.addActionListener(_ -> dispose());
        breedComboBox.addActionListener(_ -> {
            String selectedBreed = (String) breedComboBox.getSelectedItem();
            updateBreedImage(selectedBreed);
        });
    }

    //kreiranje psa
    public void CreateDog(PawPal pawPal) {
        try {


            String name = nameField.getText();
            LocalDate dateOfBirth = LocalDate.parse(dateOfBirthField.getText());
            String breed = (String) breedComboBox.getSelectedItem();
            String gender = (String) genderComboBox.getSelectedItem();
            double weight = Double.parseDouble(weightField.getText());
            if (weight <= 0) {
                JOptionPane.showMessageDialog(AddDog.this, "Weight must be greater than 0.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }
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

    //metoda za prikaz slike
    private void updateBreedImage(String breed) {
        String imagePath = "Pics/" + breed.toLowerCase().replace(" ", "_") + ".png";
        breedPic.setIcon(new ImageIcon(imagePath));
    }
}
