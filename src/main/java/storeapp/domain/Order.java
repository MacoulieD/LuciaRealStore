package storeapp.domain;
// Clase Order que representa una orden de compra en la tienda

public class Order {
    // Atributos de la clase Order
    private int id;
    private int customerId;
    private double totalAmount;
    private String orderDate;
    private String status;

    // Constructor de la clase Order
    public Order(int id, int customerId, double totalAmount, String orderDate, String status) {
        this.id = id;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
        this.status = status;
    }

    // Getters y Setters de la clase Order

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    // Métodos propios de la clase Order

    public Order createOrder(Order order) {
        // Lógica para crear una nueva orden
        // Aquí puedes solicitar al usuario que ingrese los detalles de la orden
        // y luego asignarlos a los atributos de la clase Order
        return order;
    }

    // Metodo para actualizar el estado de la orden
    public void updateOrderStatus(Order order, String newStatus) {
    }

    // Método para eliminar una orden, cambiando su estado a "cancelled"
    public void cancelOrder(Order order) {
        order.status = "cancelled";
        System.out.println("Orden cancelada con éxito");
    }

    // Metodo para calcular el total de la orden
    public double calculateTotalAmount(Order order) {
        // Lógica para calcular el total de la orden
        // Aquí puedes sumar el precio de los productos incluidos en la orden
        return order.totalAmount;
    }

    // Metodo para mostrar los detalles de la orden
    public void displayOrderDetails(Order order) {
        System.out.println("ID de la orden: " + order.id);
    }

}
