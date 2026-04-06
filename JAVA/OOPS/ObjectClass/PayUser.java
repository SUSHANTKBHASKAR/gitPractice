//=================Interface Layer==================
interface PaymentGateway{
	public abstract void pay(int amount);
}
//=================Object Creation layer=============
class Gateway{
	static PaymentGateway modeOfPayment(String type){
		if(type.equals("UPI")){
			return new UPIPay();
		}else if(type.equals("NetBanking")){
			return new NetBanking();
		}else if(type.equals("CreditCard")){
			return new CreditCard();
		}else{
			return null;
			
		}
	}
}
//==================Implementation layer===============
class UPIPay implements PaymentGateway{
	public void pay(int amount){
		System.out.println("Redirected to UPI Pay: "+amount);
	}
}
class NetBanking implements PaymentGateway{
	public void pay(int amount){
		System.out.println("Redirected to NetBanking: "+amount);
	}
}
class CreditCard implements PaymentGateway{
	public void pay(int amount){
		System.out.println("Redirected to CreditCard: "+amount);
	}
}
//================Main Layer==================
class PayUser{
	public static void main(String[] args) {
		PaymentGateway pg= Gateway.modeOfPayment ("NetBanking");
		pg.pay(100);
		
	}
}