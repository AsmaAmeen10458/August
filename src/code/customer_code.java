/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package code;

/**
 *
 * @author USER
 */
public class customer_code {
    String C_ID;
    String Name;
    String Telephone;
    String Email;

    public customer_code(String C_ID, String Name, String Telephone, String Email) {
        this.C_ID = C_ID;
        this.Name = Name;
        this.Telephone = Telephone;
        this.Email = Email;
    }

    public String getC_ID() {
        return C_ID;
    }

    public void setC_ID(String C_ID) {
        this.C_ID = C_ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getTelephone() {
        return Telephone;
    }

    public void setTelephone(String Telephone) {
        this.Telephone = Telephone;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }
    
    
}
