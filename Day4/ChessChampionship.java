package Day4;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int t = sc.nextInt();
	    while(t-- > 0){
	        int p = sc.nextInt();
	        sc.nextLine();
	        String str = sc.nextLine();
	        int c = 0;
	        int n = 0;
	        for(int i=0;i<str.length();i++){
	            if(str.charAt(i) == 'C'){
                    c++;
                }
                else if(str.charAt(i) == 'N'){
                    n++;
                }
	        }
	        if(c > n){
                System.out.println(60 * p);
            }
            else if(c == n){
                System.out.println(55 * p);
            }
            else{
                System.out.println(40 * p);
            }
	    }
        sc.close();
	}
}

