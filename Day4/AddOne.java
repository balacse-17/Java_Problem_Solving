package Day4;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		sc.nextLine();
		while(t-- > 0){
		    String str = sc.nextLine();
		    char[] arr = str.toCharArray();
		    int i=arr.length-1;
		    while(i>=0){
		        if(arr[i]!='9'){
		            arr[i]++;
		            break;
		        }
		        else{
		            arr[i] = '0';
		            i--;
		        }
		    }
		    if(i<0){
		        System.out.println("1"+new String(arr));
		    }
		    else{
		        System.out.println(new String(arr));
		    }
		}
        sc.close();
	}
}

