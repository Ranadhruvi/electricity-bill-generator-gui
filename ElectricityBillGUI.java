import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;

public class ElectricityBillGUI extends JFrame {
    private JLabel lblCustomerID, lblCustomerName, lblPreviousReading, lblCurrentReading, lblConnectionType;
    private JTextField txtCustomerID, txtCustomerName, txtPreviousReading, txtCurrentReading;
    private JComboBox<String> cmbConnectionType;
    private JButton btnCalculateBill;

    public ElectricityBillGUI() {
        setTitle("Electricity Bill Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2));
        
        lblCustomerID = new JLabel("Customer ID: ");
        txtCustomerID = new JTextField();
        
        lblCustomerName = new JLabel("Customer Name: ");
        txtCustomerName = new JTextField();
        
        lblPreviousReading = new JLabel("Previous Reading: ");
        txtPreviousReading = new JTextField();
        
        lblCurrentReading = new JLabel("Current Reading: ");
        txtCurrentReading = new JTextField();
        
        lblConnectionType = new JLabel("Connection Type: ");
        String[] connectionTypes = {"Domestic", "Commercial"};
        cmbConnectionType = new JComboBox<>(connectionTypes);
        
        btnCalculateBill = new JButton("Calculate Bill");
        
        btnCalculateBill.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateBill();
            }
        });
        
        add(lblCustomerID);
        add(txtCustomerID);
        add(lblCustomerName);
        add(txtCustomerName);
        add(lblPreviousReading);
        add(txtPreviousReading);
        add(lblCurrentReading);
        add(txtCurrentReading);
        add(lblConnectionType);
        add(cmbConnectionType);
        add(new JLabel()); // Empty label for spacing
        add(btnCalculateBill);
        
        pack();
        setLocationRelativeTo(null); // Center the frame on the screen
    }

    private void calculateBill() {
        int customer_no = Integer.parseInt(txtCustomerID.getText());
        String customer_name = txtCustomerName.getText();
        int previous_reading = Integer.parseInt(txtPreviousReading.getText());
        int current_reading = Integer.parseInt(txtCurrentReading.getText());
        int connection_type = cmbConnectionType.getSelectedIndex() + 1;

        double Sum = (previous_reading + current_reading);
        int choice;
        double bill_amount = 0;

        if (connection_type == 1) {
            choice = 1;
        } else {
            choice = 2;
        }

        switch (choice) {
            case 1:
                if (current_reading >= 0 && current_reading <= 100) {
                    bill_amount = current_reading * 2;
                } else if (current_reading > 100 && current_reading <= 200) {
                    bill_amount = current_reading * 4;
                } else if (current_reading > 200 && current_reading <= 500) {
                    bill_amount = current_reading * 6;
                } else {
                    bill_amount = current_reading * 8;
                }
                break;
            case 2:
                if (current_reading >= 0 && current_reading <= 100) {
                    bill_amount = current_reading * 4;
                } else if (current_reading > 100 && current_reading <= 200) {
                    bill_amount = current_reading * 8;
                } else if (current_reading > 200 && current_reading <= 500) {
                    bill_amount = current_reading * 10;
                } else {
                    bill_amount = current_reading * 12;
                }
                break;
        }

        String total = Double.toString(bill_amount);
        
        String billDetails = "--------------------------------\n"
                + " Electricity Bill \n"
                + "--------------------------------\n"
                + "Customer No: " + customer_no + "\n"
                + "Customer Name: " + customer_name + "\n"
                + "Previous Reading: " + previous_reading + "\n"
                + "Current Reading: " + current_reading + "\n"
                + "Your Total Reading is: " + Sum + "\n"
                + "Connection Type: " + connection_type + "\n"
                + "***********\n"
                + "The Bill Amount: " + total;

        JOptionPane.showMessageDialog(this, billDetails);

        try (FileOutputStream outfile = new FileOutputStream("Electricity Bill.txt")) {
            outfile.write(customer_no);
            byte[] ename = customer_name.getBytes();
            outfile.write(ename);
            outfile.write(previous_reading);
            outfile.write(current_reading);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new ElectricityBillGUI().setVisible(true);
            }
        });
    }
}