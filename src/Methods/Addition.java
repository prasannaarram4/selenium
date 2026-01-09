package Methods;

public class Addition {
		//without return type with parameter
		
		public static void sum(String a,String b,String d){
			String c=a+b;
			System.out.println(c);
			System.out.println(d);	
		}



public static void sub(int a ,int b ,String d) {
	int c= a-b;
	System.out.println(c);
	System.out.println(d);
}


public static void mul(int a, int b,String d) {
	int c = a*b;
	System.out.println(c);
	System.out.println(d);
}


public static void div1(int a , int b, String d) {
	int c = a/b;
	System.out.println(c);
	System.out.println(d);
}


public static void si(int p, int t, int r,String d) {
	int si =(p * t * r)/100;
	System.out.println(si);
	System.out.println(d);
}
}