package productmanagement;

public class DigitalProduct extends Product{
    double size;

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    @Override
    public void displayInfor() {
        System.out.printf("[Kỹ thuật số] ID: %s | Tên: %s | Giá: %,.0f VNĐ | Dung lượng: %.2f MB\n",
                id, name, price, size);
    }
}
