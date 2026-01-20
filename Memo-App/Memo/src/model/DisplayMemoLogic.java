package model;
import java.util.List;

import dao.MemoContentDAO;

public class DisplayMemoLogic {
	public List<MemoContent> execute(String userId){
		MemoContentDAO dao=new MemoContentDAO();
		return dao.DisplayMemo(userId);
	}
}
