package codingal.SecondSetOfClasses.ClassTwentyNine;

import java.util.Scanner;

class BinarySearch {
    int binarySearch(int[] arr, int x){
        int l = 0;
        int r = arr.length - 1;

        while (l<=r){
            int m = l + (r-1)/2;
            if (arr[m] == x)
                return m;
            if (arr[m] < x)
                l = m + 1;
            else 
                r = m-1;
        }
        return -1;
    }
    
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number of elements in the arry: ");
        int n = scn.nextInt();
        
        int arr[] = new int[n];
        System.out.println("Enter the elements of the array (sorted): ");
        for (int i = 0; i < n; i++) {
            arr[i] = scn.nextInt();
        }

        System.out.print("Enter the element to find: ");
        int x = scn.nextInt();

        BinarySearch ob = new BinarySearch();
        int result = ob.binarySearch(arr, x);
        
        System.out.print("The ceil of " + x + " is " + arr[result+1]);
        System.out.print("The floor of " + x + " is " + arr[result-1]);

       
        scn.close();
    }
}
