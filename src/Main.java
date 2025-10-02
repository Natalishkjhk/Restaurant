import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        System.out.println("Welcome, here is our menu:");
        Map<Integer, menuItem> menu= new HashMap<>();
        menu.put(1, new menuItem("Cheeseburger", 9.99));
        menu.put(2, new menuItem("Beer", 6.99));
        menu.put(3, new menuItem("Tea", 10.99));
        menu.put(4, new menuItem("Brownie", 3.99));
        menu.put(5, new menuItem("Brownie", 3.99));

        int counter=0;
        StringBuilder orderedItems= new StringBuilder();
        for (int i = 1; i <= menu.size(); i++) {

            menuItem item = menu.get(i);
            counter++;
            System.out.println(counter+" "+"Item:" + " " + item.getName() + " " + "Price:" + " " + "$" + item.getPrice());
        }
        Scanner scanner = new Scanner(System.in);
            int num = scanner.nextInt();
            double finalPRICE = 0;
        Map <Integer, Integer> memory = new HashMap<>();

      while(num !=0){

        if (num > 4 || num < 0) {
            System.out.println("we don't have that");
        }
        else {
            System.out.println("How many?");
             int amount = scanner.nextInt();

             finalPRICE+=amount*menu.get(num).getPrice();
            memory.put(num, memory.getOrDefault(num, 0) + amount);

            orderedItems.append(memory.get(num)).append("X").append(" ").append(menu.get(num).getName()).append(" ");
        }
            System.out.print("Anything else?");
            num = scanner.nextInt();
      }


     if(num==0){
         System.out.println("Thanks your order includes:");
        for(Map.Entry<Integer, Integer> entry: memory.entrySet()) {
             int itemNum = entry.getKey();
             int quantity = entry.getValue();
            System.out.println(quantity + "X " + menu.get(itemNum).getName());         }
         }
        System.out.println("Your total will be $" + finalPRICE);
    }}