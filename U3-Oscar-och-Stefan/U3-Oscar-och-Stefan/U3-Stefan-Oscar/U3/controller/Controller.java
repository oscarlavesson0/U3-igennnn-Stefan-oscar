package controller;

//only imports what is strictly necessary from view-package
import Bageri.*;
import view.CustomCakeFrame;
import view.MainFrame;
import view.ButtonType;

public class Controller {
    private MainFrame view;
    private CustomCakeFrame newCakeType;
    private ButtonType currentLeftMenu = ButtonType.NoChoice;

    private ProduktRegister register;
    private Beställning currentBeställning;


    public Controller() {
        view = new MainFrame(1000, 500, this);

        register = new ProduktRegister();

        Tårta t1 = new Tårta("Prinsesstårta",8, Fyllningar.Chokladmouse, Fyllningar.Vanlijkräm);
        Tårta t2 = new Tårta("Daimtårta", 4, Fyllningar.Jordgubbsylt, Fyllningar.MangoSylt);
        Tårta t3 = new Tårta("Oreo-tårta", 55, Fyllningar.Chokladmouse, Fyllningar.Jordnötsmör);
        register.setTårta(new Tårta[]{t1, t2, t3});

        Stycksaker s1 = new Stycksaker("Kanelbulle", 20);
        Stycksaker s2 = new Stycksaker("Dammsugare", 25);
        Stycksaker s3 = new Stycksaker("Pepparkaka", 15);
        Stycksaker s4 = new Stycksaker("Vetebulle", 18);
        Stycksaker s5 = new Stycksaker("Chokladboll", 22);
        register.setStycksaker(new Stycksaker[]{s1, s2, s3, s4, s5});

        currentBeställning = new Beställning();

        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
    }

    //This method is only used for test purposes - remove when no longer needed

    //This method is called by class MinFrame when a button in teh GUI is pressed
    public void buttonPressed(ButtonType button){

        switch (button) {
            case Add:
                addItemToOrder(view.getSelectionLeftPanel());
                break;

            case Cake:
                setToCakeMenu();
                break;

            case PerUnitItem:
                setToPerUnitItemMenu();
                break;

            case MakeCake:
                addNewCake();
                break;

            case OrderHistory:
                setToOrderHistoryMenu();
                break;

            case Order:
                placeOrder();
                break;

            case ViewOrder:
                viewSelectedOrder(view.getSelectionLeftPanel());
                break;
        }
    }

    public void addItemToOrder(int selectionIndex) {
        System.out.println("Index selection left panel: " + selectionIndex); //for test purposes  - remove when not needed

        if (selectionIndex != -1){ // if something is selected in the left menu list
            switch (currentLeftMenu) { //This might need to change depending on architecture
                case Cake:
                    if(selectionIndex < register.getTårtor().length) {
                        Tårta t = register.getTårtor()[selectionIndex];
                        currentBeställning.läggtill(t);
                        System.out.println(t + " Beställning lagd");
                    }
                    break;
                case PerUnitItem:
                    if(selectionIndex < register.getStycksaker().length) {
                        Stycksaker s = register.getStycksaker()[selectionIndex];
                        currentBeställning.läggtill(s);
                        System.out.println(s + " Beställning lagd");
                    }

                    break;
            }

            view.populateRightPanel(currentBeställning); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
            view.setTextCostLabelRightPanel("Total kostnad: " + currentBeställning.getTotalKostnad() + " kr"); //set the text to show cost of current order
        }

    }

    public void viewSelectedOrder(int selectionIndex){

        if ((selectionIndex != -1) && currentLeftMenu==ButtonType.OrderHistory){
            String[] historik = register.getOrderHistorikStr();
            if(selectionIndex < historik.length) {
                view.populateRightPanel(new String[]{historik[selectionIndex]});

            }

            //update left panel with order details - this takes a shortcut in updating the entire information in the panel not just adds to the end
            view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        }
    }


    public void setToCakeMenu() {
        currentLeftMenu = ButtonType.Cake;
        view.populateLeftPanel(cakeMenuString);
        view.populateRightPanel(currentOrderArray); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
        view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disableCakeMenuButton();
        view.disableViewSelectedOrderButton();
    }


    public void setToPerUnitItemMenu() {
        currentLeftMenu = ButtonType.PerUnitItem;
        view.populateLeftPanel(perUnitItemMenuString);
        view.populateRightPanel(currentOrderArray); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
        view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disablePerUnitItemMenuButton();
        view.disableViewSelectedOrderButton();
    }

    public void setToOrderHistoryMenu() {

        currentLeftMenu = ButtonType.OrderHistory;
        view.clearRightPanel();
        String[] historik = register.getOrderHistorikStr();
        if (historik.length == 0) {
            historik = new String[]{"inga tidigare beställningar"};
        }
        view.populateLeftPanel(historik);
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableOrderButton();
    }


    public void addNewCake() {
        newCakeType = new CustomCakeFrame(this);
        //For grade VG: Add more code to save the new cake type and update menu.
        view.enableAllButtons();
    }

    public void placeOrder() {
        register.läggTillOrderHistorik(currentBeställning);
        System.out.println("Beställning lagd!");
        System.out.println(currentBeställning);

        currentBeställning = new Beställning();

        costCurrentOrder = 0;
        view.clearRightPanel(); //Removes information from right panel in GUI
        view.setTextCostLabelRightPanel("TOTAL COST: 0");
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
    }


}
