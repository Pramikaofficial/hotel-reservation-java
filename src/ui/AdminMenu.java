
package ui;
import api.*;
import model.*;
import java.util.*;

public class AdminMenu {
    private static final Scanner sc=new Scanner(System.in);
    private static final AdminResource ar=AdminResource.getInstance();

    public static void menu(){
        while(true){
            System.out.println("1.See all customers");
            System.out.println("2.See all rooms");
            System.out.println("3.See all reservations");
            System.out.println("4.Add a room");
            System.out.println("5.Back");
            int c=sc.nextInt(); sc.nextLine();
            switch(c){
                case 1: ar.getAllCustomers().forEach(System.out::println); break;
                case 2: ar.getAllRooms().forEach(System.out::println); break;
                case 3: ar.displayAllReservations(); break;
                case 4: addRoom(); break;
                case 5: return;
            }
        }
    }

    private static void addRoom(){
        System.out.print("Room number: ");
        String n=sc.nextLine();
        System.out.print("Price (0 for free): ");
        double p=sc.nextDouble(); sc.nextLine();
        System.out.print("Type SINGLE/DOUBLE: ");
        RoomType t=RoomType.valueOf(sc.nextLine());
        IRoom r=p==0? new FreeRoom(n,t): new Room(n,p,t);
        ar.addRoom(List.of(r));
    }
}
