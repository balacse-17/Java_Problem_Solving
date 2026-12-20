package Day4;

import java.util.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();

        while(t-- > 0){
            String str = sc.nextLine();
            String[] words = str.split(" ");

            for(int i = 0; i < words.length; i++){
                if(words[i].equals(words[i].toUpperCase())){
                    continue;
                }
                char[] arr = words[i].toLowerCase().toCharArray();
                arr[0]-=32;
                words[i] = new String(arr);
            }

            System.out.println(String.join(" ", words));
        }
        sc.close();
    }
}