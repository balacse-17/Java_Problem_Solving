package Day9;

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            long[] s = new long[n];
            for (int i = 0; i < n; i++) {
                s[i] = scanner.nextLong();
            }
            long min = Long.MAX_VALUE;
            for(int i=0;i<n;i++){
                for(int j=i+1;j<n;j++){
                    if(s[i]==s[j]){
                        min=0L;
                        break;
                    }
                    else if(s[i]<s[j]){
                        if(s[j]-s[i]<min){
                            min = s[j]-s[i];
                        }
                    }
                    else{
                        if(s[i]-s[j]<min){
                            min = s[i]-s[j];
                        }
                    }
                }
            }
            System.out.println(min);
        }
        scanner.close();
    }
}
