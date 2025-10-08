import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;

class Order{
    String orderId;
    String customerId;
    String customerName;
    int burgerQty;
    int status;

    Order(String orderId, String customerId, String customerName, int burgerQty, int status){
        this.orderId=orderId;
        this.customerId=customerId;
        this.customerName=customerName;
        this.burgerQty=burgerQty;
        this.status=status;
    }
}

class iHungryShop{
    public static final double BURGERPRICE = 500;
    public static final int PREPARING = 0;
    public static final int DELIVERED = 1;
    public static final int CANCELLED = 2;

    static Order[] orders=new Order[0];
    static int lastOrderNumber = 0;
    private static int customerCounter = 1;

    public static String generateCustomerId(){
        return String.format("C%03d", customerCounter++);
    }

    public static String generateOrderId(){
        lastOrderNumber++;
        return String.format("B%03d", lastOrderNumber);
    }

    public static Order getOrderById(String oid){
        for(Order order:orders){
            if(order.orderId.equalsIgnoreCase(oid)){
                return order;
            }
        }
        return null;
    }

    public static void addOrder(String oid, String cid, String cname, int qty, int status){
        Order[] temp = new Order[orders.length + 1];
        System.arraycopy(orders, 0, temp, 0, orders.length);
        temp[orders.length] = new Order(oid, cid, cname, qty, status);
        orders = temp;
    }

    public static int findOrderIndex(String id){
        for(int i = 0; i<orders.length; i++){
            if(orders[i].orderId.equalsIgnoreCase(id)) return i;
        }
        return -1;
    }

    public static String getCustomerName(String cid){
        for(Order order:orders){
            if(order.customerId.equals(cid)) return order.customerName;
        }
        return null;
    }

    public static String getStatusText(int status){
        switch(status){
            case PREPARING:return "Preparing";
            case DELIVERED:return "Delivered";
            case CANCELLED:return "Cancelled";
            default: return "Unknown";
        }
    }

    public static String[] getUniqueCustomerIds(){
        if(orders.length==0) return new String[0];

        String[] tempIds = new String[orders.length];
        int count=0;

        for(Order order:orders){
            boolean found = false;
            for(int i=0; i< count; i++){
                if(tempIds[i].equals(order.customerId)){
                    found=true;
                    break;
                }
            }
            if(!found){
                tempIds[count++]=order.customerId;
            }
        }

        String[] uniqueIds=new String[count];
        System.arraycopy(tempIds,0,uniqueIds,0,count);
        return uniqueIds;
    }
}

public class iHungryShopUI extends JFrame{

    public iHungryShopUI(){
        setTitle("iHungry Burger");
        setSize(700,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Welcome to iHungry", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(204, 153, 0));
        leftPanel.add(title, BorderLayout.NORTH);

        JLabel burgerImage = new JLabel(new ImageIcon("assets/burger.png"));
        burgerImage.setHorizontalAlignment(SwingConstants.CENTER);
        leftPanel.add(burgerImage, BorderLayout.CENTER);

        JLabel footer = new JLabel("@ICET", SwingConstants.CENTER);
        footer.setFont(new Font("Arial",Font.PLAIN,12));
        leftPanel.add(footer,BorderLayout.SOUTH);

        JPanel rightPanel=new JPanel();
        rightPanel.setBackground(new Color(240,240,240));
        rightPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets=new Insets(10,0,10,0);
        gbc.fill=GridBagConstraints.HORIZONTAL;

        JButton btnPlaceOrder=createMenuButton("Place Order");
        JButton btnViewOrders=createMenuButton("View Orders");
        JButton btnSearchOrders=createMenuButton("Search Orders");
        JButton btnUpdateOrder=createMenuButton("Update Order");
        JButton btnSearchCustomer=createMenuButton("Search Customer");
        JButton btnBestCustomer=createMenuButton("Best Customer");
        JButton btnExit=createMenuButton("Exit");

        gbc.gridx=0;
        gbc.gridy=0; rightPanel.add(btnPlaceOrder,gbc);
        gbc.gridy++;  rightPanel.add(btnViewOrders,gbc);
        gbc.gridy++;  rightPanel.add(btnSearchOrders,gbc);
        gbc.gridy++;  rightPanel.add(btnUpdateOrder,gbc);
        gbc.gridy++;  rightPanel.add(btnSearchCustomer,gbc);
        gbc.gridy++;  rightPanel.add(btnBestCustomer,gbc);
        gbc.gridy++;  rightPanel.add(btnExit,gbc);

        btnPlaceOrder.addActionListener(e -> showPlaceOrderDialog());
        btnViewOrders.addActionListener(e -> showViewOrdersDialog());
        btnSearchOrders.addActionListener(e -> searchOrdersDialog());
        btnUpdateOrder.addActionListener(e -> showUpdateOrderDialog());
        btnSearchCustomer.addActionListener(e -> showSearchCustomerDialog());
        btnBestCustomer.addActionListener(e -> showBestCustomerDialog());
        btnExit.addActionListener(e -> System.exit(0));

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private JButton createMenuButton(String text){
        JButton button = new JButton(text);
        button.setBackground(new Color(200, 50, 50));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(200, 40));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }

    private JButton createOrderListButton(String text){
        JButton button = new JButton(text);
        button.setBackground(new Color(200, 50, 50));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(200, 40));
        return button;
    }

    private JButton createRedButton(String text){
        JButton button = new JButton(text);
        button.setBackground(new Color(200, 50, 50));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(100, 35));
        return button;
    }

    private JButton createGreenButton(String text){
        JButton button = new JButton(text);
        button.setBackground(new Color(0, 180, 0));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 35));
        return button;
    }

    private void showUpdateOrderDialog(){
        String orderId = JOptionPane.showInputDialog(this, "Enter Order ID to update:");
        if(orderId == null || orderId.trim().isEmpty()) return;

        Order order = iHungryShop.getOrderById(orderId.trim());
        if(order == null){
            JOptionPane.showMessageDialog(this, "Order not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        showUpdateOrderDetailsDialog(order);
    }

    private void showUpdateOrderDetailsDialog(Order order){
        JDialog dialog = new JDialog(this, "Update Order", true);
        dialog.setSize(600, 450);
        dialog.setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(200, 50, 50));
        JLabel lblTitle = new JLabel("Update Order");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle);
        dialog.add(headerPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        boolean isUpdatable = (order.status == iHungryShop.PREPARING);

        String currentStatusText = iHungryShop.getStatusText(order.status);

        JLabel lblStatus = new JLabel("Order Status");
        String[] statusOptions = {"Preparing", "Delivered", "Cancelled"};
        JComboBox<String> cmbStatus = new JComboBox<>(statusOptions);
        cmbStatus.setSelectedItem(currentStatusText);
        cmbStatus.setEnabled(isUpdatable);

        JLabel lblWarning = new JLabel("");
        lblWarning.setForeground(Color.RED);

        if(!isUpdatable){
            lblWarning.setText("This order has been " + currentStatusText + "! You cannot update it.");
        }

        JLabel lblOrderId = new JLabel("Order Id");
        JTextField tfOrderId = new JTextField(order.orderId, 10);
        tfOrderId.setEditable(false);
        tfOrderId.setBackground(Color.LIGHT_GRAY);

        JLabel lblCustomerId = new JLabel("Customer Id");
        JTextField tfCustomerId = new JTextField(order.customerId, 10);
        tfCustomerId.setEditable(false);
        tfCustomerId.setBackground(Color.LIGHT_GRAY);

        JLabel lblName = new JLabel("Name");
        JTextField tfName = new JTextField(order.customerName, 15);
        tfName.setEditable(false);
        tfName.setBackground(Color.LIGHT_GRAY);

        JLabel lblQty = new JLabel("Order QTY");
        JTextField tfQty = new JTextField(String.valueOf(order.burgerQty), 10);
        tfQty.setEnabled(isUpdatable);

        JLabel lblTotal = new JLabel("Total");
        JLabel lblTotalValue = new JLabel(String.format("%.2f", order.burgerQty * iHungryShop.BURGERPRICE));
        lblTotalValue.setForeground(Color.RED);
        lblTotalValue.setFont(new Font("Arial", Font.BOLD, 16));

        gbc.gridx = 0; gbc.gridy = 0; mainPanel.add(lblStatus, gbc);
        gbc.gridx = 1; mainPanel.add(cmbStatus, gbc);
        gbc.gridx = 2; gbc.anchor = GridBagConstraints.EAST; mainPanel.add(lblWarning, gbc);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 1; mainPanel.add(lblOrderId, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL; mainPanel.add(tfOrderId, gbc);
        gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;

        gbc.gridx = 0; gbc.gridy = 2; mainPanel.add(lblCustomerId, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL; mainPanel.add(tfCustomerId, gbc);
        gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;

        gbc.gridx = 0; gbc.gridy = 3; mainPanel.add(lblName, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL; mainPanel.add(tfName, gbc);
        gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;

        gbc.gridx = 0; gbc.gridy = 4; mainPanel.add(lblQty, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL; mainPanel.add(tfQty, gbc);
        gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;

        gbc.gridx = 0; gbc.gridy = 5; mainPanel.add(lblTotal, gbc);
        gbc.gridx = 1; mainPanel.add(lblTotalValue, gbc);

        dialog.add(mainPanel, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        JButton btnUpdate = createGreenButton("Update Order");
        JButton btnBack = createRedButton("Back");

        btnUpdate.setEnabled(isUpdatable);

        footerPanel.add(btnUpdate);
        footerPanel.add(btnBack);
        dialog.add(footerPanel, BorderLayout.SOUTH);

        tfQty.addCaretListener(e ->{
            try{
                int qty = Integer.parseInt(tfQty.getText().trim());
                if(qty > 0){
                    double total = qty * iHungryShop.BURGERPRICE;
                    lblTotalValue.setText(String.format("%.2f", total));
                }else{
                    lblTotalValue.setText("0.00");
                }
            }catch(NumberFormatException ex){
                lblTotalValue.setText("---");
            }
        });

        btnBack.addActionListener(e -> dialog.dispose());

        btnUpdate.addActionListener(e ->{
            int newQty;
            try{
                newQty = Integer.parseInt(tfQty.getText().trim());
                if(newQty <= 0) throw new NumberFormatException();
            }catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(dialog, "Invalid quantity! Must be a positive number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String selectedStatus = (String) cmbStatus.getSelectedItem();
            int newStatus;
            switch(selectedStatus){
                case "Delivered":
                    newStatus = iHungryShop.DELIVERED;
                    break;
                case "Cancelled":
                    newStatus = iHungryShop.CANCELLED;
                    break;
                default:
                    newStatus = iHungryShop.PREPARING;
                    break;
            }

            if(order.status == iHungryShop.PREPARING){
                order.burgerQty = newQty;
                order.status = newStatus;

                JOptionPane.showMessageDialog(dialog,
                    "Order " + order.orderId + " updated successfully!\n" +
                    "New QTY: " + newQty + "\n" +
                    "New Status: " + iHungryShop.getStatusText(newStatus),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            }else{
                JOptionPane.showMessageDialog(dialog, "Cannot update: order is no longer in 'Preparing' status.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            dialog.dispose();
        });

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showPlaceOrderDialog(){
        JDialog dialog = new JDialog(this, "Place Order", true);
        dialog.setSize(600, 400);
        dialog.setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(200, 50, 50));
        JLabel lblTitle = new JLabel("Place Order");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle);
        dialog.add(headerPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String orderId = iHungryShop.generateOrderId();
        String customerId = iHungryShop.generateCustomerId();

        JLabel lblOrderId = new JLabel("Order Id :");
        JLabel lblOrderValue = new JLabel(orderId);
        gbc.gridx = 0; gbc.gridy = 0; mainPanel.add(lblOrderId, gbc);
        gbc.gridx = 1; mainPanel.add(lblOrderValue, gbc);

        JLabel lblCustomerId = new JLabel("Customer Id :");
        JLabel lblCustomerValue = new JLabel(customerId);
        gbc.gridx = 0; gbc.gridy++; mainPanel.add(lblCustomerId, gbc);
        gbc.gridx = 1; mainPanel.add(lblCustomerValue, gbc);

        JSeparator separator = new JSeparator(JSeparator.HORIZONTAL);
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(separator, gbc);
        gbc.gridwidth = 1;

        JLabel lblCustomerName = new JLabel("Customer Name :");
        JTextField tfCustomerName = new JTextField(15);
        gbc.gridx = 0; gbc.gridy++; mainPanel.add(lblCustomerName, gbc);
        gbc.gridx = 1; mainPanel.add(tfCustomerName, gbc);

        JLabel lblQty = new JLabel("Burger QTY :");
        JTextField tfQty = new JTextField(15);
        gbc.gridx = 0; gbc.gridy++; mainPanel.add(lblQty, gbc);
        gbc.gridx = 1; mainPanel.add(tfQty, gbc);

        JLabel lblStatus = new JLabel("Order Status :");
        JLabel lblStatusValue = new JLabel("Pending..");
        gbc.gridx = 0; gbc.gridy++; mainPanel.add(lblStatus, gbc);
        gbc.gridx = 1; mainPanel.add(lblStatusValue, gbc);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        JButton btnPlace = new JButton("Place Order");
        btnPlace.setBackground(new Color(0, 180, 0));
        btnPlace.setForeground(Color.WHITE);
        btnPlace.setFont(new Font("Arial", Font.BOLD, 14));
        btnPlace.setPreferredSize(new Dimension(150, 35));

        JButton btnBack = new JButton("Back to home Page");
        btnBack.setBackground(new Color(200, 50, 50));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setPreferredSize(new Dimension(150, 35));

        JButton btnCancel = new JButton("Cancel");
        btnCancel.setBackground(new Color(200, 50, 50));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancel.setPreferredSize(new Dimension(150, 35));

        buttonPanel.add(btnPlace);
        buttonPanel.add(btnBack);
        buttonPanel.add(btnCancel);

        gbc.gridx = 2; gbc.gridy = 0; gbc.gridheight = 6;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        mainPanel.add(buttonPanel, gbc);

        JLabel lblTotal = new JLabel("NET Total : 0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotal.setForeground(new Color(200, 0, 0));

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        footerPanel.add(lblTotal);

        dialog.add(mainPanel, BorderLayout.CENTER);
        dialog.add(footerPanel, BorderLayout.SOUTH);

        tfQty.addCaretListener(e ->{
            try{
                int qty = Integer.parseInt(tfQty.getText().trim());
                double total = qty * iHungryShop.BURGERPRICE;
                lblTotal.setText(String.format("NET Total : %.2f", total));
            }catch(NumberFormatException ex){
                lblTotal.setText("NET Total : 0.00");
            }
        });

        btnPlace.addActionListener(e ->{
            String cname = tfCustomerName.getText().trim();
            if(cname.isEmpty()){
                JOptionPane.showMessageDialog(dialog, "Customer name is required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int qty;
            try{
                qty = Integer.parseInt(tfQty.getText().trim());
                if(qty <= 0) throw new NumberFormatException();
            }catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(dialog, "Invalid quantity!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            iHungryShop.addOrder(orderId, customerId, cname, qty, iHungryShop.PREPARING);

            JOptionPane.showMessageDialog(dialog,
                    "Order placed successfully!\nOrder ID: " + orderId +
                    "\nCustomer ID: " + customerId +
                    "\nCustomer Name: " + cname);

            dialog.dispose();
        });

        btnBack.addActionListener(e -> dialog.dispose());
        btnCancel.addActionListener(e -> dialog.dispose());

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void searchOrdersDialog(){
        JDialog dialog = new JDialog(this, "Search Order Details", true);
        dialog.setSize(600, 400);
        dialog.setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(200, 50, 50));
        JLabel title = new JLabel("Search Order Details", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        dialog.add(header, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblOid = new JLabel("Enter Order ID : ");
        JTextField tfOid = new JTextField(10);
        JButton btnSearch = new JButton("Search");
        btnSearch.setBackground(new Color(200, 50, 50));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));

        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(lblOid, gbc);
        gbc.gridx = 1; mainPanel.add(tfOid, gbc);
        gbc.gridx = 2; mainPanel.add(btnSearch, gbc);

        JLabel lblCidVal = new JLabel("Customer ID : -");
        JLabel lblNameVal = new JLabel("Name : -");
        JLabel lblQtyVal = new JLabel("QTY : -");
        JLabel lblValueVal = new JLabel("Total : 0.00");
        JLabel lblStatusVal = new JLabel("Order Status : -");

        Font infoFont = new Font("Arial", Font.PLAIN, 16);
        lblCidVal.setFont(infoFont);
        lblNameVal.setFont(infoFont);
        lblQtyVal.setFont(infoFont);
        lblValueVal.setFont(infoFont);
        lblStatusVal.setFont(infoFont);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(lblCidVal, gbc);
        gbc.gridy++;
        mainPanel.add(lblNameVal, gbc);
        gbc.gridy++;
        mainPanel.add(lblQtyVal, gbc);
        gbc.gridy++;
        mainPanel.add(lblValueVal, gbc);
        gbc.gridy++;
        mainPanel.add(lblStatusVal, gbc);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblFooter = new JLabel("@ICET");
        lblFooter.setFont(new Font("Arial", Font.PLAIN, 12));
        footerPanel.add(lblFooter);
        dialog.add(footerPanel, BorderLayout.SOUTH);

        dialog.add(mainPanel, BorderLayout.CENTER);

        btnSearch.addActionListener(e ->{
            String oid = tfOid.getText().trim();
            if(oid.isEmpty()){
                JOptionPane.showMessageDialog(dialog, "Enter Order ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Order order = iHungryShop.getOrderById(oid);
            if(order == null){
                JOptionPane.showMessageDialog(dialog, "Order not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            lblCidVal.setText("Customer ID : " + order.customerId);
            lblNameVal.setText("Name : " + order.customerName);
            lblQtyVal.setText("QTY : " + order.burgerQty);
            lblValueVal.setText("Total : " + String.format("%.2f", order.burgerQty * iHungryShop.BURGERPRICE));
            lblStatusVal.setText("Order Status : " + iHungryShop.getStatusText(order.status));
        });

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showViewOrdersDialog(){
        JDialog dialog = new JDialog(this, "View Orders", true);
        dialog.setSize(700, 450);
        dialog.setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setPreferredSize(new Dimension(350, 450));

        JLabel title = new JLabel("Welcome to Burgers", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(204, 153, 0));
        leftPanel.add(title, BorderLayout.NORTH);

        JLabel burgerImage = new JLabel(new ImageIcon("assets/burger.png"));
        burgerImage.setHorizontalAlignment(SwingConstants.CENTER);
        leftPanel.add(burgerImage, BorderLayout.CENTER);

        JLabel footer = new JLabel("@ICET", SwingConstants.CENTER);
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        leftPanel.add(footer, BorderLayout.SOUTH);

        dialog.add(leftPanel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(new Color(240, 240, 240));

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(200, 50, 50));
        JLabel lblHeader = new JLabel("View Orders");
        lblHeader.setFont(new Font("Arial", Font.BOLD, 20));
        lblHeader.setForeground(Color.WHITE);
        headerPanel.add(lblHeader);
        rightPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JButton btnDelivered = createOrderListButton("Delivered Orders");
        JButton btnProcessing = createOrderListButton("Processing Orders");
        JButton btnCancelled = createOrderListButton("Canceled Orders");

        gbc.gridy = 0; buttonPanel.add(btnDelivered, gbc);
        gbc.gridy = 1; buttonPanel.add(btnProcessing, gbc);
        gbc.gridy = 2; buttonPanel.add(btnCancelled, gbc);

        rightPanel.add(buttonPanel, BorderLayout.CENTER);

        JPanel exitPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        exitPanel.setOpaque(false);
        JButton btnExit = createRedButton("Exit");
        exitPanel.add(btnExit);
        rightPanel.add(exitPanel, BorderLayout.SOUTH);

        dialog.add(rightPanel, BorderLayout.CENTER);

        btnDelivered.addActionListener(e -> showDeliveredOrdersList(dialog));
        btnProcessing.addActionListener(e -> showProcessingOrdersList(dialog));
        btnCancelled.addActionListener(e -> showCancelledOrdersList(dialog));
        btnExit.addActionListener(e -> dialog.dispose());

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showProcessingOrdersList(JDialog parentDialog){
        showOrderListDialog(parentDialog, "Processing Orders", iHungryShop.PREPARING);
    }

    private void showDeliveredOrdersList(JDialog parentDialog){
        showOrderListDialog(parentDialog, "Delivered Orders", iHungryShop.DELIVERED);
    }

    private void showCancelledOrdersList(JDialog parentDialog){
        showOrderListDialog(parentDialog, "Cancelled Orders", iHungryShop.CANCELLED);
    }

    private void showOrderListDialog(JDialog parentDialog, String title, int status){
        JDialog listDialog = new JDialog(parentDialog, title, true);
        listDialog.setSize(750, 450);
        listDialog.setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(200, 50, 50));
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        header.add(titleLabel);
        listDialog.add(header, BorderLayout.NORTH);

        String[] columnNames = {"Order Id", "Customer Id", "Name", "Order QTY", "Total"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for(Order order : iHungryShop.orders){
            if(order.status == status){
                double total = order.burgerQty * iHungryShop.BURGERPRICE;
                model.addRow(new Object[]{
                    order.orderId,
                    order.customerId,
                    order.customerName,
                    order.burgerQty,
                    String.format("%.2f", total)
                });
            }
        }

        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getColumnModel().getColumn(4).setPreferredWidth(100);

        JScrollPane scrollPane = new JScrollPane(table);
        listDialog.add(scrollPane, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = createRedButton("Back");
        btnBack.addActionListener(e -> listDialog.dispose());
        footer.add(btnBack);
        listDialog.add(footer, BorderLayout.SOUTH);

        listDialog.setLocationRelativeTo(parentDialog);
        listDialog.setVisible(true);
    }

    private void showSearchCustomerDialog(){
        JDialog dialog = new JDialog(this, "Search Customer", true);
        dialog.setSize(650, 500);
        dialog.setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(200, 50, 50));
        JLabel title = new JLabel("Search Customer", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        dialog.add(header, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblCid = new JLabel("Enter Customer Id : ");
        JTextField tfCid = new JTextField(12);
        JButton btnSearch = new JButton("Search");
        btnSearch.setBackground(new Color(200, 50, 50));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        btnSearch.setFocusPainted(false);
        row1.add(lblCid);
        row1.add(tfCid);
        row1.add(btnSearch);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblName = new JLabel("Name : ");
        JLabel lblNameVal = new JLabel("-");
        row2.add(lblName);
        row2.add(lblNameVal);

        centerPanel.add(row1);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(row2);
        centerPanel.add(Box.createVerticalStrut(15));

        JPanel detailsHeader = new JPanel();
        detailsHeader.setBackground(new Color(200, 50, 50));
        JLabel lblDetails = new JLabel("Order Details", JLabel.CENTER);
        lblDetails.setForeground(Color.WHITE);
        lblDetails.setFont(new Font("Arial", Font.BOLD, 16));
        detailsHeader.add(lblDetails);
        centerPanel.add(detailsHeader);

        String[] cols = {"Order Id", "Order QTY", "Total"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(Color.LIGHT_GRAY);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(550, 200));
        centerPanel.add(scrollPane);

        dialog.add(centerPanel, BorderLayout.CENTER);

        JPanel footer = new JPanel();
        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(200, 50, 50));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setFocusPainted(false);
        footer.add(btnBack);
        dialog.add(footer, BorderLayout.SOUTH);

        btnSearch.addActionListener(e ->{
            String cid = tfCid.getText().trim();
            if(cid.isEmpty()){
                JOptionPane.showMessageDialog(dialog, "Enter Customer ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String cname = iHungryShop.getCustomerName(cid);
            if(cname == null){
                JOptionPane.showMessageDialog(dialog, "Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            lblNameVal.setText(cname);
            model.setRowCount(0);

            for(Order order : iHungryShop.orders){
                if(order.customerId.equals(cid)){
                    double total = order.burgerQty * iHungryShop.BURGERPRICE;
                    model.addRow(new Object[]{
                            order.orderId,
                            order.burgerQty,
                            String.format("%.2f", total)
                    });
                }
            }
        });

        btnBack.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showBestCustomerDialog(){
        JDialog dialog = new JDialog(this, "Best Customers", true);
        dialog.setSize(700, 500);
        dialog.setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(200, 50, 50));
        JLabel title = new JLabel("Best Customers", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        dialog.add(header, BorderLayout.NORTH);

        String[] uniqueIds = iHungryShop.getUniqueCustomerIds();
        int n = uniqueIds.length;

        if(n == 0){
            JOptionPane.showMessageDialog(this, "No orders found!", "Info", JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            return;
        }

        String[] names = new String[n];
        double[] totals = new double[n];

        for(int i = 0; i < n; i++){
            String id = uniqueIds[i];
            names[i] = iHungryShop.getCustomerName(id);
            int totalQty = 0;
            for(Order order : iHungryShop.orders){
                if(order.customerId.equals(id)){
                    totalQty += order.burgerQty;
                }
            }
            totals[i] = totalQty * iHungryShop.BURGERPRICE;
        }

        for(int i = 0; i < n - 1; i++){
            for(int j = i + 1; j < n; j++){
                if(totals[i] < totals[j]){
                    double tempTotal = totals[i];
                    totals[i] = totals[j];
                    totals[j] = tempTotal;

                    String tempId = uniqueIds[i];
                    uniqueIds[i] = uniqueIds[j];
                    uniqueIds[j] = tempId;

                    String tempName = names[i];
                    names[i] = names[j];
                    names[j] = tempName;
                }
            }
        }

        String[] colNames = {"Customer ID", "Name", "Total"};
        DefaultTableModel model = new DefaultTableModel(colNames, 0);
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        for(int i = 0; i < n; i++){
            model.addRow(new Object[]{uniqueIds[i], names[i], String.format("%.2f", totals[i])});
        }

        JScrollPane scroll = new JScrollPane(table);
        dialog.add(scroll, BorderLayout.CENTER);

        JPanel footer = new JPanel();
        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(200, 50, 50));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.addActionListener(e -> dialog.dispose());
        footer.add(btnBack);
        dialog.add(footer, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new iHungryShopUI().setVisible(true));
    }
}
