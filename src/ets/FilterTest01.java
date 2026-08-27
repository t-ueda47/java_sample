package ets;

import java.util.OptionalDouble;
import java.util.stream.IntStream;

public class FilterTest01 {

	public static void main(String[] args) {


		int[] intArray = {10,2,4,51,2};
		OptionalDouble x =IntStream.of(intArray).average();
		System.out.println(x);

	}

}
