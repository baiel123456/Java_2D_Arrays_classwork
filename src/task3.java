import java.util.Scanner;

class task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr=new int[8];
        int count=0;
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i< arr.length;i++){

            if(arr[i]>=10 && arr[i]<=20){
                count++;
            }
        }
        System.out.println(count);

    }}