import java.util.Scanner;

class task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr={4,7,9,2,5,8,1,6};
        for(int i=0;i<arr.length;i++){
            if(i%2==0) {
                System.out.print(arr[i] + " ");
            }

        }

    }}