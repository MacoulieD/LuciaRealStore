package storeapp.domain;
//clase producto con sus atributos, constructores, getters y setters
import java.util.Scanner;

public class Product {
    Scanner sc = new Scanner(System.in);


    // Atributos de la clase Product

    protected int id;
    protected String name;
    protected double price;
    protected int quantity;
    protected boolean state;
    protected String category;

    //Constructores de la clase Product

    public Product(int id, String name, double price, int quantity, boolean state, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.state = state;
        this.category = category;
    }

    //Constructor vacio
    public Product() {

    }

    public Product(String category) {
        this.category = category;
    }

    public Product(boolean state) {
        this.state = state;
    }

    //Getters y Setters de la clase Product

    public Scanner getSc() {
        return sc;
    }

    public void setSc(Scanner sc) {
        this.sc = sc;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Métodos Propios enlasar con customer y admin

    public Product createProduct(Product product) {
        System.out.println("Ingrese el id del producto");
        int id = sc.nextInt();
        sc.nextLine();
        product.id = id;

        System.out.println("Ingrese el nombre del producto");
        String name = sc.nextLine();
        product.name = name;

        System.out.println("Ingrese el precio del producto");
        double price = sc.nextDouble();
        sc.nextLine();
        product.price = price;

        System.out.println("Ingrese la cantidad del producto");
        int quantity = sc.nextInt();
        sc.nextLine();
        product.quantity = quantity;

        System.out.println("Ingrese el estado del producto");
        boolean state = sc.nextBoolean();
        sc.nextLine();
        product.state = state;

        System.out.println("Ingrese la categoria del producto");
        String category = sc.nextLine();
        product.category = category;

        return product;
    }
    // Método para actualizar un producto

    public void updateProduct(int findId) {
        if (findId == id) {
            System.out.println("Ingrese el id del producto");
            int id = sc.nextInt();
            sc.nextLine();
            this.id = id;

            System.out.println("Ingrese el nombre del producto");
            String name = sc.nextLine();
            this.name = name;

            System.out.println("Ingrese el precio del producto");
            double price = sc.nextDouble();
            sc.nextLine();
            this.price = price;

            System.out.println("Ingrese la cantidad del producto");
            int quantity = sc.nextInt();
            sc.nextLine();
            this.quantity = quantity;

            System.out.println("Ingrese el estado del producto");
            boolean state = sc.nextBoolean();
            sc.nextLine();
            this.state = state;

            System.out.println("Ingrese la categoria del producto");
            String category = sc.nextLine();
            this.category = category;
        } else {
            System.out.println("El id no coincide con ningun producto registrado");
        }
    }
    // Método para eliminar un producto
    public void deleteProduct(int findId) {
        if (findId == id) {
            id = 0;
            name = " ";
            price = 0.0;
            quantity = 0;
            state = false;
            category = " ";
            System.out.println("Producto id " + findId + " eliminado con exito");
        } else {
            System.out.println("El id del producto no existe");
        }
    }
    // Método para mostrar un producto

    public void getProduct() {
        System.out.println("id " + id + "\n" +
                "Name: " + name + "\n" +
                "Price: " + price + "\n" +
                "Quantity: " + quantity + "\n" +
                "State: " + state + "\n" +
                "Category: " + category + "\n");
    }
    // Método para mostrar todos los productos registrados
    public void getAllProducts(Product[] products) {
        for (Product product : products) {
            if (product != null) {
                product.getProduct();

            }
        }
    }
}
