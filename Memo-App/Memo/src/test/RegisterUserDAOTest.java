package test;
import dao.UserDAO;
import model.User;
public class RegisterUserDAOTest {
	public static void main(String[]args) {
		RegisterUserDAOTestOK();
	}


	public static void RegisterUserDAOTestOK() {
		User user=new User("kaguyama","kagu32","hanako.kaguyama@kyoto.jp","香具山花子",21);
		UserDAO dao=new UserDAO();
		boolean result=dao.RegisterUser(user);
		if(result) {
			System.out.println("RegisterUserDAOTestOK；成功です");
		}
		else {System.out.println("RegisterUserDAOTestOK:失敗です");}
	}
}
