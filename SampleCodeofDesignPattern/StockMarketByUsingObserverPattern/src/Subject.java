 interface Observer{
void update(String Messages,Double price,Double Quantities);
}
public interface Subject {
     void registerObserver(Observer o);
     void removeObserver(Observer o);
     void  notifyObserver(String Messages,Double price,Double Quantities);
}

