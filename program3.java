import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		char ch = 'A';
		for(int i=1; i<=row; i++) {
		char cha = ch; 
			for(int j=1; j<=i; j++) {
				System.out.print(cha+++"\t");
			}
		System.out.println(" ");
		ch++;
		}
	}
}
