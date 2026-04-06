//=================Interface Layer==================
interface Tender{
	public abstract void match(String name);
}
//=================Object Creation layer=============
class Dalal{
	static T modeOfGirl(String type){
		if(type.equals("Simran")){
			return new UPIPay();
		}else if(type.equals("Geeta")){
			return new NetBanking();
		}else if(type.equals("Babita")){
			return new CreditCard();
		}else{
			return null;
			
		}
	}
}
//==================Implementation layer===============
class UPIPay implements PaymentGateway{
	public void match(String ){
		System.out.println("Redirected to UPI Pay: "+amount);
	}
}
class NetBanking implements PaymentGateway{
	public void match(int amount){
		System.out.println("Redirected to NetBanking: "+amount);
	}
}
class CreditCard implements PaymentGateway{
	public void match(int amount){
		System.out.println("Redirected to CreditCard: "+amount);
	}
}
//================Main Layer==================
class App{
	public static void main(String[] args) {
		PaymentGateway pg= Gateway.modeOfPayment ("NetBanking");
		pg.pay(100);
		
	}
}