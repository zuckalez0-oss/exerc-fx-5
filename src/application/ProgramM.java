package application;

import entities.enums.OrderStatus;

import java.util.Scanner;

public class ProgramM {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter client data:");
       System.out.println("Name: ");
       String name = sc.nextLine();
       System.out.println("Email: ");
       String email = sc.nextLine();
       System.out.println("Birth date (DD/MM/YYYY):");
       String date = sc.nextLine();

       System.out.println("Enter order data: ");
       System.out.println(OrderStatus.PROCESSING);
       System.out.println("How many items to this order? ");
       int n = sc.nextInt();
       sc.nextLine();

       for (int i = 0; i<n; i++){
           System.out.println("Enter"+ i +"item data:");
           String prodName = sc.nextLine();
           double productPrice = sc.nextDouble();


       }



       sc.close();
    }
}
