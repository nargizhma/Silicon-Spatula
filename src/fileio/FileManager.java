package fileio;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.StringJoiner;

import engine.RestaurantEngine;
import manager.InventoryManager;
import model.Ingredient;
import model.MenuItem;
import model.MenuItemFactory;
import model.Order;

/**
 * Handles Save Game / Load Game feature
 *
 * File format is like:
 *   # Silicon Spatula Save File
 *   MONEY,120.00
 *   INGREDIENT,BUN,10
 *   INGREDIENT,BEEF_PATTY,5
 *   ...
 *   ORDER,1,BURGER:2;FRIES:3
 *   ORDER,2,COLA:1;WATER:1
 *
 * The ORDER includes:  id , token:qty ; token:qty ; ...
 */
public class FileManager {

    private static final String FILE_PATH = "silicon_spatula_save.txt";

    public static void saveState(RestaurantEngine engine) throws IOException {
        InventoryManager inv = engine.getInventory(); 

        try (BufferedWriter w = new BufferedWriter(new FileWriter(FILE_PATH))) {
            w.write("# Silicon Spatula Save File"); // determines that this file is a valid save file for our application
            w.newLine();

            w.write(String.format("MONEY,%.2f", inv.getCash())); // saving the current cash amount
            w.newLine();

            for (Ingredient ing : Ingredient.values()) {
                w.write("INGREDIENT," + ing.name() + "," + inv.getQuantity(ing)); 
                w.newLine();
            }

            
            for (Order order : engine.getOrderQueue()) {
                StringBuilder sb = new StringBuilder("ORDER,");
                sb.append(order.getId()).append(",");
                StringJoiner sj = new StringJoiner(";"); // using joiner to create string with between items ; 
                for (Map.Entry<MenuItem, Integer> e : order.getItems().entrySet()) {
                    sj.add(e.getKey().getSaveToken() + ":" + e.getValue()); // gets quantity of each menu item in the order and adds to the string
                }
                sb.append(sj); // appends stringbuilder and joiner to create the final line for the order
                w.write(sb.toString());
                w.newLine();
            }
        }
    }


    public static void loadState(RestaurantEngine engine) throws IOException {
        InventoryManager inv = engine.getInventory();
        Queue<Order>     q   = engine.getOrderQueue();

        q.clear();
        int maxId = 0; // needed for resuming order ID counting after loading

        try (BufferedReader r = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split(",", 3);
                switch (parts[0].toUpperCase()) {
                    // parsing the line based on its type (MONEY, INGREDIENT, ORDER)
                    case "MONEY":
                        inv.setCash(Double.parseDouble(parts[1]));
                        break;

                    case "INGREDIENT":
                        Ingredient ing = Ingredient.valueOf(parts[1]);
                        inv.setQuantity(ing, Integer.parseInt(parts[2]));
                        break;

                    case "ORDER": {
                        int id = Integer.parseInt(parts[1]);
                        // parts[2] = "BURGER:2;FRIES:3"
                        Map<MenuItem, Integer> items = new LinkedHashMap<>();
                        for (String segment : parts[2].split(";")) {
                            String[] kv = segment.split(":", 2);
                            MenuItem item = MenuItemFactory.fromToken(kv[0].trim());
                            int qty = Integer.parseInt(kv[1].trim());
                            items.put(item, qty);
                        }
                        q.offer(new Order(id, items));
                        if (id > maxId) maxId = id;
                        break;
                    }

                    default:
                        throw new IllegalArgumentException("Unknown save line: " + line); // if the line doesn't match any of the expected formats, we throw an error
                }
            }
        }

        Order.resetCounter(maxId + 1); // determines the next order ID to be assigned after loading
    }
}
