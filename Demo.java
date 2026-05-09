import java.util.Scanner;
import java.util.Arrays;
public class Demo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");

        int size = sc.nextInt();

        int[] nums=new int[size];

           System.out.println("Enter " + size + " elements:");

        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }

        System.out.println("arrya elemets are: ");

        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
        }
        sc.close();
    }
}
