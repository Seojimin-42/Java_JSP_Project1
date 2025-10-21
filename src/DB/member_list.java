package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.mysql.cj.jdbc.result.ResultSetMetaData;

import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.awt.event.ActionEvent;

public class member_list {

	private JFrame frame;
	private JTable table;
	private Connection conn;
	
	private static DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					member_list window = new member_list();
					window.frame.setVisible(true);
					window.frame.setLocation(500, 90);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public member_list() {
		initialize();
		conn = db.init(); // DB연동
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("회원목록");
		frame.setBounds(100, 100, 490, 529);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("새로고침");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String sql = "SELECT * FROM member"; // sql 쿼리문 정의
					PreparedStatement pstmt = conn.prepareStatement(sql); // 데이터베이스 연결 객체(conn)를 사용하여 PreparedStatement 객체를 생성
					ResultSet rs = pstmt.executeQuery(); // 결과를 저장
					
					setTableFromDB(rs);
					
					pstmt.close();
					rs.close();
					
				} catch (SQLException e1) { // SQL 발생 시 처리하기 위한 블록
					e1.printStackTrace(); // 오류 발생 시, 스택 트레이스 출력
				}
				
			}

		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 11));
		btnNewButton.setBounds(22, 10, 81, 31);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("등록");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				member_registration mem_regis = new member_registration();
				mem_regis.getFrame().setVisible(true);
				mem_regis.getFrame().setLocation(650, 230);
				
				frame.setVisible(false);
				
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1.setBounds(106, 10, 63, 31);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("조회");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				member_search mem_sch = new member_search();
				mem_sch.getFrame().setVisible(true);
				mem_sch.getFrame().setLocation(595, 250);
				
				frame.setVisible(false);
			}
		});
		btnNewButton_1_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1_1.setBounds(172, 10, 63, 31);
		frame.getContentPane().add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("수정");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				member_modify mem_mfy = new member_modify();
				mem_mfy.getFrame().setVisible(true);
				mem_mfy.getFrame().setLocation(570, 270);
				
				frame.setVisible(false);
			}
		});
		btnNewButton_1_1_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1_1_1.setBounds(239, 10, 63, 31);
		frame.getContentPane().add(btnNewButton_1_1_1);
		
		JButton btnNewButton_1_1_1_1 = new JButton("삭제");
		btnNewButton_1_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				member_delete mem_del = new member_delete();
				mem_del.getFrame().setVisible(true);
				mem_del.getFrame().setLocation(600, 270);
				
				frame.setVisible(false);
			}
		});
		btnNewButton_1_1_1_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1_1_1_1.setBounds(305, 10, 63, 31);
		frame.getContentPane().add(btnNewButton_1_1_1_1);
		
		JButton btnNewButton_2 = new JButton("돌아가기");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Main main = new Main();
				main.getFrame().setVisible(true);
				main.getFrame().setLocation(270, 45);
				
				frame.setVisible(false); // 현재 창 닫기
				
			}
		});
		btnNewButton_2.setFont(new Font("굴림", Font.BOLD, 11));
		btnNewButton_2.setBounds(371, 10, 81, 31);
		frame.getContentPane().add(btnNewButton_2);
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "\uD68C\uC6D0\uBAA9\uB85D", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel.setBounds(0, 51, 476, 435);
		frame.getContentPane().add(panel);
		
		JScrollPane scrollPane = new JScrollPane();
		panel.add(scrollPane);
		
		table = new JTable(tableModel);
		scrollPane.setViewportView(table);
		
	}

	public JFrame getFrame() {
		return frame;
	}
	
	public void setTableFromDB(ResultSet rs) throws SQLException {

		Vector<String> columnNames = new Vector<String>();
		columnNames.add("이름");
		columnNames.add("주민번호");
		columnNames.add("전화번호");
		columnNames.add("주소"); // 1행 한글로 수정
		
		int cnt = columnNames.size();
		
		/* for(String column : columnNames) {
			System.out.println(column);
		} 디버깅용 */
		
		Vector<Vector<Object>> data = new Vector<Vector<Object>>(); // 데이터 행을 저장할 벡터를 생성함.
		while(rs.next()) {
			Vector<Object> row = new Vector<Object>(); // 하나의 행을 저장할 벡터를 생성함
			for(int i = 1; i <= cnt; i++) {  // 각 컬럼의 데이터를 읽어와 행 벡터에 추가함.
				row.add(rs.getObject(i));
			}
			data.add(row); // 행 벡터를 데이터 벡터에 추가함.
				
		}
		
		tableModel.setDataVector(data, columnNames);  // 읽어온 데이터와 컬럼 이름을 테이블 모델에 설정함.
	}
	
	public member_list(Vector<Object> memberData) { // member_list 생성자, 검색된 회원 데이터를 인자로 받음
		initialize();  // GUI 요소들을 초기화하는 메서드 호출
		conn = db.init(); // DB연동을 여기서 초기화

        if (!memberData.isEmpty()) { // 전달된 데이터가 비어 있지 않은지 확인
            Vector<Vector<Object>> data = new Vector<>(); // 행 데이터를 저장할 벡터 생성
            data.add(memberData); // 검색된 회원 데이터를 행 데이터 벡터에 추가

            Vector<String> columnNames = new Vector<>(); // 열 이름을 저장할 벡터 생성
            columnNames.add("이름"); // 열 이름 "이름" 추가
            columnNames.add("주민번호"); // 열 이름 "주민번호" 추가
            columnNames.add("전화번호"); // 열 이름 "전화번호" 추가
            columnNames.add("주소"); // 열 이름 "주소" 추가

            tableModel.setDataVector(data, columnNames); // 테이블 모델에 데이터와 열 이름 설정
        }
    }
	
	
}
