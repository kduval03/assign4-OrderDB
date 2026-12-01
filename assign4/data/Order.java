package data;

public class Order {

	private int orderId;
	private String customerName;
	private String product;
	private double totalAmount;
	private String orderDate;

	public Order() {
		this(0, "", "", 0.0, "");
	}

	public Order(int orderId, String customerName, String product, double totalAmount, String orderDate) {
		this.orderId = orderId;
		this.customerName = customerName;
		this.product = product;
		this.totalAmount = totalAmount;
		this.orderDate = orderDate;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	@Override
	public String toString() {
		return orderId + "," + customerName + "," + product + "," + totalAmount + "," + orderDate;
	}
}