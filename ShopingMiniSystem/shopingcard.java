import java.util.ArrayList;
import java.util.List;
public class shopingcard {
private List <product> pro ;
public shopingcard (){
pro=new ArrayList<>();
}
public void addcustomer (product products){
 pro.add (products) ;
}
public void removeproduct (product products ){
pro.remove ( products); 
}

}