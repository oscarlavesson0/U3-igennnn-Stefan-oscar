package Bageri;
import java.util.ArrayList;
public class Beställning {
    private ArrayList<MenuItem> produkter = new ArrayList<>();

    public void läggtill(MenuItem item) {
        produkter.add(item);
    }
    public ArrayList<MenuItem> getProdukter() {
        return produkter;
    }
    public int getTotalKostnad(){
        int sum = 0;
        for (MenuItem item : produkter) {
            sum += item.getPris();
        }
        return sum;
    }
    @Override
    public String toString() {
        String result = "Beställning:\n";

        for (MenuItem menuitem : produkter) {
            result += "- " + menuitem.toString() + "\n";
        }

        result += "Totalt pris: " + getTotalKostnad() + " kr";

        return result;
    }

}