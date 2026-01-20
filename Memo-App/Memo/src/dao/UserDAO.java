package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Login;
import model.User;
public class UserDAO {
	private final String JDBC_URL="jdbc:h2:tcp://localhost/~/Memo";
	private final String DB_USER="sa";
	private final String DB_PASS="";

	public User findByLogin(Login login) {
		User user=null;
//		JDBCドライバーの読み込み
		try {
			Class.forName("org.h2.Driver");

		}catch(ClassNotFoundException e) {
			throw new IllegalStateException("ドライバーを読み込めませんでした");
		}
		try (Connection conn=DriverManager.getConnection(JDBC_URL,DB_USER,DB_PASS)){
//			sql文の準備
			String sql="select USER_ID,PASS,MAIL,NAME,AGE from USERS where USER_ID=? AND PASS=?";
			PreparedStatement pStmt=conn.prepareStatement(sql);
			pStmt.setString(1, login.getUserId());
			pStmt.setString(2, login.getPass());
			ResultSet rs=pStmt.executeQuery();

			if(rs.next()) {
				String userId=rs.getString("USER_ID");
				String pass=rs.getString("PASS");
				String mail=rs.getString("MAIL");
				String name=rs.getString("NAME");
				int age=rs.getInt("AGE");
				user=new User(userId,pass,mail,name,age);
			}
		}catch(SQLException e) {
			e.printStackTrace();
			return null;
		}
		return user;
	}

	public boolean RegisterUser(User user) {
//	ドライバーの読み込み
		try {
			Class.forName("org.h2.Driver");
		}
		catch(ClassNotFoundException e) {
			throw new  IllegalStateException("ドライバを読み込めませんでした");
		}
//		データベースの接続
		try(Connection conn=DriverManager.getConnection(JDBC_URL,DB_USER,DB_PASS)){
//		sql文の準備
			String sql="insert into USERS (USER_ID,PASS,MAIL,NAME,AGE )values(?,?,?,?,?)";
			PreparedStatement pStmt=conn.prepareStatement(sql);
			pStmt.setString(1, user.getUserId());
			pStmt.setString(2, user.getPass());
			pStmt.setString(3, user.getMail());
			pStmt.setString(4,user.getName());
			pStmt.setInt(5,user.getAge());

			int result=pStmt.executeUpdate();
			if(result!=1) {
				return false;
			}
		}catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

}
