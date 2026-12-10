import java.util.Scanner;

public class TwoDOneD {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] oneD = new int[3];
        for (int i = 0; i < oneD.length; i++) {
                oneD[i]=sc.nextInt();
            System.out.print(oneD[i]+" ");
        }
        System.out.println();

        int minimum=oneD[0];
        for (int i = 0; i < oneD.length; i++) {
            if (oneD[i]<minimum){
                minimum=oneD[i];
            }
        }
        System.out.println("Minimum: "+minimum);


    }
}


