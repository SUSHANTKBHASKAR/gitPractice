class Account{
	int bal = 500;
	synchronized void withdraw(int amt) {
		String name = Thread.currentThread().getName();
		if(amt <= bal){
			try{
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			bal-=amt;
			System.out.println(name+ " " + amt + " withdraw success, now balanace: "+bal);
		} else {
			System.out.println(name+ " " + " insuffecient balance: "+bal);
		}
	}
}

class Ram extends Thread{
	Account ac;
	public Ram(Account ac){
		this.ac=ac;
	}
	public void run(){
		ac.withdraw(4000);
	}
}

class Shyam extends Thread{


	Account ac;
	public Shyam(Account ac){
		this.ac=ac;
	}
	public void run(){
		ac.withdraw(3000);
	}
}

public class MethodSynchronizationBlock{
	public static void main(String[] args) {
		Account ac = new Account();
		Ram r = new Ram(ac);
		r.setName("Ram");

		Shyam s = new Shyam(ac);
		s.setName("Shyam");

		r.start();
		s.start();

	}
} 