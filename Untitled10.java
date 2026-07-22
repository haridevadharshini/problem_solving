import java.util.Scanner;
class Untitled10 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int x = a;
		int y = b;
		int z = c;
		while(y!=0){
			int temp = y;
			y = x%y;
			x = temp;
		}
		while(x!=0){
			int temp = x;
			x = z%x;
			z = temp;
		}
		int lcm = (a * b *c) / z;
		System.out.println(lcm);
	}
}
