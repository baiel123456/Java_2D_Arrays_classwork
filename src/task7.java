import java.util.Scanner;

class task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr={3,8,5,2,7,4,9,6};
        for(int i = 0; i < arr.length; i++){
            System.out.print((arr[i])+" ");


            }
        System.out.println();

        System.out.print("->");
        for(int i = 0; i < arr.length; i++){
        if(arr[i]%2==0 && arr[i]!=0){
            System.out.print(arr[i]+" ");
        }

    }}}