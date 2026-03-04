package storeapp.domain;
// CLase Categoria, con sus atributos, constructores, getters y setters, y metodos propios de la clase Categoria

import java.util.Scanner;

public class Category {
    Scanner sc = new Scanner(System.in);

    // Atributos de la clase Category

    protected int id;
    protected String description;
    protected boolean state;

    //Constructores de la clase Category

    public Category(int id, String name, String description, boolean state) {
        this.id = id;
        this.description = description;
        this.state = state;
    }

    public Category() {

    }

    public Category(boolean state) {
        this.state = state;
    }

    //Getters y Setters de la clase Category

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    //Metodos propios de la clase Category

    public void createCategory(Category category) {
        System.out.println("Ingrese el id de la categoria");
        int id = sc.nextInt();
        sc.nextLine();
        category.id = id;

        System.out.println("Ingrese la descripcion de la categoria");
        String description = sc.nextLine();
        category.description = description;

        System.out.println("Ingrese el estado de la categoria (true/false)");
        boolean state = sc.nextBoolean();
        category.state = state;
    }

    //Metodo para eliminar una categoria, cambiando su estado a false
    public void deleteCategory(Category category) {
        category.state = false;
        System.out.println("Categoria eliminada con exito");
    }

    //Metodo para actualizar una categoria
    public void updateCategory(int findId) {
        if (findId == id) {
            System.out.println("Ingrese el id de la categoria");
        }
    }
    //Metodo para mostrar una categoria
    public void getCategory() {
        System.out.println("id: " + id + "\n" +
                "Description: " + description + "\n" +
                "State: " + state + "\n");
    }
    //Metodo para mostrar todas las categorias, se puede implementar con un ArrayList de categorias
     public void getAllCategories() {
         // Aqui se implementaria la logica para mostrar todas las categorias, por ejemplo, recorriendo un ArrayList de categorias
     }

}