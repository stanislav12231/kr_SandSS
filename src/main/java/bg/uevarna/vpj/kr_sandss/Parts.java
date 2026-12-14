/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bg.uevarna.vpj.kr_sandss;

/**
 *
 * @author stani
 */
public class Parts {
    
    private int idPart;
    private int quantity;
    private double price;
    private String name;
    private String category;

    public Parts(int idPart, int quantity, double price, String name, String category) {
        this.idPart = idPart;
        this.quantity = quantity;
        this.price = price;
        this.name = name;
        this.category = category;
    }

    public int getIdPart() {
        return idPart;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public void setIdPart(int idPart) {
        this.idPart = idPart;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    
    
    
}
