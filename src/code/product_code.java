package code;

public class product_code {
    int P_ID;
    String Name;
    Double Price;
    int Quantity;
    String Expire_date;

    public product_code(int P_ID, String Name, Double Price, int Quantity, String Expire_date) {
        this.P_ID = P_ID;
        this.Name = Name;
        this.Price = Price;
        this.Quantity = Quantity;
        this.Expire_date = Expire_date;
    }

    public int getP_ID() {
        return P_ID;
    }

    public void setP_ID(int P_ID) {
        this.P_ID = P_ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public Double getPrice() {
        return Price;
    }

    public void setPrice(Double Price) {
        this.Price = Price;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int Quantity) {
        this.Quantity = Quantity;
    }

    public String getExpire_date() {
        return Expire_date;
    }

    public void setExpire_date(String Expire_date) {
        this.Expire_date = Expire_date;
    }
    
    
    
}
