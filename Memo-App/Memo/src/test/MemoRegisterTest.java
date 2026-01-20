package test;

import dao.MemoContentDAO;
import model.MemoContent;

public class MemoRegisterTest {

	public static void main(String[] args) {
		MmemoRegisterTestOK();
	}

	public static void MmemoRegisterTestOK() {
		MemoContent memo=new MemoContent("maki","今日の夜ご飯","カレーライス");
		MemoContentDAO memoDAO=new MemoContentDAO();
		boolean result=memoDAO.MemoRegister(memo);
		if(result) {
			System.out.println("MemoRegisterTestOK:成功です");

		}
		else {System.out.println("MemoRegisterTestOK:失敗です");}
	}
}

