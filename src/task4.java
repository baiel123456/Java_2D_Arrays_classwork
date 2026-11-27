import java.util.Scanner;

class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr=new int[7];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int min=arr[0];

        int minIndex=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
                minIndex=i;
            }

            }
        System.out.println("Min: "+min+", index: "+minIndex);
        }

    }