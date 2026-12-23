package Day6;

import java.util.*;
import java.math.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int t = sc.nextInt();
	    while(t-- >0){
	        int n = sc.nextInt();
	        BigInteger res = BigInteger.ONE;
	        for(int i=2;i<=n;i++){
	            res = res.multiply(BigInteger.valueOf(i));
	        }
	        System.out.println(res);
	    }
        sc.close();
	}
}
