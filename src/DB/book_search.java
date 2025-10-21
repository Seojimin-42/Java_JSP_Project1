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

public class book_search {

	private JFrame frame;
	private JTextField tfBookTitle;
	private Connection conn;
	
	private final DefaultTableModel tableModel = new DefaultTableModel();
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					book_search window = new book_search();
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
	public book_search() {
		initialize();
		conn = db.init();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("도서검색");
		frame.setBounds(100, 100, 348, 223);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("도서검색");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBackground(SystemColor.desktop);
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 0, 332, 37);
		frame.getContentPane().add(lblNewLabel);
		lblNewLabel.setOpaque(true);
		
		tfBookTitle = new JTextField();
		tfBookTitle.setBounds(133, 45, 130, 26);
		frame.getContentPane().add(tfBookTitle);
		tfBookTitle.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("도서제목:");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_1.setBounds(67, 47, 69, 26);
		frame.getContentPane().add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("검색");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    String checkSql = "SELECT * FROM `world[202345042]`.`lib` WHERE lib_name = ?";
                    PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
                    checkPstmt.setString(1, tfBookTitle.getText());
                    ResultSet rs = checkPstmt.executeQuery();
                    

                    if(rs.next()) { // 검색 결과가 DB에 존재하는 경우
                        JOptionPane.showMessageDialog(frame, "검색이 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);

                        Vector<Object> libraryData = new Vector<>();  // Vector 객체를 생성하여 검색된 회원 정보를 추가
                        libraryData.add(rs.getString("lib_code")); // 도서 번호를 Vector에 추가
                        libraryData.add(rs.getString("lib_name"));   // 제목을 Vector에 추가
                        libraryData.add(rs.getString("lib_author")); // 저자를 Vector에 추가
                        libraryData.add(rs.getString("lib_publisher"));  // 출판사를 Vector에 추가
                        libraryData.add(rs.getString("lib_price")); // 가격을 Vector에 추가
                        libraryData.add(rs.getString("lib_state")); // 대출여부를 Vector에 추가
                        
                        book_management bk_manage = new book_management(libraryData);
						bk_manage.getFrame().setVisible(true);
						
						frame.setVisible(false); // 기존 화면닫기
                        
                        
                    } else {
                        JOptionPane.showMessageDialog(frame, "도서번호 불일치", "메시지", JOptionPane.ERROR_MESSAGE);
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
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_1.setBounds(164, 139, 69, 37);
		frame.getContentPane().add(btnNewButton_1);
	}

	public JFrame getFrame() {
		return frame;
	}
}
