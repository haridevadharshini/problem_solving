import java.util.Scanner;
class Tcs7 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b= a;
		int rev = 0;
		while(a!=0){
			int temp = a%10;
			rev = rev * 10 + temp;
			a = a/10;
		}
		if(b == rev){
			System.out.println("Palindrome");
		}
		else{
			System.out.println("Not Palindrome");
		}
	}
}
