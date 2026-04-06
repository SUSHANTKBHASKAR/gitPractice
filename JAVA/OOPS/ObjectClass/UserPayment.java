interface PaymentGateway{
	public abstract void pay();
}
class UPIPay implements PaymentGateway{
	public void pay(){
		System.out.println("Redirected to UPI Pay");
	}
}
class NetBanking implements PaymentGateway{
	public void pay(){
		System.out.println("Redirected to NetBanking");
	}
}
class CreditCard implements PaymentGateway{
	public void pay(){
		System.out.println("Redirected to CreditCard");
	}
}
class UserPayment{
	public static void main(String[] args) {
		PaymentGateway pg= new  UPIPay();
		pg.pay();
		PaymentGateway pg1= new NetBanking();
		pg1.pay();
		PaymentGateway pg2= new CreditCard();
		pg2.pay();
	}
}