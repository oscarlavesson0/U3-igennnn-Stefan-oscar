package Bageri;
import java.util.ArrayList;
public class ProduktRegister {
    private Tårta[] tårtor;
    private Stycksaker[] stycksaker;
    private MenuItem[] order = new MenuItem[100];
    private int orderIndex = 0;
    private ArrayList<Beställning> orderHistorik = new ArrayList<>();
    public Tårta[] getTårtor() {
        return tårtor;
    }

    public Stycksaker[] getStycksaker() {
        return stycksaker;
    }

    public void setTårta(Tårta[] tårtor){
        this.tårtor = tårtor;
    }

    public void setStycksaker(Stycksaker[] stycksaker){
        this.stycksaker = stycksaker;
    }

    public void läggTillOrder(MenuItem produkt){
        if(orderIndex < order.length){
            order[orderIndex] = produkt;
            orderIndex++;
        }
    }

    public MenuItem[] getOrder(){
        return order;
    }

    public String[] getTårtaBeskrivning() {
        String[] infoString = new String[tårtor.length];
        for(int i = 0; i < tårtor.length; i++){
            infoString[i] = tårtor[i].toString();
        }
        return infoString;
    }
    public String[] getStycksakerBeskrivning() {
        String[] infoString = new String[stycksaker.length];
        for(int i = 0; i < stycksaker.length; i++){
            infoString[i] = stycksaker[i].toString();
        }
        return infoString;
    }
    public void läggTillOrderHistorik(Beställning order){
        orderHistorik.add(order);
    }
    public ArrayList<Beställning> getOrderHistorik(){
        return orderHistorik;
    }
    public String[] getOrderHistorikStr() {
        String[] result = new String[orderHistorik.size()];
        for (int i = 0; i < orderHistorik.size(); i++) {
            result[i] = orderHistorik.get(i).toString();
        }
        return result;
    }


}
