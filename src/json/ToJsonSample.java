package json;

import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;

/**
 * JavaオブジェクトからJSONへの変換
 * @author ueda
 *
 */
public class ToJsonSample {

	static String strUser;
	static String strUserList;
	static String strPost;

	static Gson gson = new Gson();

	public static void main(String[] args) {
		javaToJson();
		jsonToJava();
	}

	/**
	 * JavaオブジェクトからJSONへの変換
	 */
	public static void javaToJson(){

		User user1 = new User("bob@jmail.com", null);       //fullnameにnullをセット
		User user2 = new User("jeff@jmail.com", "Jeff");

		//-----------------------------------------------------------------------------
		// JavaオブジェクトからJSONへの変換：User
		strUser = gson.toJson(user1);

        System.out.println("ユーザー: " + strUser);

		//-----------------------------------------------------------------------------
        // JavaオブジェクトからJSONへの変換：List
		List<User> userList = new ArrayList<User>();

		userList.add(user1);
		userList.add(user2);

		strUserList = gson.toJson(userList);

        System.out.println("ユーザーリスト: " + strUserList);

		//-----------------------------------------------------------------------------
        // JavaオブジェクトからJSONへの変換：Post
        Post newPost = new Post(userList.get(0), "postTitle", "postContent");
        Comment comment = new Comment("comment_author", "comment_comment");
        newPost.comments.add(comment);
        newPost.comments.add(comment);

        strPost = gson.toJson(newPost);

        // JavaオブジェクトからJSONへの変換：フィールドにListを含むオブジェクト
        System.out.println("コメント付き投稿: " + strPost);
	}


	/**
	 * JSONからJavaへの変換
	 */
	public static void jsonToJava(){

		User user = gson.fromJson(strUser,User.class);

        System.out.println("**********************************************************");
        System.out.println("ユーザー:email= " + user.email);
        System.out.println("ユーザー:name= " + user.fullname);
        System.out.println("------------------------------------------");

        List<User> userList = gson.fromJson(strUserList,List.class);
        System.out.println("ユーザー:= " + userList.get(0));
        System.out.println("ユーザー:= " + userList.get(1));
        System.out.println("------------------------------------------");

        Post userPost = gson.fromJson(strPost, Post.class);
        System.out.println("ユーザー:= " + userPost.title);
        System.out.println("ユーザー:= " + userPost.content);
        System.out.println("ユーザー:= " + userPost.author.email);
        System.out.println("ユーザー:= " + userPost.author.fullname);
        System.out.println("ユーザー:= " + userPost.comments.size());

	}




}
