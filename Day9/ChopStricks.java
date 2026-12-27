package Day9;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int d = sc.nextInt();
		int[] arr = new int[n];
		for(int i=0;i<n;i++){
		    arr[i] = sc.nextInt();
		}
		Arrays.sort(arr);
		int count = 0;
		for(int i=0;i<n-1;i++){
		    if(arr[i+1]-arr[i]<=d){
		        count++;
		        i++;
		    }
		}
		System.out.println(count);
        sc.close();
	}
}
