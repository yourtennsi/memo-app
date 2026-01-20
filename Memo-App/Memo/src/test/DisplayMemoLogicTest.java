package test;
import java.util.ArrayList;
import java.util.List;

import model.DisplayMemoLogic;
import model.MemoContent;
public class DisplayMemoLogicTest {

	public static void main(String[]args){
		DispalayMemoLogicOK();
		DispalayMemoLogicNG();
	}

	public static void DispalayMemoLogicOK() {
		DisplayMemoLogic logic=new DisplayMemoLogic();
		List<MemoContent> memoList=new ArrayList<>();
		memoList=logic.execute("maki");
		if(memoList!=null) {
			System.out.println("DispalayMemoLogicOK;成功です");
		}
		else {System.out.println("DispalayMemoLogicOK;失敗です");}

	}

	public static void DispalayMemoLogicNG() {
		DisplayMemoLogic logic=new DisplayMemoLogic();
		List<MemoContent> memoList=new ArrayList<>();
		memoList=logic.execute("yamaguti");
		if(memoList==null ||memoList.isEmpty()) {
			System.out.println("DispalayMemoLogicNG:成功です");

		}
		else {System.out.println("DispalayMemoLogicNG:失敗です");}
	}
}
