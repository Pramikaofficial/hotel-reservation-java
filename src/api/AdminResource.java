
package api;
import model.*;
import service.*;
import java.util.*;

public class AdminResource {
    private static AdminResource instance;
    private final CustomerService cs=CustomerService.getInstance();
    private final ReservationService rs=ReservationService.getInstance();

    private AdminResource(){}
    public static AdminResource getInstance(){
        if(instance==null) instance=new AdminResource();
        return instance;
    }
    public void addRoom(List<IRoom> rooms){ rooms.forEach(rs::addRoom); }
    public Collection<IRoom> getAllRooms(){ return rs.getAllRooms(); }
    public Collection<Customer> getAllCustomers(){ return cs.getAllCustomers(); }
    public void displayAllReservations(){ rs.printAllReservations(); }
}
