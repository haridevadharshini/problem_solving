import java.util.Scanner;
class Tcs13 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean found = false;
		int a[] = new int[n];
		for(int i =0;i<n;i++){
			a[i] = sc.nextInt();
		}
		int key = sc.nextInt();
		int low = 0,high = n-1;
		while(low<=high){
		int mid = (low+high)/2;
		if(a[mid]==key){
			found = true;
			System.out.print(key+ " found at index " + mid);
			break;
		}
		else if(a[mid]< key){
			low = mid +1;
		}
		else{
			high = mid -1;
	}
		}
	if(found == false){
		System.out.print(key + " not found");
		}
	}

}
