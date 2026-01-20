package Server;

import java.util.List;

public class ProductService implements ProductServiceInterface {

    private ProductRepository productRepository = new ProductRepository();

    @Override
    public Product 상품상세(int id) {
        Product product = productRepository.findById(id);

        if (product == null) {
            throw new RuntimeException("id not found");
        }

        return product;
    }

    @Override
    public void 상품등록(String name, int price, int qty) {
        productRepository.save(name, price, qty);
    }

    @Override
    public List<Product> 상품목록() {
        return productRepository.findAll();
    }

    @Override
    public void 상품삭제(int id) {
        productRepository.deleteById(id);
    }
}
