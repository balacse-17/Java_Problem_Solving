package Day4;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		sc.nextLine();
		while(t-- >0){
		    String str1 = sc.nextLine();
		    String str2 = sc.nextLine();
		    for(int i=0;i<str1.length();i++){
		        if(str1.charAt(i)==str2.charAt(i)){
		            System.out.print("G");
		        }
		        else{
		            System.out.print("B");
		        }
		    }
		    System.out.println();
		}
sc.close();
	}
}

