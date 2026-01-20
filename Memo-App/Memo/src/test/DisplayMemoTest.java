package test;
import java.util.ArrayList;
import java.util.List;

import dao.MemoContentDAO;
import model.MemoContent;
public class DisplayMemoTest {

	public static void main(String[]args) {
		DisplayMemoTestOK();
		DisplayMemoTestNG();
	}

	public static void DisplayMemoTestOK() {
		MemoContentDAO dao=new MemoContentDAO();
		List<MemoContent>memocontent=new ArrayList<>();
		memocontent=dao.DisplayMemo("maki");
		if(memocontent!=null) {
			System.out.println("DisplayMemoTestOK:成功です");
		}
		else {System.out.println("DisplayMemoTestOK:失敗です");}

	}

	public static void DisplayMemoTestNG() {
		MemoContentDAO dao=new MemoContentDAO();
		List<MemoContent>memocontent=new ArrayList<>();
		memocontent=dao.DisplayMemo("yamamura");

		if(memocontent==null ||memocontent.isEmpty()) {
			System.out.println("DisplayMemoTestNG:成功です");
		}
		else {System.out.println("DisplayMemoTestNG:失敗です");}
	}
}
