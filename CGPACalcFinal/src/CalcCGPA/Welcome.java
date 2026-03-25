package CalcCGPA;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Welcome extends JFrame{
    private JPanel contentPane;
    public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Welcome frame = new Welcome();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
    public Welcome()
    {
             setTitle("Welcome Panel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 908, 497);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(204, 204, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
		contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("AssalamuAlaikum");
		lblNewLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 35));
		lblNewLabel.setBounds(260, 60, 624, 40);
		contentPane.add(lblNewLabel);

        JLabel lblNewLabel1 = new JLabel("Our Respective Teachers");
		lblNewLabel1.setFont(new Font("Microsoft YaHei", Font.BOLD, 30));
		lblNewLabel1.setBounds(230, 170, 624, 40);
		contentPane.add(lblNewLabel1);

        JLabel lblNewLabel2 = new JLabel("____________________________");
		lblNewLabel2.setFont(new Font("Microsoft YaHei", Font.BOLD, 30));
		lblNewLabel2.setBounds(230, 70, 624, 40);
		contentPane.add(lblNewLabel2);

        JLabel lblNewLabel3 = new JLabel("____________________________");
		lblNewLabel3.setFont(new Font("Microsoft YaHei", Font.BOLD, 30));
		lblNewLabel3.setBounds(230, 180, 624, 40);
		contentPane.add(lblNewLabel3);
		
		JButton btnNewButton2 = new JButton("Logout");
		btnNewButton2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                new Login().setVisible(true);

            }
        });
        btnNewButton2.setFont(new Font("Microsoft YaHei", Font.BOLD, 25));
		btnNewButton2.setForeground(new Color(255, 255, 255));
		btnNewButton2.setBackground(new Color(0, 51, 153));
		btnNewButton2.setBounds(520, 300, 191, 53);
		contentPane.add(btnNewButton2);

		JButton btnNewButton = new JButton("Start The Program");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                new Result().setVisible(true);

            }
        });
        btnNewButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 25));
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(0, 51, 153));
		btnNewButton.setBounds(130, 300, 291, 53);
		contentPane.add(btnNewButton);

    }
}
