import org.bson.Document;
import java.time.format.DateTimeParseException;
import java.time.LocalDate;
import javax.swing.*;

public class UpdateDogg extends JFrame {
    private JPanel updateDoggPanel;
    private JTextField nameTextField;
    private JTextField dobTextField;
    private JTextField weightTextField;
    private JTextField doaTextField;
    private JTextField notesTextField;
    private JComboBox<String> stateComboBox;
    private JCheckBox isVaccinatedCheckBox;
    private JComboBox<String> sizeComboBox;
    private JButton cancelButton;
    private JButton updateButton;
    private JLabel breedLabel;
    private JLabel genderLabel;
    private JLabel neuteredLabel;
    private JLabel breedPic;

    public UpdateDogg(PawPal pawPal, Document document) {
        setTitle("Update Dog");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setContentPane(updateDoggPanel);
        pack();
        setMinimumSize(new java.awt.Dimension(400, 350));
        setVisible(true);
        nameTextField.setText(document.getString("name"));
        dobTextField.setText(document.getString("dateOfBirth"));
        weightTextField.setText(String.valueOf(document.getDouble("weight")));
        doaTextField.setText(document.getString("dateOfArrival"));
        notesTextField.setText(document.getString("notes"));
        stateComboBox.addItem("Available");
        stateComboBox.addItem("Adopted");
        stateComboBox.addItem("Sick");
        stateComboBox.addItem("Deceased");
        stateComboBox.setSelectedItem(document.getString("state"));
        breedLabel.setText(document.getString("breed"));
        genderLabel.setText(document.getString("gender"));
        isVaccinatedCheckBox.setSelected(document.getBoolean("isVaccinated"));
        sizeComboBox.addItem("Small");
        sizeComboBox.addItem("Medium");
        sizeComboBox.addItem("Large");
        breedPic.setIcon(new ImageIcon("Pics/" + document.getString("breed").toLowerCase().replace(" ", "_") + ".png"));
        sizeComboBox.setSelectedItem(document.getString("size"));
        neuteredLabel.setText(document.getBoolean("isNeutered") ? "Yes" : "No");
        updateButton.addActionListener(_ -> {
            int result = JOptionPane.showConfirmDialog(
                    UpdateDogg.this,
                    "Are you sure you want to update this dog?",
                    "Confirm Update",
                    JOptionPane.YES_NO_OPTION);

            if (result != JOptionPane.YES_OPTION) {
                return;
            }
            try {


            String name = nameTextField.getText();
            LocalDate dob = LocalDate.parse(dobTextField.getText());
            double weight = Double.parseDouble(weightTextField.getText());
            if (weight <= 0) {
                JOptionPane.showMessageDialog(UpdateDogg.this, "Weight must be greater than 0.",
                        "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }
            LocalDate doa = LocalDate.parse(doaTextField.getText());
            String notes = notesTextField.getText();
            String state = (String) stateComboBox.getSelectedItem();
            boolean isVaccinated = isVaccinatedCheckBox.isSelected();
            String size = (String) sizeComboBox.getSelectedItem();

            Document updatedDocument = new Document("name", name)
                    .append("dateOfBirth", dob)
                    .append("weight", weight)
                    .append("dateOfBirth", dob.toString())
                    .append("dateOfArrival", doa.toString())
                    .append("notes", notes)
                    .append("state", state)
                    .append("isVaccinated", isVaccinated)
                    .append("size", size);

            pawPal.updateDog(document.getInteger("Id"), updatedDocument);
            dispose();

                }
                catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(UpdateDogg.this, "Invalid date format. Please enter a valid date.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
        });

        cancelButton.addActionListener(_ -> dispose());
    }
}
