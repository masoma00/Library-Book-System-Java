import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;


class EmptyFieldException extends Exception {
    public EmptyFieldException(String message) {
        super(message);
    }
}

class InvalidRollNumberException extends Exception {
    public InvalidRollNumberException(String message) {
        super(message);
    }
}

class InvalidDateException extends Exception {
    public InvalidDateException(String message) {
        super(message);
    }
}

class NullSelectionException extends Exception {
    public NullSelectionException(String message) {
        super(message);
    }
}

public class form extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textName;
    private JTextField textField_1; // Roll Number
    private JTextField textField_2; // Book Title
    private JTextField textField_3; // Return Date
    private JTextField textField_4; // Issue Date

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    form frame = new form();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public form() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(211, 173, 211));
        contentPane.setForeground(new Color(255, 128, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("Student Name");
        lblNewLabel.setBounds(26, 21, 100, 30);
        contentPane.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Roll Number:");
        lblNewLabel_1.setBounds(26, 52, 100, 14);
        contentPane.add(lblNewLabel_1);

        JLabel lblNewLabel_2 = new JLabel("Book Title:");
        lblNewLabel_2.setBounds(26, 77, 100, 14);
        contentPane.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("Book Category:");
        lblNewLabel_3.setBounds(26, 102, 100, 14);
        contentPane.add(lblNewLabel_3);

        JLabel lblNewLabel_4 = new JLabel("Book Type:");
        lblNewLabel_4.setBounds(24, 125, 100, 14);
        contentPane.add(lblNewLabel_4);

        JLabel lblNewLabel_5 = new JLabel("Issue Date:");
        lblNewLabel_5.setBounds(24, 160, 100, 14);
        contentPane.add(lblNewLabel_5);

        JLabel lblNewLabel_6 = new JLabel("Return Date:");
        lblNewLabel_6.setBounds(26, 190, 100, 14);
        contentPane.add(lblNewLabel_6);

        JLabel lblNewLabel_7 = new JLabel("Remarks:");
        lblNewLabel_7.setBounds(26, 220, 100, 14);
        contentPane.add(lblNewLabel_7);

        textName = new JTextField();
        textName.setBounds(140, 26, 150, 20);
        contentPane.add(textName);

        textField_1 = new JTextField();
        textField_1.setBounds(140, 49, 150, 20);
        contentPane.add(textField_1);

        textField_2 = new JTextField();
        textField_2.setBounds(140, 74, 150, 20);
        contentPane.add(textField_2);

        textField_4 = new JTextField();
        textField_4.setBounds(140, 157, 150, 20);
        contentPane.add(textField_4);

        textField_3 = new JTextField();
        textField_3.setBounds(140, 187, 150, 20);
        contentPane.add(textField_3);

     
        JComboBox comboCategory = new JComboBox();
        comboCategory.setModel(new DefaultComboBoxModel(
            new String[] {"-- Select Category --", "Programming", "AI", "Databases", "Networking"}));
        comboCategory.setBounds(140, 98, 150, 22);
        contentPane.add(comboCategory);

        JRadioButton rbNew = new JRadioButton("New Edition");
        rbNew.setBounds(140, 121, 120, 23);
        contentPane.add(rbNew);

        JRadioButton rbOld = new JRadioButton("Old Edition");
        rbOld.setBounds(270, 121, 120, 23);
        contentPane.add(rbOld);

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbNew);
        bg.add(rbOld);

        JTextArea txtRemarks = new JTextArea();
        txtRemarks.setBounds(140, 220, 200, 60);
        contentPane.add(txtRemarks);

        JButton btnNewButton = new JButton("Issue Book");
        btnNewButton.setBackground(new Color(0, 128, 80));
        btnNewButton.setBounds(23, 310, 120, 30);
        contentPane.add(btnNewButton);

        JButton btnNewButton_1 = new JButton("Reset");
        btnNewButton_1.setBounds(170, 310, 100, 30);
        contentPane.add(btnNewButton_1);

        JButton btnNewButton_2 = new JButton("Exit");
        btnNewButton_2.setBounds(300, 310, 100, 30);
        contentPane.add(btnNewButton_2);

        // --- EXCEPTION HANDLING LOGIC ON BUTTON CLICK ---
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = textName.getText().trim();
                    String roll = textField_1.getText().trim();
                    String book = textField_2.getText().trim();
                    
           
                    if (name.isEmpty() || roll.isEmpty() || book.isEmpty() || 
                        textField_4.getText().trim().isEmpty() || textField_3.getText().trim().isEmpty()) {
                        throw new EmptyFieldException("All fields (except Remarks) are required and must be filled out.");
                    }

                    
                    if (!roll.matches("^[a-zA-Z0-9\\-]+$")) {
                        throw new InvalidRollNumberException("Roll number format is invalid. Use letters, numbers, or dashes only.");
                    }
                    
           
                    try {
                        // Extracting digits from roll number string dynamically to ensure NumberFormatException handling
                        String numericSegment = roll.replaceAll("[^0-9]", "");
                        if (!numericSegment.isEmpty()) {
                            long numericValue = Long.parseLong(numericSegment);
                        }
                    } catch (NumberFormatException nfe) {
                        throw new NumberFormatException("Numeric conversion failed within input parameters.");
                    }

                    // 3. Null Selection Exception Checking (Dropdown / Radio Buttons)
                    if (comboCategory.getSelectedIndex() == 0) {
                        throw new NullSelectionException("Please select a valid Book Category from the dropdown menu.");
                    }
                    
                    String category = comboCategory.getSelectedItem().toString();
                    String type = "";
                    if (rbNew.isSelected()) {
                        type = "New Edition";
                    } else if (rbOld.isSelected()) {
                        type = "Old Edition";
                    } else {
                        throw new NullSelectionException("Please select a Book Type (New Edition or Old Edition).");
                    }

                 
                    String issueDateStr = textField_4.getText().trim();
                    String returnDateStr = textField_3.getText().trim();
                    
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    sdf.setLenient(false); // Strict validation
                    
                    Date issueDate;
                    Date returnDate;
                    
                    try {
                        issueDate = sdf.parse(issueDateStr);
                    } catch (ParseException pe) {
                        throw new InvalidDateException("Issue Date format is invalid. Please use dd/MM/yyyy format.");
                    }
                    
                    try {
                        returnDate = sdf.parse(returnDateStr);
                    } catch (ParseException pe) {
                        throw new InvalidDateException("Return Date format is invalid. Please use dd/MM/yyyy format.");
                    }

                    if (returnDate.before(issueDate)) {
                        throw new InvalidDateException("Chronological error: Return date cannot be earlier than the issue date.");
                    }

                    String remarks = txtRemarks.getText();

            
                    JOptionPane.showMessageDialog(null,
                        "BOOK ISSUED SUCCESSFULLY\n\n"
                        + "Student Name: " + name
                        + "\nRoll Number: " + roll
                        + "\nBook Title: " + book
                        + "\nCategory: " + category
                        + "\nBook Type: " + type
                        + "\nIssue Date: " + issueDateStr
                        + "\nReturn Date: " + returnDateStr
                        + "\nRemarks: " + remarks,
                        "Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (EmptyFieldException | InvalidRollNumberException | InvalidDateException | NullSelectionException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Input Validation Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Data processing error: " + ex.getMessage(), "Number Format Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                    JOptionPane.showMessageDialog(null, "Operation Completed", "Status Update", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textName.setText("");
                textField_1.setText("");
                textField_2.setText("");
                textField_3.setText("");
                textField_4.setText("");
                txtRemarks.setText("");
                comboCategory.setSelectedIndex(0);
                bg.clearSelection();
            }
        });

        btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}