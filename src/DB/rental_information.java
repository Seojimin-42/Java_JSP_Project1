package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class rental_information {

	private JFrame frame;
	private Connection conn;
	
	private final DefaultTableModel tableModel = new DefaultTableModel();
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					rental_information window = new rental_information();
					window.frame.setVisible(true);
					window.frame.setLocation(500, 140);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public rental_information() {
		 initialize();
	     conn = db.init();
	     loadRentalInformation();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("대여정보");
		frame.setBounds(100, 100, 508, 524);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("돌아가기");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Main main = new Main();
				main.getFrame().setVisible(true);
				main.getFrame().setLocation(270, 45);
				
				frame.setVisible(false); // 현재 창 닫기
			}
		});
		btnNewButton.setBounds(197, 10, 97, 33);
		frame.getContentPane().add(btnNewButton);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 52, 468, 423);
		frame.getContentPane().add(scrollPane);
		
		table = new JTable(tableModel); // JTable을 생성하면서 DefaultTableModel을 설정
		scrollPane.setViewportView(table);
	}

	public JFrame getFrame() {
		return frame;
	}

	 private void loadRentalInformation() {
	        try {
	            String selectSql = "SELECT rent_no, mem_name, mem_phone, lib_name, lib_code, rent_date FROM `world[202345042]`.`rent`";
	            PreparedStatement pstmt = conn.prepareStatement(selectSql);
	            ResultSet rs = pstmt.executeQuery();

	            Vector<String> columnNames = new Vector<String>();
	            columnNames.add("대여번호");
	            columnNames.add("회원이름");
	            columnNames.add("회원전화");
	            columnNames.add("도서이름");
	            columnNames.add("도서번호");
	            columnNames.add("날짜");

	            Vector<Vector<Object>> data = new Vector<Vector<Object>>();
	            while (rs.next()) {
	                Vector<Object> row = new Vector<Object>();
	                row.add(rs.getObject("rent_no"));
	                row.add(rs.getObject("mem_name"));
	                row.add(rs.getObject("mem_phone"));
	                row.add(rs.getObject("lib_name"));
	                row.add(rs.getObject("lib_code"));
	                row.add(rs.getObject("rent_date"));
	                data.add(row);
	            }
	            tableModel.setDataVector(data, columnNames);

	            pstmt.close();
	            rs.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	 }
}
