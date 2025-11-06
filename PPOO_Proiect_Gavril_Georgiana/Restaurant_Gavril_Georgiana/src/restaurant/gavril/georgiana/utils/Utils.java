package restaurant.gavril.georgiana.utils;

import restaurant.gavril.georgiana.model.Order;
import restaurant.gavril.georgiana.model.Product;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Clasă care conține metode utile în diverse părți ale aplicației,
 * precum citirea și scrierea în fișier text.
 */

public class Utils {
    /**
     * Citește meniul din fișier
     *
     * @param fileName numele fișierului -> produse.txt
     * @return meniul restaurantului
     */
    public static List<Product> readProductsFromTxt(String fileName) {

        List<Product> newList = new ArrayList<>();
        try {
            FileInputStream fis = new FileInputStream(fileName);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader buff = new BufferedReader(isr);

            String line;
            while ((line = buff.readLine()) != null) {
                String[] productDetails = line.split(",");
                int id = Integer.parseInt(productDetails[0]);
                String name = productDetails[1];
                float price = Float.parseFloat(productDetails[2]);
                ProductType type = ProductType.valueOf(productDetails[3]);
                String imagePath = productDetails[4];

                Product p = new Product(id, name, price, type, imagePath);
                newList.add(p);
            }
            buff.close();
        } catch (IOException e) {
            e.printStackTrace();
        };

        return newList;
    }

    /**
     * Scrie comenzile în fișier.
     *
     * @param fileName numele fișierului în care se salvează comenzile -> orders.txt
     * @param orders lista de comenzi efectuate până la acel moment
     */
    public static void writeOrdersInTxt(String fileName, List<Order> orders) {
        try {
            FileOutputStream fis = new FileOutputStream(fileName);
            OutputStreamWriter osw = new OutputStreamWriter(fis);
            BufferedWriter buff = new BufferedWriter(osw);

            int nr = 1;
            for (Order o : orders) {
                buff.write("Order " + nr++ + " - " + o.getDate());
                buff.write(System.lineSeparator());
                for (Product p : o.getProductList()) {
                    buff.write(((Integer)p.getId()).toString());
                    buff.write(System.lineSeparator());
                    buff.write(p.getName());
                    buff.write(System.lineSeparator());
                    buff.write(p.getImagePath());
                    buff.write(System.lineSeparator());
                    buff.write(p.getType().toString());
                    buff.write(System.lineSeparator());
                    buff.write(((Float)p.getPrice()).toString());
                    buff.write(System.lineSeparator());
                }
                buff.write(System.lineSeparator());
            }
            buff.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Citește comenzile din fișier.
     *
     * @param fileName numele fișierului -> orders.txt
     * @return lista de comenzi citite din fișier
     */
    public static List<Order> readOrdersFromTxt(String fileName) {
        try {
            FileInputStream fis = new FileInputStream(fileName);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader buff = new BufferedReader(isr);

            List<Order> orders = new ArrayList<>();
            String line;
            while ((line = buff.readLine()) != null) {
                LocalDateTime date = LocalDateTime.parse(line.split(" - ")[1]);
                line = buff.readLine();
                List<Product> products = new ArrayList<>();
                while (!line.isEmpty()) {
                    int id = Integer.parseInt(line);
                    line = buff.readLine();
                    String name = line;
                    line = buff.readLine();
                    String imagePath = line;
                    line = buff.readLine();
                    ProductType type = ProductType.valueOf(line);
                    line = buff.readLine();
                    float price = Float.parseFloat(line);
                    products.add(new Product(id, name, price, type, imagePath));
                    line = buff.readLine();
                }
                orders.add(new Order(products, date));
            }
            buff.close();
            return orders;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Scrie raport într-un fișier
     *
     * @param fileName numele fișierului -> report.txt
     * @param orders lista de comenzi
     * @param products meniul
     */
    public static void writeReportInTxt(String fileName, List<Order> orders, List<Product> products) {
        Map<String, Object> reports = calculateReports(orders, products);
        try {
            FileOutputStream fos = new FileOutputStream(fileName);
            OutputStreamWriter osw = new OutputStreamWriter(fos);
            BufferedWriter buff = new BufferedWriter(osw);

            buff.write("---------------Report---------------");
            buff.newLine();
            buff.newLine();
            buff.write("Number of orders per day:");
            buff.newLine();
            Map<LocalDate, Integer> dailyOrders = (Map<LocalDate, Integer>) reports.get("dailyOrders");
            for (Map.Entry<LocalDate, Integer> e : dailyOrders.entrySet()) {
                buff.write(e.getKey().toString() + " ---> " + e.getValue().toString());
                buff.newLine();
            }
            buff.newLine();
            buff.write("Most selling product:");
            buff.newLine();
            buff.write(reports.get("mostSellingProducts").toString());
            buff.newLine();
            buff.newLine();
            buff.write("Total sum for today:");
            buff.newLine();
            buff.write(reports.get("totalSum").toString() + " RON");
            buff.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Calculează rapoarte bazate pe comenzi și meniu
     *
     * @param orders lista de comenzi
     * @param products meniul
     * @return un HashMap cu rezultatele rapoartelor
     */
    public static Map<String, Object> calculateReports(List<Order> orders, List<Product> products) {
        Map<String, Object> result = new HashMap<>();
        Map<LocalDate, Integer> dailyOrders = new HashMap<>();
        Map<Integer, Integer> mostSellingProducts = new HashMap<>();

        double totalSum = 0;
        for (Order o : orders) {
            LocalDate date = o.getDate().toLocalDate();
            dailyOrders.put(date, dailyOrders.getOrDefault(date, 0) + 1);
            for (Product p : o.getProductList()) {
                mostSellingProducts.put(p.getId(), mostSellingProducts.getOrDefault(p.getId(), 0) + 1);
                if (date.equals(LocalDate.now())) {
                    totalSum += o.calculateTotal();
                }
            }
        }

        Optional<Map.Entry<Integer, Integer>> best = mostSellingProducts.entrySet()
                        .stream().max(Map.Entry.comparingByValue());

        String mostSellingProduct = "";
        if (best.isPresent()) {
            int mostSellingProductId = best.get().getKey();
            for (Product p : products) {
                if (mostSellingProductId == p.getId()) {
                    mostSellingProduct = p.getName();
                }
            }
        }

        result.put("dailyOrders", dailyOrders);
        result.put("mostSellingProducts", mostSellingProduct);
        result.put("totalSum", totalSum);
        return result;
    }
}
