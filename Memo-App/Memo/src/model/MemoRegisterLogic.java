


package model;
import dao.MemoContentDAO;
public class MemoRegisterLogic {

	public boolean execute(MemoContent memo) {
		MemoContentDAO dao=new MemoContentDAO();
		return dao.MemoRegister(memo);
	}
}
