import java.util.Scanner;
class Restaurant{
	private String itemName;
	private double price;
	private int quantity;
	
	public void setItem(String itemName){
		this.itemName=itemName;
	}
	public String getItem(){
		return itemName;
	}

	public void setPrice(double price){
		this.price=price;
	}
	public double getPrice(){
		return price;
	}

	public void setQuantity(int quantity){
		this.quantity=quantity;
	}
	public int getQuantity(){
		return quantity;
	}
	public double getTotal(){
		return price * quantity;
       }
	public void displayBill(){
		System.out.println("----- BILL DETALIS -----");
		System.out.println("Item Name: "+itemName);
		System.out.println("Item Price: "+price);
		System.out.println("Quantity: "+quantity);
		System.out.println("Total: "+getTotal());
		System.out.println("--------------------");
		System.out.println("Thank you Visit again 😊");
	}
}
class  Main{
	
	public static void main(String[] args){
	  Scanner sc=new Scanner(System.in);
	Restaurant ord=new Restaurant();

	System.out.println("🍽 Welcome to Bhulakshmi's Restaurant!");
        System.out.print("Enter item name: ");
        String name = sc.nextLine();

        System.out.print("Enter item price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

	ord.setItem(name);
	ord.setPrice(price);
	ord.setQuantity(qty);

	ord.displayBill();
}
}