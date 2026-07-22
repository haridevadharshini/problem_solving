import java.util.Scanner;
class Tcs8
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int power = String.valueOf(a).length();
		int temp = a;
		int total = 0;
		while(temp!=0){
			int b = temp%10;
			total += (int)Math.pow(b,power);
			temp = temp/10;
		}
		if(a == total)
		System.out.println("Armstrong");
		else
			System.out.println("Not Armstrong");
	}
}
