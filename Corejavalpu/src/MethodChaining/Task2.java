package MethodChaining;

public class Task2 {
private String name;
private int age;
private String Class;

public Task2 setName(String name) {
	this.name=name;
	return this;
}

public Task2 setAge(int age) {
	this.age=age;
	return this;
}

public Task2 setClass(String Class) {
	this.Class=Class;
	return this;
}

public int getAge() {
	return age;
}

public static void main(String[] args) {
	Task2 t=new Task2().setName("Avni").setAge(22).setClass("MCA");
	System.out.println(t.getAge());
}
}
