package Day3;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- >0){
		    int n = sc.nextInt();
		    int[] arr = new int[n*2];
		    for(int i=0;i<n*2;i++){
		        arr[i] = sc.nextInt();
		    }
		    Arrays.sort(arr);
		    boolean occurs = false;
		    for(int i=2;i<n*2;i++){
		        if(arr[i]==arr[i-2]){
		            occurs = true;
		            break;
		        }
		    }
		    if(occurs){
		        System.out.println("No");
		    }
		    else{
		        System.out.println("Yes");
		    }
		}
        sc.close();
	}
}

