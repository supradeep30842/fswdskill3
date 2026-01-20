package com.example.HibernateProductHQL;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();
        // ======== MAC SPARE PARTS ========
        String[] macParts = {
                "Mac Logic Board", "Mac Retina Display", "Mac Battery", "Mac Keyboard",
                "Mac Trackpad", "Mac Speaker", "Mac Cooling Fan", "Mac Heat Sink",
                "Mac SSD", "Mac RAM", "Mac USB-C Port", "Mac HDMI Adapter",
                "Mac WiFi Card", "Mac Bluetooth Module", "Mac Touch Bar",
                "Mac Touch ID Sensor", "Mac Camera", "Mac Microphone",
                "Mac Power Button", "Mac Hinges", "Mac Charging Port",
                "Mac MagSafe Cable", "Mac Thermal Paste", "Mac Display Cable",
                "Mac Backlight Sheet", "Mac Screen Bezel", "Mac Aluminum Case",
                "Mac Bottom Panel", "Mac Rubber Feet", "Mac Speaker Grill",
                "Mac Fan Connector", "Mac I/O Board", "Mac SD Card Reader",
                "Mac Audio Jack", "Mac Power IC", "Mac BIOS Chip",
                "Mac RTC Battery", "Mac Camera Cable", "Mac LCD Connector",
                "Mac Display Hinges", "Mac Keyboard Backlight",
                "Mac Battery Connector", "Mac Display Frame", "Mac Screen Glass",
                "Mac Cooling Pad", "Mac Thunderbolt Port", "Mac FaceTime Camera",
                "Mac Keyboard Flex", "Mac Trackpad Cable",
                "Mac Power Board", "Mac Sensor Cable"
        };

        // ======== INSERT PRODUCTS ========
        for (int i = 0; i < macParts.length; i++) {
            Product product = new Product(
                    macParts[i],
                    "Apple Mac Spare Part",
                    2500 + (i * 100),
                    10
            );
            dao.saveProduct(product);
        }

        System.out.println("✅ Products inserted successfully");

        // ======== DELETE ID > 43 ========
        System.out.println("🗑️ Deleting products with ID > 43");

        for (int id = 44; id <= 200; id++) { // safe upper limit
            Product p = dao.getProductById(id);
            if (p != null) {
                dao.deleteProduct(id);
                System.out.println("Deleted ID: " + id + " | Name: " + p.getName());
            }
        }

        System.out.println("✅ Deletion completed (IDs greater than 43)");
    }
}
