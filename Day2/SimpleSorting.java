package Day2;

import java.util.*;


class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i=0;i<n;i++){
		    arr[i] = sc.nextInt();
		}
		Arrays.sort(arr);
// 		boolean swap = false;
// 		do{
// 		    swap = false;
// 		    for(int i=1;i<n;i++){
// 		        if(arr[i]<arr[i-1]){
// 		            int temp = arr[i];
// 		            arr[i] = arr[i-1];
// 		            arr[i-1] = temp;
// 		            swap = true;
// 		        }
// 		    }
// 		}while(swap);
		for(int i=0;i<n;i++){
		    System.out.println(arr[i]);
		}
        sc.close();
	}
}

