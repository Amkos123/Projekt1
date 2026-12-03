import javax.swing.*;
import java.awt.*;

public class AddDog extends JFrame{
    private JTextField nameField;
    private JTextField arrivalField;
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
        stateComboBox.addItem("Adopted");
        stateComboBox.addItem("Sick");
        stateComboBox.addItem("Deceased");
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


    }
}
