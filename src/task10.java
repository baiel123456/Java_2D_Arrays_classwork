import java.util.Scanner;

class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][]={
                {0,2,3},
                {4,0,6},
                {0,8,0}
        };
        int zero=0;
        for(int i = 0; i <arr.length; i++){
            for(int j = 0; j <arr[0].length; j++){
                if(arr[i][j]==0){
                    zero++;

                }
                System.out.print(arr[i][j]+" ");

            }
            System.out.println();

        }
        System.out.println("Zeros:"+zero);


    }}