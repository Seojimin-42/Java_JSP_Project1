package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Login {

	private JFrame frame;
	private JTextField tfID;
	private JPasswordField tfPW;
	private Connection conn;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login window = new Login();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Login() {
		initialize();
		conn = db.init(); // conn을 전역변수로 끌어올려 편하게 사용하기
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("관리자 로그인");
		frame.setBounds(100, 100, 939, 452);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\sjm11\\OneDrive\\바탕 화면\\제2과제지급자료\\Intro.jpg"));
		// 상대경로 오류로 절대경로로 변경
		lblNewLabel.setBounds(0, 10, 935, 345);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ID :");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 20));
		lblNewLabel_1.setBounds(236, 377, 39, 19);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("PW :");
		lblNewLabel_1_1.setFont(new Font("굴림", Font.BOLD, 19));
		lblNewLabel_1_1.setBounds(417, 377, 58, 19);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		tfID = new JTextField();
		tfID.setBounds(276, 373, 129, 27);
		frame.getContentPane().add(tfID);
		tfID.setColumns(10);
		
		tfPW = new JPasswordField();
		tfPW.setBounds(465, 373, 136, 27);
		frame.getContentPane().add(tfPW);
		
		JButton btnNewButton = new JButton("로그인");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String sql = "SELECT * FROM admin WHERE id=? AND pw=? ";
					PreparedStatement pstmt = conn.prepareStatement(sql);
					pstmt.setString(1, tfID.getText());
					pstmt.setString(2, tfPW.getText());
					
					ResultSet rs = pstmt.executeQuery();
					
					if(rs.next()) {
						String id = rs.getString("id");
						String pw = rs.getString("pw");
						// System.out.println(id + " " + pw); 중간점검
						
						Main mn = new Main();
						mn.getFrame().setVisible(true);
						
						frame.setVisible(false); // 로그인 성공시, 현재 프로그램 닫기
						
						
					}
					else {
						JOptionPane.showMessageDialog(frame, "아이디와 패스워드를 다시 입력하세요.");
					}
					
				}catch (SQLException e1) {
					e1.printStackTrace();
				}
				
			}
		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton.setBounds(613, 365, 93, 35);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("종료");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_1.setBounds(713, 365, 72, 35);
		frame.getContentPane().add(btnNewButton_1);
		
		
	}
}
