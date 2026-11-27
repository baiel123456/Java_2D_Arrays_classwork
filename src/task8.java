import java.util.Scanner;

class task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr={18, 20, 22, 19,21,24,26};
        int all=0;
        int above=0;
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
            all+=arr[i];
        }
        int average=all/arr.length;
        for(int i = 0; i < arr.length; i++){
            if(arr[i]>average){
                above++;
            }
        }
        System.out.print("-> Average: "+average);
        System.out.println(" above:"+above);

    }}