import java.util.Scanner;
public class TimGiaTriNhoNhat {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Tìm giá trị nhỏ nhất");
        System.out.println("Nhập độ dài mảng : ");
        int size = scanner.nextInt();
        int[] arr = new int[size];
        for (int i = 0;i < arr.length;i++){
            System.out.print("Nhập["+i+"]");
            arr[i] = scanner.nextInt();
        }
        int min = Min(arr);
        System.out.println("Số nhỏ nhất trong mảng là : "+ min);
    }
    public static int Min(int[] array){
        int min = array[0];
        for(int i = 1 ; i < array.length;i++){
            if(array[i] < min){
                min = array[i];
            }
        }
        return min ;
    }
}

