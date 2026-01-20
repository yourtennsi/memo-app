package servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.PasswordUtil;
import model.RegisterUserLogic;
import model.User;
/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/register.jsp");
		dispatcher.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.setCharacterEncoding("UTF-8");
		String action=request.getParameter("action");

	//		確認画面に飛ばす
		if(action==null) {
			String userId=request.getParameter("userId");
			String pass=request.getParameter("pass");
			String mail=request.getParameter("mail");
			String name=request.getParameter("name");
			String agestr=request.getParameter("age");

//			エラーチェック
			if(userId==null ||userId.isEmpty()||pass==null||pass.isEmpty()||mail==null||mail.isEmpty()||name==null ||name.isEmpty()||agestr==null ||agestr.isEmpty()) {
				request.setAttribute("errorMsg", "エラー：空白の項目があります");
				RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/register.jsp");
				dispatcher.forward(request, response);
				return;
			}
			int age=0;
//			年齢を変換
			try {
			 age=Integer.parseInt(agestr);
			}catch(NumberFormatException e) {
				request.setAttribute("errorMsg", "エラー：年齢は数値を入力してください");
				RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/register.jsp");
				dispatcher.forward(request, response);
				return;
			}

//			Userインスタンスをセッションスコープに保存
			User user=new User(userId,pass,mail,name,age);
			HttpSession session=request.getSession();
			session.setAttribute("user", user);
			RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/registerconfirm.jsp");
			dispatcher.forward(request, response);
		}

	//		登録完了画面に飛ばす
		else if(action.equals("done")) {
//			セッションスコープからuserインスタンスを取り出す
			HttpSession session=request.getSession();
			User user=(User)session.getAttribute("user");
//			パスワードをハッシュ化
			PasswordUtil passwordUitl=new PasswordUtil();
			String pass=passwordUitl.hashPassword(user.getPass());
			user.setPass(pass);

//		usreインスタンスをデータベースに格納

			RegisterUserLogic logic = new RegisterUserLogic();
			boolean result = logic.execute(user);
			if(result) {
//				セッションから削除
				session.removeAttribute("user");
				RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/registerfinish.jsp");
			dispatcher.forward(request, response);}
//			失敗した場合
			else { request.setAttribute("errorMsg", "登録に失敗しました。もう一度登録し直してください。");
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/register.jsp");
			dispatcher.forward(request, response);
			}

		}
	}

}
