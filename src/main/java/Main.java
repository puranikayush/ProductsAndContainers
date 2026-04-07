import com.packing.model.Container;
import com.packing.model.Product;
import com.packing.service.PackingService;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        PackingService ps = new PackingService();

        List<Container> containers = new ArrayList<>();
        containers.add(new Container("LARGE", 20, 20, 20)); // 8000 units
        containers.add(new Container("SMALL", 5, 5, 5));    // 125 units
        containers.add(new Container("MEDIUM", 10, 10, 10)); // 1000 units

        List<Product> products = List.of(
                new Product("Mobile", 20, 20, 20, 1)
        );

        String bestContainer = ps.findBestContainer(products, containers);
        System.out.println("Container - " + bestContainer);
    }
}
