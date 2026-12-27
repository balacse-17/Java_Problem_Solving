package Day9;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-->0){
		    int n = sc.nextInt();
		    int k = sc.nextInt();
		    long[] arr = new long[n];
		    for(int i=0;i<n;i++){
		        arr[i] = sc.nextLong();
		    }
		    Arrays.sort(arr);
		    long son = 0;
		    long dad = 0;
		    k = Math.min(k, n-k);
            for(int i = 0; i < n; i++){
                if(i < k){
                    son += arr[i];
                }
                else{
                    dad += arr[i];
                }
            }
		    System.out.println(dad - son);
		}
        sc.close(); 
	}
}
