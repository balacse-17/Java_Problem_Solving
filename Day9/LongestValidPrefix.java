package Day9;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		sc.nextLine();
		while(t-->0){
		    String str = sc.nextLine();
		    char[] sch = str.toCharArray();
		    int n = str.length();
		    char[] ch = new char[n];
		    int top = -1;
		    int count = 0;
		    for(int i=0;i<n;i++){
		        if(sch[i]=='>' && top==-1){
		            break;
		        }
		        else if(sch[i]=='>' && ch[top]=='<'){
                    top--;
                    if(top==-1){
                        count=i+1;
                    }
                }
		        else if(sch[i]=='<'){
		            ch[++top]='<';
		        }
		    }
		    System.out.println(count);
		}
        sc.close();
	}
}
