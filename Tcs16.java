import java.util.*;
class Tcs16 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a[] = new int[n];
		for(int i =0;i<n;i++){
			a[i] = sc.nextInt();
		}
		for(int i =0;i<n-1;i++){
			int mid = i;
			for(int j = i+1;j<n;j++){
				if(a[j]<a[mid])
					mid = j;
			}
			int temp = a[i];
			a[i]=a[mid];
			a[mid] = temp;
		}
		System.out.println(Arrays.toString(a));
		}
}
