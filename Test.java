import java.util.List;

public class Test {
    public void processItems(List<String> items) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i) != null && !items.get(i).isEmpty()) {
                // This is a complex block that the model might flag
                if (items.get(i).length() > 10) {
                     System.out.println("Processing long item: " + items.get(i));
                     System.out.println("Item has been processed.");
                }
            }
        }
    }
}
