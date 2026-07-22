import java.util.Scanner;
class Tcs19 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(n<0)
			System.out.println("Invalid");
		else if(n==1){
			System.out.println("2000");
		}
		else if(n == 2 || n==3){
			System.out.println("5000");
		}
		else if(n >=4 && n<=6){
			System.out.println("9000");
		}
		else{
			System.out.println("15000");
		}
		}
}
