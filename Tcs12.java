import java.util.*;
class Tcs12 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int  n = sc.nextInt();
		int a[] = new int[n];
		boolean found=false;
		for(int i =0;i<n;i++){
			a[i] = sc.nextInt();
		}
		int key = sc.nextInt();
		for(int i =0;i<n;i++){
			if(a[i] == key){
				System.out.println(key + " is found on index " + i);
				found = true;
			}
		}
		if(found == false)
			System.out.println(key+ " is not found");
	}
}
