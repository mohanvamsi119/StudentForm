import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Registration Form");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(9, 2, 5, 5));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel regLabel = new JLabel("Reg. Number:");
        JTextField regField = new JTextField();

        JLabel genderLabel = new JLabel("Gender:");
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JPanel genderPanel = new JPanel();
        genderPanel.add(male);
        genderPanel.add(female);

        JLabel deptLabel = new JLabel("Department:");
        String depts[] = {"CSE", "ECE", "EEE", "MECH", "CIVIL"};
        JComboBox<String> deptBox = new JComboBox<>(depts);

        JLabel yearLabel = new JLabel("Year:");
        String years[] = {"1st Year", "2nd Year", "3rd Year", "4th Year"};
        JComboBox<String> yearBox = new JComboBox<>(years);

        JLabel hobbiesLabel = new JLabel("Hobbies:");
        JCheckBox c1 = new JCheckBox("Sports");
        JCheckBox c2 = new JCheckBox("Music");
        JCheckBox c3 = new JCheckBox("Reading");
        JPanel hobbyPanel = new JPanel();
        hobbyPanel.add(c1); hobbyPanel.add(c2); hobbyPanel.add(c3);

        JButton submitBtn = new JButton("Submit");
        JButton resetBtn = new JButton("Reset");

        // Action listener
        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String reg = regField.getText();
                String gender = male.isSelected() ? "Male" : (female.isSelected() ? "Female" : "Not Selected");
                String dept = (String) deptBox.getSelectedItem();
                String year = (String) yearBox.getSelectedItem();

                String hobbies = "";
                if (c1.isSelected()) hobbies += "Sports ";
                if (c2.isSelected()) hobbies += "Music ";
                if (c3.isSelected()) hobbies += "Reading ";

                JOptionPane.showMessageDialog(frame,
                    "Name: " + name +
                    "\nReg No: " + reg +
                    "\nGender: " + gender +
                    "\nDept: " + dept +
                    "\nYear: " + year +
                    "\nHobbies: " + hobbies,
                    "Student Details", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        resetBtn.addActionListener(e -> {
            nameField.setText("");
            regField.setText("");
            genderGroup.clearSelection();
            c1.setSelected(false);
            c2.setSelected(false);
            c3.setSelected(false);
        });

        frame.add(nameLabel); frame.add(nameField);
        frame.add(regLabel); frame.add(regField);
        frame.add(genderLabel); frame.add(genderPanel);
        frame.add(deptLabel); frame.add(deptBox);
        frame.add(yearLabel); frame.add(yearBox);
        frame.add(hobbiesLabel); frame.add(hobbyPanel);
        frame.add(submitBtn); frame.add(resetBtn);

        frame.setVisible(true);
    }
}
