package serializTest;
import java.io.Serializable;

public class Person implements Serializable{
	private static final long serialVersionUID=1L;
	private String name;
	private String myozi;
	private int age;
	public Person(String name, String myozi, int age) {
		this.name = name;
		this.myozi = myozi;
		this.age = age;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getName() {
		return name;
	}
	public String getMyozi() {
		return myozi;
	}
	public int getAge() {
		return age;
	}
	

}
