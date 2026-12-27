package Day9;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		sc.nextLine();
		while(t-- >0){
		    String str = sc.nextLine();
		    int n = str.length();
		    char[] ch = new char[n];
		    int top = -1;
		    char[] sch = str.toCharArray();
		    for(int i=0;i<n;i++){
		        if(sch[i]=='('){
		            ch[++top]='(';
		        }
		        else{
		            if(top==-1){
		                top=1;
		                break;
		            }
		            if(ch[top]=='('){
		                top--;
		                continue;
		            }
		            else{
		                top = 1;
		                break;
		            }
		        }
		    }
		    if(top!=-1){
		        System.out.println(0);
		    }
		    else{
		        System.out.println(1);
		    }
		}
        sc.close();
	}
}
