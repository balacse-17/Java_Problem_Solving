package Day2;
import java.util.*;

import java.math.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for(int i=0;i<t;i++){
		    int n = sc.nextInt();
		    BigInteger res = new BigInteger("1");
		    for(int j=1;j<=n;j++){
		        res = res.multiply(BigInteger.valueOf(j));
		    }
		    System.out.println(res);
		}
        sc.close();
	}
}
