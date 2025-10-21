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
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class book_delete {

	private JFrame frame;
	private JTextField tfBookNum;
	private Connection conn;
	
	private final DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					book_delete window = new book_delete();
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
	public book_delete() {
		initialize();
		conn = db.init(); // DB연동
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("도서삭제");
		frame.setBounds(100, 100, 348, 223);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("도서삭제");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBackground(SystemColor.desktop);
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 0, 332, 37);
		frame.getContentPane().add(lblNewLabel);
		lblNewLabel.setOpaque(true);
		
		tfBookNum = new JTextField();
		tfBookNum.setBounds(116, 47, 162, 21);
		frame.getContentPane().add(tfBookNum);
		tfBookNum.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("도서번호");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_1.setBounds(48, 47, 69, 21);
		frame.getContentPane().add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("삭제");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    String deleteSql = "DELETE FROM `world[202345042]`.`lib` WHERE lib_code = ?";
                    PreparedStatement deletePstmt = conn.prepareStatement(deleteSql);
                    deletePstmt.setString(1, tfBookNum.getText());
                    int rowsAffected = deletePstmt.executeUpdate(); // DELETE 쿼리를 실행하고, 영향을 받은 행의 수를 반환

                    deletePstmt.close();
                    
                    if(rowsAffected > 0) { // 검색 결과가 DB에 존재하는 경우
                        JOptionPane.showMessageDialog(frame, "삭제가 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);

                        book_management bk_manage = new book_management();
						bk_manage.getFrame().setVisible(true);
						
						frame.setVisible(false); // 기존 화면닫기
                        
                    } else {
                        JOptionPane.showMessageDialog(frame, "도서번호 불일치", "메시지", JOptionPane.ERROR_MESSAGE);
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
