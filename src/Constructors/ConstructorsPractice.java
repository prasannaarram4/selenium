package Constructors;

public class ConstructorsPractice {
	public int i;
	public static void main(String[] args) {
		ConstructorsPractice cp = new ConstructorsPractice(576);
		System.out.println(cp.i);
		
	}
public ConstructorsPractice() {
	
	i = 20;
}
public ConstructorsPractice(int a) {
	i = a;
}
}
