package test;
import model.Login;
import model.LoginLogic;
public class LoginLogicTest {
	public static void main(String[]args) {
		testExecuteOK();
		testExecuteNG();
	}

	public static void testExecuteOK() {
		Login login=new Login("tanaka","tana12");
		LoginLogic logic=new LoginLogic();
		boolean result=logic.execute(login);
		if(result) {
		System.out.println("testExecuteOK:成功です");
		}
		else {System.out.println("testExecuteOK：失敗です");}
	}


	public static void testExecuteNG() {
		Login login=new Login("yosihara","yosi13");
		LoginLogic logic=new LoginLogic();
		boolean result=logic.execute(login);
		if(!result) {
			System.out.println("testExecuteNG:成功です");
		}
		else {System.out.println("testExecuteNG:失敗です");}
	}
}
