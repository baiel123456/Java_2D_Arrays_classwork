import java.util.Scanner;

class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr={3,-2,0,7,-4,5};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                sum+=arr[i];
            }
        }
        System.out.println(sum);


    }}