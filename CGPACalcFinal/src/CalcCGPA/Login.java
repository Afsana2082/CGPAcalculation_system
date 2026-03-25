package CalcCGPA;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Font;


import javax.swing.JTextField;

import javax.swing.JButton;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Login extends JFrame {

	private JPanel contentPane;
	private JTextField ID;
	private JTextField text1;
	private JPasswordField passwordField;

	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Login() {
		setTitle("Login Panel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 908, 497);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(204, 204, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		JLabel lblNewLabel_1 = new JLabel("Jahangirnagar University");
		lblNewLabel_1.setForeground(new Color(0, 51, 153));
		lblNewLabel_1.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 40));
		lblNewLabel_1.setBounds(0, 10, 541, 53);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Institute Of Information Technology");
		lblNewLabel_2.setForeground(new Color(0, 0, 0));
		lblNewLabel_2.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
		lblNewLabel_2.setBounds(0, 73, 700, 45);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Exam Committee");
		lblNewLabel_3.setForeground(new Color(0, 51, 153));
		lblNewLabel_3.setFont(new Font("Comic Sans MS", Font.BOLD, 27));
		lblNewLabel_3.setBounds(0, 113, 500, 53);
		contentPane.add(lblNewLabel_3);
		
		
		JLabel lblNewLabel_5 = new JLabel("User:");
		lblNewLabel_5.setForeground(new Color(0, 0, 0));
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel_5.setBounds(250, 177, 500, 53);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_5_1 = new JLabel("Password:");
		lblNewLabel_5_1.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel_5_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_5_1.setBounds(190, 240, 500, 53);
		contentPane.add(lblNewLabel_5_1);
		
		ID = new JTextField();
		ID.setFont(new Font("Tahoma", Font.BOLD, 15));
		ID.setBounds(327, 186, 300, 33);
		contentPane.add(ID);
		ID.setColumns(10);
		
		JButton login = new JButton("Login");
		login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				text1 = new JTextField();
				text1.setFont(new Font("Tahoma", Font.BOLD, 20));
				text1.setBounds(561, 311, 221, 32);
				contentPane.add(text1);
				text1.setColumns(10);
				
				
				String password="IIT13";
				String code="MSR";
				
				var userPWord = passwordField.getPassword();
				String userPWord1 = String.valueOf(userPWord);
				
				var idd = ID.getText();
				String id = String.valueOf(idd);
				
				
				if(userPWord1.equals(password) && id.equals(code) )
				{
					text1.setText("Correct..!!!");
					
					
					
					new Welcome().setVisible(true);
					
				}
				else
				{
					text1.setText("Incorrect..!!!");
				}
				 	
			}

			//private void setVisible(boolean b) {	}

		});
		login.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 20));
		login.setForeground(new Color(255, 255, 255));
		login.setBackground(new Color(0, 51, 153));
		login.setBounds(386, 335, 171, 53);
		contentPane.add(login);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(327, 250, 300, 33);
		contentPane.add(passwordField);
		
	}
}
