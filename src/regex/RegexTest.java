package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 定義済の文字クラス
 * \d：いずれか数字[0-9]と同じ
 * \d{2,4}：2回以上4回以下。
 * \w：英字・数字・アンダーバー。[a-zA-Z_0-9]と同じ。
 * \s：空白文字（スペース、タブ文字、改行文字など）
 */

public class RegexTest {

	public static void main(String[] args) {

		String mat = "[a-z]{3}"; //小文字のアルファベット3文字
		String target = "abz"; //
		System.out.println(target.matches(mat));

		//--------------------------------------------------------
		//数字3桁にマッチするか
		target = "123";
		String regex = "\\d{3}"; // 数字3桁

		boolean result = target.matches(regex);
		System.out.println(result); // true

		//--------------------------------------------------------
		/*
		 * 部分一致をしたい場合
		 * もし "abc" の中に "a" や "bc" などが含まれているかを調べたいなら
		 * PatternとMatcherを使います
		 * matches()→"abc"が[a-z]{3}に完全一致するか
		 * find()→部分一致。 "123abc456"の中に[a-z]{3}が含まれているか
		 * 
		 */
		regex = "[a-z]{3}";
		target = "123abc456";

		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(target);

		if (matcher.find()) {
			System.out.println("部分一致しました！");
		}

		//--------------------------------------------------------
		//電話番号の形式をチェック（例：090-1234-5678）
		target = "090-1234-5678";
		regex = "\\d{2,4}-\\d{2,4}-\\d{4}";

		pattern = Pattern.compile(regex);
		matcher = pattern.matcher(target);

		if (matcher.find()) {
			System.out.println("電話番号の形式に一致しました！");
		} else {
			System.out.println("一致しませんでした。");
		}
		//--------------------------------------------------------
		//文字列からすべての数字を抽出
		target = "商品コード: A123B456C789";
		pattern = Pattern.compile("\\d+");
		matcher = pattern.matcher(target);

		while (matcher.find()) {
			System.out.println("見つかった数字: " + matcher.group());
		}

	}
}
