package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Main {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main window = new Main();
					window.frame.setVisible(true);
					window.frame.setLocation(270, 45);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Main() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(SystemColor.text);
		frame.setTitle("도서 관리 프로그램");
		frame.setBounds(100, 100, 1002, 754);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\sjm11\\OneDrive\\바탕 화면\\제2과제지급자료\\Welcome.jpg"));
		lblNewLabel.setBounds(12, 46, 962, 659);
		frame.getContentPane().add(lblNewLabel);
		
		JButton btnNewButton = new JButton("회원 등록/삭제");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				member_list mem_list = new member_list();
				mem_list.getFrame().setLocation(500, 90);
				mem_list.getFrame().setVisible(true);
				
				frame.setVisible(false); // 기존 화면닫기
			}
		});
		btnNewButton.setBackground(SystemColor.text);
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 13));
		btnNewButton.setBounds(188, 10, 131, 30);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("도서등록/삭제");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				book_management bk_mgemnt = new book_management();
				bk_mgemnt.getFrame().setVisible(true);
				bk_mgemnt.getFrame().setLocation(500, 90);
				
				frame.setVisible(false);
				
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 13));
		btnNewButton_1.setBackground(SystemColor.text);
		btnNewButton_1.setBounds(325, 10, 131, 30);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("도서대여/반납");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				rental_return_main rtl_rtn_main = new rental_return_main();
				rtl_rtn_main.getFrame().setVisible(true);
				rtl_rtn_main.getFrame().setLocation(370, 55);
				
				frame.setVisible(false);
				
			}
		});
		btnNewButton_1_1.setFont(new Font("굴림", Font.BOLD, 13));
		btnNewButton_1_1.setBackground(SystemColor.text);
		btnNewButton_1_1.setBounds(461, 10, 131, 30);
		frame.getContentPane().add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("모든 대여 정보");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				rental_information rtl_im = new rental_information();
				rtl_im.getFrame().setVisible(true);
				rtl_im.getFrame().setLocation(500, 140);
				
				frame.setVisible(false);
			}
		});
		btnNewButton_1_1_1.setFont(new Font("굴림", Font.BOLD, 13));
		btnNewButton_1_1_1.setBackground(SystemColor.text);
		btnNewButton_1_1_1.setBounds(598, 10, 131, 30);
		frame.getContentPane().add(btnNewButton_1_1_1);
		
		JButton btnNewButton_1_1_1_1 = new JButton("종료");
		btnNewButton_1_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);
			}
		});
		btnNewButton_1_1_1_1.setFont(new Font("굴림", Font.BOLD, 13));
		btnNewButton_1_1_1_1.setBackground(SystemColor.text);
		btnNewButton_1_1_1_1.setBounds(735, 10, 73, 30);
		frame.getContentPane().add(btnNewButton_1_1_1_1);
	}
	

	public JFrame getFrame() {
		return frame;
	}

}
