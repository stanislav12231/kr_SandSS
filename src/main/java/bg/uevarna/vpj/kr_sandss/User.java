package bg.uevarna.vpj.kr_sandss;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author stani
 */
public class User {
    
  private  int id_user;
    private String name;
    private String lastName;
    private String phone;
    private String email;
    private String position;
    private String username;
    private String password;

    public User(int id_user, String name, String lastName, String phone, String email, String position, String username, String password) {
        this.id_user = id_user;
        this.name = name;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.position = position;
        this.username = username;
        this.password = password;
    }

    public int getId_user() {
        return id_user;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getPosition() {
        return position;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    
         
    
    
    
}
