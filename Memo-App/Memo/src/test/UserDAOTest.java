package test;
import dao.UserDAO;
import model.Login;
import model.User;

public class UserDAOTest {
	public static void main(String[]args) {
	testfindByLoginOK();
	testfindByLoginNG();

	}
	public static void testfindByLoginOK() {
		Login login=new Login("tanaka","tana12");
		UserDAO dao=new UserDAO();
		User result=dao.findByLogin(login);
		if(result!=null &&
				result.getUserId().equals("tanaka")&&
				result.getPass().equals("tana12")&&
				result.getMail().equals("kumi.tanaka@kyoto.jp")&&
				result.getName().equals("田中久美")&&
				result.getAge()==26) {
			System.out.println("testfindByLoginOK:成功しました");
			}
		else {System.out.println("testfindByLoginOK：失敗しました");

		}

	}
	public static void testfindByLoginNG() {
		Login login=new Login("yosihara","yosi13");
		UserDAO dao=new UserDAO();
		User result=dao.findByLogin(login);
		if(result==null) {
			System.out.println("testfindByLoginNG:成功しました");

		}
		else {System.out.println("testfindByLoginNG:失敗しました");}
	}

}
