import java.util.Scanner;

class task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        for(int i=0;i< arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i < arr.length; i++){
            arr[i]+=5;
            System.out.print(arr[i]+" ");
        }



        }}