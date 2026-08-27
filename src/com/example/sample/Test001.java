package com.example.sample;

interface A {
	default void x() {
		System.out.println("TEST");
	}
}

interface B {
	default void x() {
		System.out.println("TEST2");
	}
}


public class Test001 implements A,B{

	public static void main(String[] args) {
		
		System.out.println("TEST");
	}

	@Override
	public void x() {
		// TODO 自動生成されたメソッド・スタブ
		A.super.x();
	}

}
