package Day6;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- >0){
		    int n = sc.nextInt();
		    int m = sc.nextInt();
		    if(n<m){
		        System.out.println("FIRST");
		    }
		    if(n>m){
		        System.out.println("SECOND");
		    }
		    if(n==m){
		        System.out.println("ANY");
		    }
		}
        sc.close();
	}
}
