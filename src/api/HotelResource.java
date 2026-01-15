
package api;
import model.*;
import service.*;
import java.util.*;

public class HotelResource {
    private static HotelResource instance;
    private final CustomerService cs=CustomerService.getInstance();
    private final ReservationService rs=ReservationService.getInstance();

    private HotelResource(){}
    public static HotelResource getInstance(){
        if(instance==null) instance=new HotelResource();
        return instance;
    }

    public Customer getCustomer(String email){ return cs.getCustomer(email); }
    public void createCustomer(String e,String f,String l){ cs.addCustomer(e,f,l); }
    public IRoom getRoom(String n){ return rs.getARoom(n); }
    public Reservation bookRoom(String e,IRoom r,Date i,Date o){
        return rs.reserveARoom(cs.getCustomer(e),r,i,o);
    }
    public Collection<Reservation> getCustomersReservations(String e){
        return rs.getCustomersReservation(cs.getCustomer(e));
    }
    public Collection<IRoom> findRoom(Date i,Date o){ return rs.findRooms(i,o); }
    public Collection<IRoom> findRecommended(Date i,Date o){
        return rs.findRecommendedRooms(i,o);
    }
}
