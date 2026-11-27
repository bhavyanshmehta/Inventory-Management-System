
import java.util.ArrayList;
import java.io.*;

public class InventoryManager {

    private ArrayList<Product> products = new ArrayList<>();


    public InventoryManager() {
        loadProducts();
    }


    public void addProduct(Product p) {
        products.add(p);
        saveProducts();
    }


    public ArrayList<Product> getAllProducts() {
        return products;
    }


    public Product searchProduct(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }


    public boolean updateProduct(String id, Product updated) {
        Product p = searchProduct(id);

        if (p != null) {
            p.setName(updated.getName());
            p.setCategory(updated.getCategory());
            p.setPrice(updated.getPrice());
            p.setQuantity(updated.getQuantity());
            p.setSupplier(updated.getSupplier());

            saveProducts();
            return true;
        }

        return false;
    }


    public boolean deleteProduct(String id) {
        Product p = searchProduct(id);

        if (p != null) {
            products.remove(p);
            saveProducts();
            return true;
        }

        return false;
    }


    public void saveProducts() {
        try {
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("products.txt"));

            for (Product p : products) {
                bw.write(p.getId());
                bw.newLine();

                bw.write(p.getName());
                bw.newLine();

                bw.write(p.getCategory());
                bw.newLine();

                bw.write(String.valueOf(p.getPrice()));
                bw.newLine();

                bw.write(String.valueOf(p.getQuantity()));
                bw.newLine();

                bw.write(p.getSupplier());
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println("Error saving products");
        }
    }


    public void loadProducts() {
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("products.txt"));

            String id;

            while ((id = br.readLine()) != null) {
                String name = br.readLine();
                String category = br.readLine();
                String price = br.readLine();
                String quantity = br.readLine();
                String supplier = br.readLine();

                Product p = new Product(
                        id,
                        name,
                        category,
                        Double.parseDouble(price),
                        Integer.parseInt(quantity),
                        supplier
                );

                products.add(p);
            }

            br.close();

        } catch (FileNotFoundException e) {
            // First time file nahi hogi, toh koi problem nahi
        } catch (IOException e) {
            System.out.println("Error loading products");
        }
    }
}
