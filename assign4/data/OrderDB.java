package data;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class OrderDB {

	private Order[] orders;
	private int count;

	public OrderDB() {
		orders = new Order[0];
		count = 0;
	}

	public void loadOrders(String fileName) {
		File file = new File(fileName);

		int records = 0;
		try (Scanner in = new Scanner(file)) {
			if (in.hasNextLine()) {
				in.nextLine();
			}
			while (in.hasNextLine()) {
				if (!in.nextLine().trim().isEmpty()) {
					records++;
				}
			}
		} catch (FileNotFoundException e) {
			System.out.println("Could not find file: " + fileName);
			return;
		}

		orders = new Order[records];
		count = 0;

		try (Scanner in = new Scanner(file)) {
			if (in.hasNextLine()) {
				in.nextLine();
			}
			while (in.hasNextLine() && count < orders.length) {
				String line = in.nextLine().trim();
				if (line.isEmpty()) {
					continue;
				}
				String[] parts = line.split(",");
				int id = Integer.parseInt(parts[0].trim());
				String customer = parts[1].trim();
				String product = parts[2].trim();
				double total = Double.parseDouble(parts[3].trim());
				String date = parts[4].trim();

				orders[count] = new Order(id, customer, product, total, date);
				count++;
			}
		} catch (FileNotFoundException e) {
			System.out.println("Could not find file: " + fileName);
		}
	}

	public void showOrders() {
		System.out.printf("%-9s%-32s%9s%n", "Order ID", "Product", "Total Amt");
		for (int i = 0; i < count; i++) {
			Order o = orders[i];
			System.out.printf("%-9d%-32s%9.2f%n", o.getOrderId(), o.getProduct(), o.getTotalAmount());
		}
	}
}