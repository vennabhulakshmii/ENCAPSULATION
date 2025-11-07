import java.util.Scanner;
class Bank{
	private String username;
	private int pin;

	
	public void setUsername(String username){
		this.username=username;
       }
	public String getUsername(){
		return username;
       }
	
	public void setPin(int pin){
		this.pin=pin;
       }
	public int getPin(){
		return pin;
       }
}
class User{
	
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	Bank b=new Bank();

	System.out.print("enter a username: ");
	b.setUsername(sc.next());

	System.out.print("enter a 4 digits pin: ");
	b.setPin(sc.nextInt());

	System.out.print("Re-enter your PIN to verify: ");
        int verifyPin = sc.nextInt();
	if(verifyPin==b.getPin()){
		System.out.print("please enter a new pin: ");
		b.setPin(sc.nextInt());
		System.out.print("your pin updated successfully");
       }
	else{
		System.out.print("you entered wrong");
}
	
	
}
}