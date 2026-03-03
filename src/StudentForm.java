import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentForm extends JFrame {
    JTextField roll, name, email, contact, dob, address;
    JComboBox gender;
    JButton addBtn;

    StudentForm(){
        setTitle("Student Management System");
        setSize(600,500);
        setLayout(null);

        JLabel rollLabel = new JLabel("Roll number:");
        rollLabel.setBounds(10,10,100,30);
        add(rollLabel);

        roll = new JTextField();
        roll.setBounds(110,10,150,30);
        add(roll);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(10,40,100,30);
        add(nameLabel);

        name = new JTextField();;
        name.setBounds(110,40,150,30);
        add(name);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(10,70,100,30);
        add(emailLabel);

        email = new JTextField();
        email.setBounds(110,70,150,30);
        add(email);

        JLabel contactLabel = new JLabel("Contact:");
        contactLabel.setBounds(10,100,100,30);
        add(contactLabel);

        contact = new JTextField();
        contact.setBounds(110,100,150,30);
        add(contact);

        JLabel dobLabel = new JLabel("Dob:");
        dobLabel.setBounds(10,130,100,30);
        add(dobLabel);

        dob = new JTextField();
        dob.setBounds(110,130,150,30);
        add(dob);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(10, 160, 100, 30);
        add(genderLabel);

        String[] genders = {"Male", "Female", "Other"};
        JComboBox<String> gender = new JComboBox<>(genders);
        gender.setBounds(110, 160, 150, 30);
        add(gender);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(10, 200, 100, 30);
        add(addressLabel);

        address = new JTextField();
        address.setBounds(110, 200, 150, 30);
        add(address);


        addBtn = new JButton("Add");
        addBtn.setBounds(10,300,100,30);
        add(addBtn);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        addBtn.addActionListener(e -> {
            try{
                Connection con = DBConnection.getConnection();
                String query = "insert into student(roll, name, email, gender, contact, dob, address) values(?,?,?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1,roll.getText());
                ps.setString(2, name.getText());
                ps.setString(3, email.getText());
                ps.setString(4, gender.getSelectedItem().toString());
                ps.setString(5, contact.getText());
                ps.setDate(6, java.sql.Date.valueOf(dob.getText()));
                ps.setString(7, address.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Student Added Successfully");


            }
            catch (Exception ex){
                System.out.println(ex);
            }
        });
    }


}
