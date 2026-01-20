package servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.Login;
import model.LoginLogic;
import model.PasswordUtil;
/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
			RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/login.jsp");
			dispatcher.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.setCharacterEncoding("UTF-8");
		String userId=request.getParameter("userId");
		String pass=request.getParameter("pass");

//エラーチェック
		if(userId==null ||userId.isEmpty()|| pass==null ||pass.isEmpty()) {
			request.setAttribute("errorMsg", "エラー：空欄の欄があります");
			RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/login.jsp");
			dispatcher.forward(request, response);
			return;
		}
//ここでパスワードをハッシュ化
		PasswordUtil passwordUitl=new PasswordUtil();
		String password=passwordUitl.hashPassword(pass);

		Login login=new Login(userId,password);
//		データベースにあるか確認
		LoginLogic logic=new LoginLogic();
		boolean result=logic.execute(login);

		if(result) {
			HttpSession session=request.getSession();
			session.setAttribute("login", login);
		response.sendRedirect("TopServlet");
		}
//ユーザid パスワードが見つからない場合
		else {request.setAttribute("errorMsg","エラー：入力されたユーザId,パスワードが見つかりません");
		RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/login.jsp");
		dispatcher.forward(request, response);
		return;
		}
	}

}
