package patterns;

public class p {
	 
//		 1      1
//		 12    21
//		 123  321
//		 12344321
		
		public static void main(String[] args) {
			for(int i=1;i<=5;i++) {
				for(int j=1;j<=i;j++) {
					System.out.print(j+"");
				}
				for(int s=5;s>i;s--) {
					System.out.print("  ");
				}
				
				for(int j=i;j>=1;j--) {
					System.out.print(j+"");
				}
				System.out.println();
			}
			
			for(int i=5;i>=1;i--) {
				for(int j=1;j<=i;j++) {
					System.out.print(j+"");
				}
				
				for(int s=5;s>i;s--) {
					System.out.print("  ");
				}
				
				for(int j=i;j>=1;j--) {
					System.out.print(j+"");
				}
				System.out.println();
			}
		}
	
	 
}
