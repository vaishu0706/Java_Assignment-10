import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();
		int num = row;
		for(int i=1; i<=row; i++) {
			int num2 = num;
			for(int j=1; j<=row-i+1; j++) {
				System.out.print(num2+"\t");
			}
		System.out.println(" ");
		num--;
		}
	}
}
