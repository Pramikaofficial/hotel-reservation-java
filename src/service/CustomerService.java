
package service;
import model.Customer;
import java.util.*;

public class CustomerService {
    private static CustomerService instance;
    private final Map<String,Customer> customers=new HashMap<>();

    private CustomerService(){}
    public static CustomerService getInstance(){
        if(instance==null) instance=new CustomerService();
        return instance;
    }
    public void addCustomer(String email,String f,String l){
        customers.put(email,new Customer(f,l,email));
    }
    public Customer getCustomer(String email){
        return customers.get(email);
    }
    public Collection<Customer> getAllCustomers(){
        return customers.values();
    }
}
