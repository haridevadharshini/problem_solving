import java.util.Scanner;
class Tcs20 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int amount = sc.nextInt();
		double disc=0;
		double finalamount;
		if(amount<1000){
			disc = 0.5 *amount;
		}
		else if(amount>=1000 && amount<5000){
			disc = 0.10 * amount;
		}
		else if(amount>=5000){
			disc = 0.15 * amount;
		}
		finalamount = amount - disc;
		System.out.printf("%.2f\n", finalamount);
}
}

