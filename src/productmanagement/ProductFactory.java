package productmanagement;

public class ProductFactory {

    public static Product createProduct(int type, String id, String name, double price, double extraAttribute) {
        switch (type) {
            case 1:
                return new PhysicalProduct(id, name, price, extraAttribute);
            case 2:
                return new DigitalProduct(id, name, price, extraAttribute);
            default:
                throw new IllegalArgumentException("Loại sản phẩm không hợp lệ!");
        }
    }
}