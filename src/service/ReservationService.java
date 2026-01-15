
package service;
import model.*;
import java.util.*;

public class ReservationService {
    private static ReservationService instance;
    private final Map<String,IRoom> rooms=new HashMap<>();
    private final List<Reservation> reservations=new ArrayList<>();

    private ReservationService(){}
    public static ReservationService getInstance(){
        if(instance==null) instance=new ReservationService();
        return instance;
    }

    public void addRoom(IRoom room){
        rooms.put(room.getRoomNumber(),room);
    }

    public IRoom getARoom(String id){ return rooms.get(id); }

    public Collection<IRoom> findRooms(Date in, Date out){
        List<IRoom> available=new ArrayList<>(rooms.values());
        for(Reservation r:reservations){
            if(!(out.before(r.getCheckIn()) || in.after(r.getCheckOut()))){
                available.remove(r.getRoom());
            }
        }
        return available;
    }

    public Collection<IRoom> findRecommendedRooms(Date in, Date out){
        Calendar c=Calendar.getInstance();
        for(int i=1;i<=7;i++){
            c.setTime(in); c.add(Calendar.DATE,i);
            Date newIn=c.getTime();
            c.setTime(out); c.add(Calendar.DATE,i);
            Date newOut=c.getTime();
            Collection<IRoom> rooms=findRooms(newIn,newOut);
            if(!rooms.isEmpty()) return rooms;
        }
        return new ArrayList<>();
    }

    public Reservation reserveARoom(Customer c, IRoom room, Date in, Date out){
        if(in.after(out) || in.before(new Date()))
            throw new IllegalArgumentException("Invalid dates");
        for(Reservation r:reservations){
            if(r.getRoom().equals(room) &&
               !(out.before(r.getCheckIn()) || in.after(r.getCheckOut())))
                throw new IllegalArgumentException("Room already booked");
        }
        Reservation res=new Reservation(c,room,in,out);
        reservations.add(res);
        return res;
    }

    public Collection<Reservation> getCustomersReservation(Customer c){
        List<Reservation> list=new ArrayList<>();
        for(Reservation r:reservations)
            if(r.getCustomer().equals(c)) list.add(r);
        return list;
    }

    public void printAllReservations(){
        reservations.forEach(System.out::println);
    }
    public Collection<IRoom> getAllRooms(){ return rooms.values(); }
}
