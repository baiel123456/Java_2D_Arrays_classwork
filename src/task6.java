import java.util.Scanner;

class task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr=new int[8];
        for(int i = 0; i < arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int count=0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i]>arr[0]){
                count++;
            }

        }
        System.out.println("Count: "+count);

    }}