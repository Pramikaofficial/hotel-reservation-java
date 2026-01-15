
package ui;
import api.*;
import model.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class MainMenu {
    private static final Scanner sc=new Scanner(System.in);
    private static final HotelResource hr=HotelResource.getInstance();

    public static void menu(){
        while(true){
            System.out.println("1.Find and reserve a room");
            System.out.println("2.See my reservations");
            System.out.println("3.Create an account");
            System.out.println("4.Admin");
            System.out.println("5.Exit");
            try{
                int c=sc.nextInt(); sc.nextLine();
                switch(c){
                    case 1: findRoom(); break;
                    case 2: viewReservations(); break;
                    case 3: createAccount(); break;
                    case 4: AdminMenu.menu(); break;
                    case 5: System.exit(0);
                }
            }catch(Exception e){ sc.nextLine(); }
        }
    }

    private static void findRoom(){
        try{
            SimpleDateFormat df=new SimpleDateFormat("dd/MM/yyyy");
            System.out.print("Check-in: ");
            Date in=df.parse(sc.nextLine());
            System.out.print("Check-out: ");
            Date out=df.parse(sc.nextLine());
            Collection<IRoom> rooms=hr.findRoom(in,out);
            if(rooms.isEmpty()){
                System.out.println("No rooms available. Recommended:");
                rooms=hr.findRecommended(in,out);
            }
            rooms.forEach(System.out::println);
        }catch(Exception e){ System.out.println("Invalid input"); }
    }

    private static void viewReservations(){
        System.out.print("Email: ");
        hr.getCustomersReservations(sc.nextLine())
          .forEach(System.out::println);
    }

    private static void createAccount(){
        System.out.print("Email: ");
        String e=sc.nextLine();
        System.out.print("First: ");
        String f=sc.nextLine();
        System.out.print("Last: ");
        String l=sc.nextLine();
        hr.createCustomer(e,f,l);
    }
}
