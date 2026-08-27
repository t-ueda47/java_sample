package ets;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Test {

	final static int MEMBER_5 =5;
	final static int MEMBER_4 =4;
	final static int MEMBER_3 =3;
	final static int MEMBER_2 =2;
	final static int MEMBER_1 =1;

	final static int NUMBER_GROUP_1 = 10;
	final static int NUMBER_GROUP_2 = 3;
	final static int NUMBER_GROUP_3 = 5;
	final static int NUMBER_GROUP_4 = 2;
	final static int NUMBER_GROUP_5 = 3;

	public static void main(String[] args) {

		List<List<Member>> teamList = new ArrayList<>();

		//10グループ作成
		for(int i = 0; i < NUMBER_GROUP_5; i++) {

			List<Member> memberList = new ArrayList<>();

			//5人を選出
			for(int j = 0; j < MEMBER_5; j++) {

				memberList.add(makeMember());

			}
			teamList.add(memberList);
		}


		for(int i = 0; i < NUMBER_GROUP_4; i++) {

			List<Member> memberList = new ArrayList<>();

			for(int j = 0; j < MEMBER_4; j++) {

				memberList.add(makeMember());

			}
			teamList.add(memberList);
		}


		for(int i = 0; i < NUMBER_GROUP_3; i++) {

			List<Member> memberList = new ArrayList<>();

			//4人を選出
			for(int j = 0; j < MEMBER_3; j++) {

				memberList.add(makeMember());

			}
			teamList.add(memberList);
		}

		for(int i = 0; i < NUMBER_GROUP_2; i++) {

			List<Member> memberList = new ArrayList<>();

			//4人を選出
			for(int j = 0; j < MEMBER_2; j++) {

				memberList.add(makeMember());

			}
			teamList.add(memberList);
		}

		for(int i = 0; i < NUMBER_GROUP_1; i++) {

			List<Member> memberList = new ArrayList<>();

			//4人を選出
			for(int j = 0; j < MEMBER_1; j++) {

				memberList.add(makeMember());

			}
			teamList.add(memberList);
		}

		System.out.println("チーム数："+teamList.size());


		for(List<Member> member : teamList) {

			for(Member m : member) {

				System.out.print(m.name());
				System.out.print(",");
			}
			System.out.print("\n");
		}

	}


	//メンバー作成
	public static Member makeMember() {

		Random random = new Random();

		int size = Member.values().length;
		int number = random.nextInt(size);

		Member member = Member.values()[number];

		return member;


	}

	protected enum Member{
		A,B,C,D
	}

}
