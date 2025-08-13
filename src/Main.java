//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Student [] = new Student[5]; //1D array first e 5 ta refference build kore and shbkhane null thakbe then object create kore; then jokhn loop chalabo then amra etake functional korte parbo
        int[][] arr = new int[3][4]; //ekhane RC hishab. 3 ta row 4 ta col... ekhane 3 ta row first e hoy erpor prottektate 4 ta kore col hoy
        for (int i = 0; i < arr.length; i++) { //arr.length bolte row er number bujhabe
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = i + j;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }


//        For-each

        int [] arrWithForEach = {10,20,30,40,50};
        for(int x: arrWithForEach){  //ekta extra variable nite hbe jeta diye kaaj krbo
            System.out.println(x+" ");
        }



    }

}
//Formatter in Intellij==== ctrl+alt+L
//Jagged array:: where we don't declare col size, and we can change the col accordingly
// int[][] jagged = new int[3][];
//
//        // Initialize each row with different lengths
//        jagged[0] = new int[]{1, 2};
//        jagged[1] = new int[]{3, 4, 5};
//        jagged[2] = new int[]{6};
//
//        // Print the jagged array
//        for (int i = 0; i < jagged.length; i++) {
//            for (int j = 0; j < jagged[i].length; j++) {
//                System.out.print(jagged[i][j] + " ");
//            }
//            System.out.println();
//        }
//    }