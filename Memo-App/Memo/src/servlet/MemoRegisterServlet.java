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
import model.MemoContent;
import model.MemoRegisterLogic;
/**
 * Servlet implementation class MemoRegisterServlet
 */
@WebServlet("/MemoRegisterServlet")
public class MemoRegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public MemoRegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		ログインしてなかったらログインページへリダイレクト
		HttpSession session=request.getSession();
		Login login=(Login)session.getAttribute("login");
		if(login==null||login.getUserId()==null) {
			response.sendRedirect("LoginServlet");
		}
		else {
		RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/memoregister.jsp");
		dispatcher.forward(request, response);}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.setCharacterEncoding("UTF-8");
		String action=request.getParameter("action");
//		登録確認画面にとばす
		if(action==null) {
			String userId=request.getParameter("userId");
			String title=request.getParameter("title");
			String memo=request.getParameter("memo");
//			エラーチェック
			if(userId==null|| userId.isEmpty()||title==null ||title.isEmpty()||memo==null ||memo.isEmpty()) {
				request.setAttribute("errorMsg", "エラー：空白の欄があります");
				RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/memoregister.jsp");
				dispatcher.forward(request, response);
				return;
			}
//			メモインスタンスをセッションスコープに格納
			MemoContent memocontent=new MemoContent(userId,title,memo);
			HttpSession session =request.getSession();
			session.setAttribute("memocontent",memocontent );

			RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/memoregisterconfirm.jsp");
			dispatcher.forward(request, response);

		}
//		登録完了画面に飛ばす
		else if(action.equals("done")) {
			HttpSession session=request.getSession();
			MemoContent memocontent=(MemoContent)session.getAttribute("memocontent");
//			データベースにメモ内容を登録
			MemoRegisterLogic logic=new MemoRegisterLogic();
			boolean result=logic.execute(memocontent);
//			登録できた場合

			if(result) {
			RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/memoregisterfinish.jsp");
			dispatcher.forward(request, response);}

			else {
				request.setAttribute("errorMsg","エラー：登録できませんでした");
				RequestDispatcher dispatcher=request.getRequestDispatcher("WEB-INF/jsp/memoregisterconfirm.jsp");
				dispatcher.forward(request, response);
				return;
			}
		}

	}

}
