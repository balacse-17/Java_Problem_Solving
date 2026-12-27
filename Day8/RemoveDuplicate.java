import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- >0){
		    int n = sc.nextInt();
		    int[] arr = new int[n];
		    for(int i=0;i<n;i++){
		        arr[i] = sc.nextInt();
		    }
		    int count = n;
		    for(int i=0;i<n-1;i++){
		        if(arr[i]==arr[i+1]){
		            count--;
		            arr[i]=-1;
		        }
		    }
		    System.out.println(count);
		    for(int i=0;i<n;i++){
		        if(arr[i]==-1){
		            continue;
		        }
		        System.out.print(arr[i]+" ");
		    }
		    System.out.println();
		}
        sc.close();
	}
}
