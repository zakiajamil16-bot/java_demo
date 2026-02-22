 import java.util.Scanner;
 public class Demo{
   
    /**
     * @param args
     */
    public static void main(String[] args) {
        int[] marks={90,98,87,96,91};
        int avg=0;
        for (int i=0;i<marks.length;i++){
            avg=avg+marks[i];
        }
        int avg1=avg/marks.length;
        System.out.println(avg1);

    }
}