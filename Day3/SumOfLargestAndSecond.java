package Day3;

import java.util.*;

class SumOfLargestAndSecond {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            Arrays.sort(a);
            int x=2;
            while(a[n-1]==a[n-x]){
                x++;
            }
            System.out.println(a[n-1]+a[n-x]);
            
        }
        scanner.close();
    }
}

