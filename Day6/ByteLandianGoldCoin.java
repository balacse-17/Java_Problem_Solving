

import java.util.*;

class Codechef
{
    static long solve(int n) {
        if (n < 12) {
            return n;
        }
        long res = solve(n/2) + solve(n/3) + solve(n/4);
        return Math.max(n, res);
    }
    
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            System.out.println(solve(n));
        }
        sc.close();
	}
}

