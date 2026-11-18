import java.util.*;
public class Rev {
    public static void rev(char arr[]){
        int i=0; int j= arr.length-1;
        while(i<j){
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;

        }
    }
    public static void main(String args[]){
    Scanner sc =new Scanner(System.in);
    int size = sc.nextInt();
    char arr[] = new char[size];
    for(int i=0; i<size; i++){
        arr[i] = sc.next().charAt(0);

    }

rev(arr);
for(int i=0; i<arr.length; i++){
    System.out.println(arr[i]);
}

    }
    
}
