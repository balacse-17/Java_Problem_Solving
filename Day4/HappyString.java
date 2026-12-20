package Day4;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            String s = scanner.next();

            char[] arr = s.toCharArray();
            int count = 0;
            boolean bool = true;
            for(int i=0;i<arr.length;i++){
                char ch = Character.toLowerCase(arr[i]);
                if(ch =='a'||ch =='e'||ch =='i'||ch =='o'||ch =='u'){
                    count++;
                }else{
                    count=0;
                }
                if(count>2){
                    System.out.println("Happy");
                    bool = false;
                    break;
                }
            }
            if(bool){
                System.out.println("Sad");
            }
        }
        scanner.close();
    }
}

