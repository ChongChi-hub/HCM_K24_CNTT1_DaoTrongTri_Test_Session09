package productmanagement;

public class PhysicalProduct extends Product{
    double weight;

    public PhysicalProduct(String id, String name, double price, double weight){
        super(id, name, price);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public void displayInfor() {
        System.out.printf("[Vật lý] ID: %s | Tên: %s | Giá: %,.0f VNĐ | Trọng lượng: %.2f kg\n",
                id, name, price, weight);
    }


}
