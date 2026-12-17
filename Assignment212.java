import java.util.Scanner;

public class Assignment212 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String menu[] = {"Fried Rice", "Fried Noodles", "Toast", "French Fries", "Pulled Tea", "Cappucino", "Chocolate Ice"};
        int price[] = {15000, 13000, 10000, 12000, 8000, 18000, 18000, 20000};

        System.out.println("===== Campus Cafe Menu =====");
        for(int i = 0; i < menu.length; i++){
            System.out.printf("%d. %-15s Rp%,d%n", i + 1, menu[i], price[i]);
        }

        System.out.print("\n Search a menu item: ");
        String query = input.nextLine();
        int index = -1;
        for(int i = 0; i < menu.length; i++){
            if(menu[i].equalsIgnoreCase(query)){
                index = i;
                break;
            }   
        }
        if (index != -1){
            System.out.printf("%s is available at index %d with price Rp%,d%n", menu[index], index, price[index]);
        } else {
            System.out.println("Sorry, \"" + query + "\" is not available on the menu.");
        }
        
          System.out.print("\nHow many items do you want to order? ");
        int n = Integer.parseInt(input.nextLine().trim());
        while (n <= 0) {
            System.out.print("Must be at least 1. How many items? ");
            n = Integer.parseInt(input.nextLine().trim());
        }

        String orders[] = new String[n];
        int orderPrices[] = new int[n];
        int total = 0;

        for(int i = 0; i < n; i++){
            int found = -1;
            while(found == -1){
                System.out.print("Item #" + (i + 1) + " name: ");
                String name = input.nextLine().trim();

                for(int j = 0; j < menu.length; j++){
                    if(menu[j].equalsIgnoreCase(name)){
                        found = j;
                        break;
                    }
                }
                if(found == -1){
                System.out.println("  \"" + name + "\" is not on the menu, please try again.");
                }
            }
        orders[i] = menu[found];
        orderPrices[i] = price[found];
        total += price[found]; 
        }
        System.out.println("\n========== ORDER SUMMARY ==========");
        
        for (int i = 0; i < n; i++) {
            System.out.printf("%2d. %-15s Rp%,10d%n", i + 1, orders[i], orderPrices[i]);
        }

        System.out.println("-----------------------------------");
        System.out.printf("    %-15s Rp%,10d%n", "TOTAL", total);
        System.out.println("===================================");
        
        input.close();
    }
}
