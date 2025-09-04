import java.util.ArrayList;
import java.util.List;
class products implements Subject{
    private List<Observer> observers = new ArrayList<>();

    public void registerObserver(Observer o){
        observers.add(o);
    };
    public void removeObserver(Observer o){
        observers.remove(o);
    };
    public void  notifyObserver(String Messages,Double price,Double Quantities){
        for (Observer o : observers){
            o.update(Messages,price,Quantities);
        }
    };
    public void publish(String message,Double price,Double Quantities) {
        notifyObserver(message,price,Quantities);
    }
}
 class Stock implements  Observer{


    public void update(String Messages,Double price,Double Quantities){
        System.out.println(Messages+" receive "+price+" receive "+Quantities);
    }


}
