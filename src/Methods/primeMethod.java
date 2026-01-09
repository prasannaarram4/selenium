package Methods;
// 
public class primeMethod {
	public static void prime() {
		int num=234;
		int count = 0;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("is prime number");
		}
		else {
			System.out.println("is not prime nuber");
		}
	
	}
}


// 
//
//
//
//
//public class primeMethod1 {
// 
//    // Method with parameter and without return type
//
//    public static void prime(int num) {
// 
//        int count = 0;
// 
//        for (int i = 1; i <= num; i++) {
//
//            if (num % i == 0) {
//
//                count++;
//
//            }
//
//        }
// 
//        if (count == 2) {
//
//            System.out.println(num + " is a prime number");
//
//        } else {
//
//            System.out.println(num + " is not a prime number");
//
//        }
//
//    }
// 
//    public static void main(String[] args) {
//
//        prime(23);   // passing parameter
//
//    }



 