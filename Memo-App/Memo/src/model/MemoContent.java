package model;

public class MemoContent {
	private int id;
	private String userId;
	private String title;
	private String memo;

	public MemoContent(String userId,String title,String memo) {
		this.userId=userId;
		this.title=title;
		this.memo=memo;
	}
	public MemoContent(int id,String userId,String title,String memo) {
		this.id=id;
		this.userId=userId;
		this.title=title;
		this.memo=memo;
}

	public String getUserId() {return userId;}
	public String getTitle() {return title;}
	public String getMemo() {return memo;}
}
