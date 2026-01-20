package model;
  import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

//パスワードをハッシュ化する


public class PasswordUtil {
		public String hashPassword(String password) {

			try {
//				SHA256 を使う宣言
				MessageDigest md = MessageDigest.getInstance("SHA-256");

//				md.にパスワードを変換したものを渡す
				md.update(password.getBytes());

//				アルゴリズムの計算
				byte[] hashBytes = md.digest();

//				計算したばいとをを文字列に変換
			 return Base64.getEncoder().encodeToString(hashBytes);

			}catch(NoSuchAlgorithmException e) {
				throw new RuntimeException("ハッシュ化に失敗しました", e);
			}

		}
}
