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
import java.util.Vector;
import java.awt.event.ActionEvent;

public class member_delete {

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
					member_delete window = new member_delete();
					window.frame.setVisible(true);
					window.frame.setLocation(600, 270);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public member_delete() {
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
		
		JLabel lblNewLabel = new JLabel("회원삭제");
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
		
		JButton btnNewButton = new JButton("삭제");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    String deleteSql = "DELETE FROM `world[202345042]`.`member` WHERE mb_num = ?";
                    PreparedStatement deletePstmt = conn.prepareStatement(deleteSql);
                    deletePstmt.setString(1, tfNum.getText());
                    int rowsAffected = deletePstmt.executeUpdate(); // DELETE 쿼리를 실행하고, 영향을 받은 행의 수를 반환

                    deletePstmt.close();
                    
                    if(rowsAffected > 0) { // 검색 결과가 DB에 존재하는 경우
                        JOptionPane.showMessageDialog(frame, "삭제가 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);

                        member_list mem_list = new member_list();
                        mem_list.getFrame().setVisible(true);
                        frame.setVisible(false); // 기존 화면닫기
                        
                    } else {
                        JOptionPane.showMessageDialog(frame, "회원주민번호 불일치", "메시지", JOptionPane.ERROR_MESSAGE);
                    }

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
