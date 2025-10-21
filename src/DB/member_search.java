package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import java.awt.Font;
import java.awt.SystemColor;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Vector;

public class member_search {

	private JFrame frame;
	private JTextField tfNum;
	private Connection conn;
	
	private final DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					member_search window = new member_search();
					window.frame.setVisible(true);
					window.frame.setLocation(595, 250);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public member_search() {
		initialize();
		conn = db.init(); // DB연동
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("회원검색");
		frame.setBounds(100, 100, 348, 223);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("회원검색");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBackground(SystemColor.desktop);
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 0, 332, 37);
		frame.getContentPane().add(lblNewLabel);
		lblNewLabel.setOpaque(true);
		
		tfNum = new JTextField();
		tfNum.setBounds(148, 47, 130, 21);
		frame.getContentPane().add(tfNum);
		tfNum.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("회원주민번호:");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_1.setBounds(48, 47, 98, 21);
		frame.getContentPane().add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("검색");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                try {
                    String checkSql = "SELECT * FROM `world[202345042]`.`member` WHERE mb_num = ?";
                    PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
                    checkPstmt.setString(1, tfNum.getText());
                    ResultSet rs = checkPstmt.executeQuery();
                    

                    if(rs.next()) { // 검색 결과가 DB에 존재하는 경우
                        JOptionPane.showMessageDialog(frame, "검색이 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);

                        Vector<Object> memberData = new Vector<>();  // Vector 객체를 생성하여 검색된 회원 정보를 추가
                        memberData.add(rs.getString("mb_name")); // 회원의 이름을 Vector에 추가
                        memberData.add(rs.getString("mb_num"));   // 회원의 주민번호를 Vector에 추가
                        memberData.add(rs.getString("mb_phone")); // 회원의 전화번호를 Vector에 추가
                        memberData.add(rs.getString("mb_addr"));  // 회원의 주소를 Vector에 추가
                        
                        member_list mem_list = new member_list(memberData);
                        // member_list 객체를 생성할 때 memberData 벡터를 생성자의 인자로 전달 -> 테이블의 회원정보 표시
                        mem_list.getFrame().setVisible(true);
                        frame.setVisible(false);
                        
                        
                    } else {
                        JOptionPane.showMessageDialog(frame, "회원주민번호 불일치", "메시지", JOptionPane.ERROR_MESSAGE);
                    }
                    
                    checkPstmt.close();
                    rs.close();

                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton.setBounds(90, 139, 69, 37);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("취소");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_1.setBounds(164, 139, 69, 37);
		frame.getContentPane().add(btnNewButton_1);
	}

	public JFrame getFrame() {
		return frame;
	}
	
	

}
