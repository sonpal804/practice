package test;

record Employee(String name, int age) {
}

public class RecordTest {

    public static void main(String[] args) {
        Employee e = new Employee("Alice", 30);
		System.out.println(e);
        }

}
