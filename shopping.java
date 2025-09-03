import java.util.*;
import java.util.Date;
import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;

public class shopping{
    static String name;
    static String number;
    static int product_id;
    static cart cart_list;
    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public shopping(String name, String number, int product_id, cart cart_list, Connection con) {
        this.name = name;
        this.number = number;
        this.product_id = product_id;
        this.cart_list = cart_list;
        this.con = con;
        
        if (product_id != 0) {
            generateBillForProduct();
        } else {
            generateBillForCart();
        }       
    }
    public void payment_options(int amount){
        boolean b = true;
        System.out.println("total product amount is : "+amount);
        System.out.println("Delivery fees : 40");
        System.out.println("total payable amount is : "+(amount+40));
        while(b){
            System.out.println("Select Your Payment Option");
            System.out.println("Press 1 For Cash On Delivery.");
            System.out.println("Press 2 For Card.");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("order placed !!.........");
                    b = false;
                    break;
                    case 2:
                    System.out.println("We accept:-");
                    System.out.println("Press 1 for Master Card");
                    System.out.println("Press 2 for RUPAY Card");
                    System.out.println("Press 3 for Visa");
                    int n18 = sc.nextInt();
                    if(n18>0&&n18<4){
                        sc.nextLine();
                        System.out.println("Enter your Bank Name: ");
                        String bank = sc.nextLine();
                        System.out.println("Card Number: ");
                        Long n19 = sc.nextLong();
                        System.out.println("Enter CVV Code: ");
                        int n20 = sc.nextInt();
                        System.out.println("Enter PIN Number: ");
                        int n21 = sc.nextInt();
                        int min = 1000;
                        int max = 9999;
                        int OTP = (int) (Math.random() * (max - min + 1)) + min;
                        System.out.println("Your OTP is: " + OTP);
                        System.out.print("Enter OTP : ");
                        int otp = sc.nextInt();
                        if(otp==OTP){
                            System.out.println("order placed !!.........");
                        }else{
                            System.out.println("Incurrect OTP !!.......");
                        }
                    }else{
                        System.out.println("Select valid option !!...........");
                    }
                    b = false;
                    break;

                    default : 
                    System.out.println("Enter Valid choice....");
                }
            }
    }
    private void generateBillForProduct() {
        System.out.println("--------------------------------------------------------------------");
        try {
            String query = "SELECT * FROM products WHERE product_id = ?";
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, product_id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                String productName = rs.getString("product_name");
                int price = rs.getInt("price");
                String billContent = "Customer Name: " + name + "\n"+ "Customer Number: " + number + "\n"+ "Product Name: " + productName + "\n"+ "Price: $" + price + "\n"+ "Purchase Date: " + getCurrentDateTime() + "\n";
                System.out.println("-------------------------------------------------------------------------------------------");
                System.out.println(billContent);
                System.out.println("-------------------------------------------------------------------------------------------");
                payment_options(price);
                writeBillToFile(billContent);
                storePaymentDetails(productName, String.valueOf(product_id), price);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private void generateBillForCart() {
        String billContent = "Customer Name: " + name + "\n"+ "Customer Number: " + number + "\n"+ "Purchase Date: " + getCurrentDateTime() + "\n"+ "Items Purchased:\n";
        List<cart.Node> items = cart_list.getItems();
        int totalAmount = 0;
        for (cart.Node item : items) {
            billContent += "Product Name: " + item.name + ", Price: $" + item.price + "\n";
            totalAmount += item.price;
        }
        billContent += "Total Amount: $" + totalAmount + "\n";
        System.out.println(billContent);
        payment_options(totalAmount);
        writeBillToFile(billContent);
    }
    private void writeBillToFile(String billContent) {
        String fileName = "D://Bill_" + System.currentTimeMillis() + "_" + getCurrentDateTime() + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(billContent);
            writer.flush();
            System.out.println("Bill downloaded successfully to : " + new File(fileName).getPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void storePaymentDetails(String itemsPurchased, String itemIds, int amount) {
        String query = "INSERT INTO payments (customer_name, customer_number, purchase_date, bill_number, purchased_items_name, items_id, amount) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            int randomNumber = (int) (Math.random() * 100) + 1; 
            stmt.setString(1, name);
            stmt.setString(2, number);
            stmt.setString(3, getCurrentDateTime());
            stmt.setInt(4, randomNumber); 
            stmt.setString(5, itemsPurchased);
            stmt.setString(6, itemIds);
            stmt.setInt(7, amount); 
            stmt.executeUpdate();
            System.out.println("Payment details stored successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private String getCurrentDateTime() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
        return formatter.format(new Date());
    }
}

class cart {
    Node first;
    class Node {
        int itemNo;
        String name;
        String company;
        String colour;
        String size;
        int price;
        int rating;
        Node next;

        Node(int itemNo, String name, String company, String colour, String size, int price, int rating) {
            this.itemNo = itemNo;
            this.name = name;
            this.company = company;
            this.colour = colour;
            this.size = size;
            this.price = price;
            this.rating = rating;
            this.next = null;
        }
    }

    public void addLast(int itemNo, String name, String company, String colour, String size, int price, int rating) {
        Node n = new Node(itemNo, name, company, colour, size, price, rating);
        if (first == null) {
            first = n;
            return;
        }
        Node temp = first;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = n;
    }

    public void delete(int itemNo) {
        if (first == null) {
            return;
        }
        if (first.itemNo == itemNo) {
            first = first.next;
            return;
        }

        Node temp = first;
        Node temp1 = null;
        while (temp != null && temp.itemNo != itemNo) {
            temp1 = temp;
            temp = temp.next;
        }
        if (temp == null) {
            return;
        }
        temp1.next = temp.next;
    }

    public void printCart() {
        if (first == null) {
            System.out.println("Cart is Empty.");
            return;
        }
        Node temp = first;
        System.out.println("Your Cart:");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Item No | Name       | Company    | Colour | Size | Price | Rating");
        System.out.println("--------------------------------------------------------------------------------");
        while (temp != null) {
            System.out.println(temp.itemNo + " | " + temp.name + " | " + temp.company + " | " +
                               temp.colour + " | " + temp.size + " | " + temp.price + " | " + temp.rating);
            temp = temp.next;
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public static HashMap<Integer, cart.Node> addNodesToHashMap(cart clist) {
        HashMap<Integer, cart.Node> map = new HashMap<>();
        Node temp = clist.first;
        while (temp != null) {
            map.put(temp.itemNo, temp);
            temp = temp.next;
        }
        return map;
    }
    
    public List<Node> getItems() {
        List<Node> items = new ArrayList<>();
        Node temp = first;
        while (temp != null) {
            items.add(temp);
            temp = temp.next;
        }
        return items;
    }
}

class electronics_manu {
    static String name;
    static String number;
    static Connection con;
    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Integer> pid = new HashMap<>();
    
    electronics_manu(String name, String number, Connection con, cart cart_list) {
        this.name = name;
        this.number = number;
        this.con = con;
    }

    public static void electronic_manu() throws SQLException {
        boolean continueInElectronics = true;
        while (continueInElectronics) {
            HashMap<Integer, String> h33 = new HashMap<>();
            h33.put(1, "Mobile");
            h33.put(2, "TV");
            h33.put(3, "Fridge");
            h33.put(4, "Speaker");
            h33.put(5, "Washing Machine");
            System.out.println("Press 1 for Mobile.");
            System.out.println("Press 2 for TV.");
            System.out.println("Press 3 for Fridge.");
            System.out.println("Press 4 for Speaker.");
            System.out.println("Press 5 for Washing Machine.");
            System.out.println("Press 6 to Back.");
            int n123 = sc.nextInt();
            sc.nextLine();
            String table = h33.get(n123);
            if (table != null) {
                String query = "product_name = '"+ table +"'";
                product_details(query);
            } else if (n123 == 6) {
                return;
            } else {
                System.out.println("Enter valid input");
            }
        }
    }

    public static void product_details(String query) throws SQLException {
        String query2 = "select * from products where " + query;
        try(PreparedStatement st = con.prepareStatement(query2);
        ResultSet rs = st.executeQuery();){
        int i = 0;
        System.out.println("====================================================================================");
        System.out.println("======: product_id - product_name - Brand - model - size - rating - price - warranty :======");
        while (rs.next()) {
            System.out.println(rs.getInt("product_id") + " | " + rs.getString("product_name") + " | " + rs.getString("brand") + " | " + rs.getString("colour") + " | " + rs.getString("size") + " | " + rs.getInt("rating") + " | $" + rs.getInt("price") + " | $" + rs.getInt("warranty"));
            pid.put(i, rs.getInt("product_id"));
            i++;
        }
        if (i == 0) {
            System.out.println("No product found !!!.......");
            return;
        }
        System.out.println("Press 1 to purchase or add to cart.");
        System.out.println("Press 2 for filter products.");
        System.out.println("Press 3 for back.");
        int n5 = sc.nextInt();
        switch (n5) {
            case 1:
                billing.selectOrder(); 
                break;
            case 2:
                query = billing.filterProducts(query); 
                product_details(query);
                break;
            case 3:
                return; 
            default:
                System.out.println("Enter valid input");
                product_details(query); 
                break;
        }
        }
    }
}

class MyStack {
    int top = -1;
    int cap;
    Runnable[] stack;
    MyStack(int size) {
        stack = new Runnable[size];
        cap = size;
    }

    void push(Runnable method) {
        if (top >= cap - 1) {
        } else {
            stack[++top] = method;
        }
    }

    Runnable pop() {
        if (top <= -1) {
            return null;
        } else {
            Runnable poppedMethod = stack[top--];
            return poppedMethod;
        }
    }

    void display() {
        if (top < 0) {
        } else {
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }

    Runnable peek(int x) {
        if ((top - x + 1) <= -1) {
            return null;
        } else {
            return stack[top - x + 1];
        }
    }
}

class billing {
    public static String name;
    public static String number;
    public static Connection con;
    public static Scanner sc = new Scanner(System.in);
    public static cart cartList = new cart();
    public static HashMap<Integer, Integer> id = new HashMap<>();

    public billing(String name, String number, Connection con) {
        this.name = name;
        this.number = number;
        this.con = con;
    }

    public static void printOptions() throws SQLException {
        boolean continueRunning = true;
        while (continueRunning) {
            System.out.println("\n---------------------- Main Menu ----------------------");
            System.out.println("1. show menu");
            System.out.println("2. View Cart");
            System.out.println("3. See Your Orders");
            System.out.println("4. Exit");
            System.out.print("Please select an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    billingMenu();
                    break;
                case 2:
                    cartList.printCart();
                    if(cartList.first != null){
                        System.out.println("\nWould you like to buy all items?");
                        System.out.println("1. Yes");
                        System.out.println("2. No");
                        System.out.print("Please select an option: ");
                        int n = sc.nextInt();
                        if (n == 1) {
                            new shopping(name, number, 0, cartList, con);
                            cartList.first=null;
                        }
                    }
                    break;
                case 3:
                    seeOrders();
                    break;
                case 4:
                    continueRunning = false;
                    System.out.println("\nExiting the application. Thank you for using our service!");
                    break;
                default:
                    System.out.println("\nInvalid input. Please select a valid option.");
                    break;
            }
        }
    }

    public static void seeOrders() throws SQLException {
        String query = "SELECT * FROM payments WHERE customer_name = ? AND customer_number = ?";
        try (PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, name);
            st.setString(2, number);
            try (ResultSet rs = st.executeQuery()) {
                boolean results = false;
                System.out.println("\n--------------------- Your Orders ---------------------");
                System.out.println("Bill Number | Purchase Date | Item Names | Item IDs | Amount");
                System.out.println("--------------------------------------------------------");
                while (rs.next()) {
                    results = true;
                    int billNumber = rs.getInt("bill_number");
                    String purchaseDate = rs.getString("purchase_date");
                    String purchasedItemsName = rs.getString("purchased_items_name");
                    String itemIds = rs.getString("items_id");
                    double amount = rs.getDouble("amount");
                    System.out.println(billNumber + " | " + purchaseDate + " | " + purchasedItemsName + " | " + itemIds + " | $" + amount);
                }
                if (!results) {
                    System.out.println("\nNo orders found.");
                }
            }
        }
    }

    public static void billingMenu() throws SQLException {
        boolean continuebilling = true;
        while (continuebilling) {
            System.out.println("\n------------------- billing Menu -------------------");
            System.out.println("1. Fashion");
            System.out.println("2. Electronics");
            System.out.println("3. Back");
            System.out.print("Please select an option: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    clothingMenu();
                    break;
                case 2:
                    electronics_manu electronicsMenu = new electronics_manu(name, number, con, cartList);
                    electronicsMenu.electronic_manu();
                    break;
                case 3:
                    continuebilling = false;
                    break;
                default:
                    System.out.println("\nInvalid input. Please select a valid option.");
                    break;
            }
        }
    }

    public static void clothingMenu() throws SQLException {
        HashMap<Integer, String> clothingOptions = new HashMap<>();
        clothingOptions.put(1, "Tshirt");
        clothingOptions.put(2, "Shirt");
        clothingOptions.put(3, "Jacket");
        clothingOptions.put(4, "Jeans");
        clothingOptions.put(5, "Sneakers");
        System.out.println("\n------------------ Clothing Menu -------------------");
        System.out.println("1. T-shirt");
        System.out.println("2. Shirt");
        System.out.println("3. Jacket");
        System.out.println("4. Jeans");
        System.out.println("5. Sneakers");
        System.out.println("6. Back");
        System.out.print("Please select an option: ");
        int choice = sc.nextInt();
        sc.nextLine(); 
        String item = clothingOptions.get(choice);
        if (item != null) {
            String query = "product_name = '" + item + "'";
            showClothingDetails(query);
        } else if (choice == 6) {
            return;
        } else {
            System.out.println("\nInvalid input. Please select a number between 1 and 6.");
            clothingMenu();
        }
    }

    public static void showClothingDetails(String query) throws SQLException {
        String sqlQuery = "SELECT * FROM products WHERE " + query;
        try (PreparedStatement st = con.prepareStatement(sqlQuery);
            ResultSet rs = st.executeQuery()) {
            int i = 0;
            System.out.println("\n------------------ Product Details ------------------");
            System.out.println("Product ID | Name | Brand | Colour | Size | Price | Rating");
            System.out.println("--------------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("product_id") + " | " + rs.getString("product_name") + " | " + rs.getString("brand") + " | " + rs.getString("colour") + " | " + rs.getString("size") + " | " + rs.getInt("rating") + " | $" + rs.getInt("price"));
                id.put(i, rs.getInt("product_id"));
                i++;
            }
            if (i == 0) {
                System.out.println("\nNo products found.");
            } else {
                System.out.println("\n1. Purchase or Add to Cart");
                System.out.println("2. Filter Products");
                System.out.println("3. Back");
                System.out.print("Please select an option: "); 
                int option = sc.nextInt();
                sc.nextLine();
                switch (option) {
                    case 1:
                        selectOrder();
                        break;
                    case 2:
                        query = filterProducts(query);
                        showClothingDetails(query);
                        break;
                    case 3:
                        return;
                    default:
                        System.out.println("\nInvalid input. Please select a number between 1 and 3.");
                        showClothingDetails(query);
                        break;
                }
            }
        }
    }

    public static void selectOrder() throws SQLException {
        System.out.print("Enter Product ID: ");
        int productId = sc.nextInt();
        sc.nextLine();
        String q = "select product_id from products where product_id = "+productId;
        java.sql.Statement st = con.createStatement();
        ResultSet rs =st.executeQuery(q);
        if (rs.next()) {
            System.out.println("\n1. Purchase");
            System.out.println("2. Add to Cart");
            System.out.print("Please select an option: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                new shopping(name, number, productId, cartList, con);
                printOptions();
            } else if (choice == 2) {
                addToCart(productId);
            } else {
                System.out.println("\nInvalid input. Please enter 1 or 2.");
                System.out.println("Press 1 to return to clothing menu or any other key to reenter Product ID.");
                int c = sc.nextInt();
                sc.nextLine(); 
                if (c == 1) {
                    clothingMenu();
                } else {
                    selectOrder();
                }
            }
        } else {
            System.out.println("\nProduct ID not found. Please try again.");
            selectOrder();
        }
    }
    
    public static void addToCart(int productId) throws SQLException {
        String query = "SELECT * FROM products WHERE product_id = ?";
        try (PreparedStatement st = con.prepareStatement(query)) {
            st.setInt(1, productId);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    cartList.addLast(rs.getInt("product_id"), rs.getString("product_name"), rs.getString("brand"), rs.getString("colour"), rs.getString("size"), rs.getInt("rating"), rs.getInt("price"));
                    System.out.println("\n" + rs.getString("product_name") + " has been added to the cart.");
                }
            }
        }
    }

    public static String filterProducts(String query) throws SQLException {
        System.out.println("\n------------------ Filter Products ------------------");
        System.out.println("1. By Price");
        System.out.println("2. By Colour");
        System.out.println("3. By Brand");
        System.out.println("4. By Rating");
        System.out.println("5. Back");
        System.out.print("Please select an option: ");
        int n = sc.nextInt();
        sc.nextLine();
        switch (n) {
            case 1:
                System.out.print("Enter starting price range: ");
                int startPrice = sc.nextInt();
                System.out.print("Enter ending price range: ");
                int endPrice = sc.nextInt();
                sc.nextLine();
                query += " AND price BETWEEN " + startPrice + " AND " + endPrice;
                break;
            case 2:
                System.out.print("Enter Colour: ");
                String colour = sc.nextLine();
                query += " AND colour = '" + colour + "'";
                break;
            case 3:
                System.out.print("Enter Brand: ");
                String brand = sc.nextLine();
                query += " AND brand = '" + brand + "'";
                break;
            case 4:
                System.out.print("Enter starting rating range: ");
                int startRating = sc.nextInt();
                System.out.print("Enter ending rating range: ");
                int endRating = sc.nextInt();
                sc.nextLine();
                query += " AND rating BETWEEN " + startRating + " AND " + endRating;
                break;
            case 5:
                break;
            default:
                System.out.println("\nInvalid input. Please select a number between 1 and 5.");
                query = filterProducts(query);
                break;
        }
        return query;
    }
}

class SignIn {
    static MyStack prev = new MyStack(50); 
    static billing s = null;
    static Connection con;
    static Scanner sc = new Scanner(System.in);

    SignIn(Connection con) {
        this.con = con;
    }

    public void navigateTo(Runnable newState) throws Exception {
        newState.run(); 
    }

    public void rollback() throws Exception {
        Runnable previousState = prev.pop(); 
        if (previousState != null) {
            previousState.run();
        } else {
            System.out.println("Stack is empty. Exiting...");
        }
    }

    public void welcomePoint() throws Exception {
        boolean b=true;
        while (b) {
        System.out.println("= = = = = = = = = = = = Welcome to Ar-mart = = = = = = = = = = = =");
        System.out.println("1. Sign up");
        System.out.println("2. Log in");
        System.out.println("3. Rollback");
        System.out.println("4. Exit the Application");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
                prev.push(() -> {
                    try {
                        welcomePoint();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                navigateTo(() -> {
                    try {
                        singin();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                break;
            case 2:
                prev.push(() -> {
                    try {
                        welcomePoint();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                navigateTo(() -> {
                    try {
                        login();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                break;
            case 3:
                rollback();
                break;
                
            case 4:
                System.out.println("Exiting...");
                b=false;
                break;
            
            default :
            System.out.println("Enter Valid choice Number...");
            break;
        }
    }
}

    public void login() throws Exception {
        System.out.println("====================================================");
        System.out.println("= = = = = = = = = = = = Log in = = = = = = = = = = = =");
        System.out.println("1. Log in using Gmail");
        System.out.println("2. Log in using Phone Number");
        System.out.println("3. Rollback");
        System.out.println("4. Go to Main Menu");
        System.out.print("Enter your choice: ");
        int n = sc.nextInt();
        sc.nextLine();
        switch (n) {
            case 1:
                prev.push(() -> {
                    try {
                        login();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                navigateTo(() -> {
                    try {
                        gmail_login();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                break;
            case 2:
                prev.push(() -> {
                    try {
                        login();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                navigateTo(() -> {
                    try {
                        phone_login();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                break;
            case 3:
                rollback();
                break;
            case 4:
                prev.push(() -> {
                    try {
                        login();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                navigateTo(() -> {
                    try {
                        welcomePoint();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                break;
            default:
                System.out.println("Invalid input. Please enter 1, 2, 3, or 4.");
                login();
                break;
        }
    }

    public void phone_login() throws Exception {
        System.out.print("Enter your Phone Number: ");
        String pn = sc.nextLine();
        if (pn.length() == 10) {
            String query = "SELECT * FROM signin WHERE Phonenumber = '" + pn + "'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            if (rs.next()) {
                int min = 1000;
                int max = 9999;
                int OTP = (int) (Math.random() * (max - min + 1)) + min;
                System.out.println("Your OTP is: " + OTP);
                while (true) {
                    System.out.print("Enter OTP: ");
                    int otp = sc.nextInt();
                    sc.nextLine();
                    if (OTP == otp) {
                        System.out.println("--> Log in Successful <--");
                        s = new billing(rs.getString("Name"), rs.getString("Phonenumber"), con);
                        s.printOptions();
                        break;
                    } else {
                        System.out.println("Invalid OTP. Please try again.");
                    }
                }
            } else {
                System.out.println("Phone number is not registered.");
                rollback();
            }
        } else {
            System.out.println("Invalid Phone Number. Please enter a 10-digit number.");
            System.out.println("Press 1 to return to the start menu.");
            int a = sc.nextInt();
            sc.nextLine();
            if (a == 1) {
                rollback();
            }
        }
    }

    public void gmail_login() throws Exception {
        System.out.print("Enter your Gmail: ");
        String gmail = sc.nextLine();
        System.out.print("Enter your Password: ");
        String password = sc.nextLine();
        String[] mail = gmail.split("@");
        if (mail.length == 2 && mail[1].equals("gmail.com")) {
            String query = "SELECT * FROM signin WHERE Gmail = '" + gmail + "' AND Password = '" + password + "'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            if (rs.next()) {
                System.out.println("--> Log in Successful <--");
                s = new billing(rs.getString("Name"), rs.getString("Phonenumber"), con);
                s.printOptions();
            } else {
                System.out.println("Invalid Gmail or Password.");
                rollback();
            }
        } else {
            System.out.println("Invalid Gmail address. Please use a valid Gmail address.");
            System.out.println("Press 1 to return to the previous menu.");
            int c = sc.nextInt();
            sc.nextLine();
            if (c == 1) {
                rollback();
            }
        }
    }

    public String num_valid(String num) {
        while (num.length() != 10) {
            System.out.print("Enter a valid 10-digit Phone Number: ");
            num = sc.nextLine();
        }
        return num;
    }

    public void singin() throws Exception {
        System.out.println("== // Sign Up // ==");
        System.out.println("1. Sign up using Gmail");
        System.out.println("2. Sign up using Phone Number");
        System.out.println("3. Rollback");
        System.out.println("4. Go to Main Menu");
        System.out.print("Enter your choice: ");
        int n = sc.nextInt();
        sc.nextLine();
        switch (n) {
            case 1:
                prev.push(() -> {
                    try {
                        singin();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                navigateTo(() -> {
                    try {
                        gmail_signin();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                break;
            case 2:
                prev.push(() -> {
                    try {
                        singin();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                navigateTo(() -> {
                    try {
                        phone_signin();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
                break;
            case 3:
                rollback();
                break;
            case 4:
                welcomePoint();
                break;
            default:
                System.out.println("Invalid input. Please enter 1, 2, 3, or 4.");
                break;
        }
    }

    public void phone_signin() throws Exception {
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();
        System.out.print("Enter your Phone Number: ");
        long pn = sc.nextLong();
        sc.nextLine();
        if (pn >= 1000000000L && pn <= 9999999999L) {
            int min = 1000;
            int max = 9999;
            int OTP = (int) (Math.random() * (max - min + 1)) + min;
            System.out.println("Your OTP is: " + OTP);
            while (true) {
                System.out.print("Enter OTP: ");
                int otp = sc.nextInt();
                sc.nextLine();
                if (OTP == otp) {
                    System.out.println("--> Sign up Successful <--");
                    Statement st = con.createStatement();
                    String query = "INSERT INTO Signin(Name, Phonenumber) VALUES ('" + name + "', '" + pn + "')";
                    st.executeUpdate(query);
                    welcomePoint();
                    break;
                } else {
                    System.out.println("Invalid OTP. Please try again.");
                    System.out.println("Press 1 to return to the sign-in menu.");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if (n == 1) {
                        rollback();
                    } else {
                        phone_signin();
                    }
                }
            }
        } else {
            System.out.println("Invalid Phone Number. Please enter a 10-digit number.");
            System.out.println("Press 1 to return to the sign-in menu.");
            int n = sc.nextInt();
            sc.nextLine();
            if (n == 1) {
                rollback();
            } else {
                phone_signin();
            }
        }
    }

    public void gmail_signin() throws Exception {
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();
        System.out.print("Enter your Gmail: ");
        String gmail = sc.nextLine();
        System.out.print("Enter your Password: ");
        String password = sc.nextLine();
        System.out.print("Enter your Phone Number: ");
        String number = sc.nextLine();
        number = num_valid(number);
        String[] mail = gmail.split("@");
        if (mail.length == 2 && mail[1].equals("gmail.com")) {
            System.out.println("--> Sign up Successful <--");
            Statement st = con.createStatement();
            String query = "INSERT INTO Signin(Name, Gmail, Password, Phonenumber) VALUES ('" + name + "', '" + gmail + "', '" + password + "', '" + number + "')";
            st.executeUpdate(query);
            welcomePoint();
        } else {
            System.out.println("Invalid Gmail address. Please use a valid Gmail address.");
            System.out.println("Press 1 to return to the previous menu.");
            int a = sc.nextInt();
            sc.nextLine();
            if (a == 1) {
                rollback();
            } else {
                gmail_signin();
            }
        }
    }
}
class Main {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gp", "root", "");
        SignIn s = new SignIn(con);
        s.welcomePoint();
       
    }
}