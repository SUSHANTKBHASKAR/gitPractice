class RamAccount {
	int bal = 90000;

	synchronized void withdraw(int amt){
		String name = Thread.currentThread().getName();
		System.out.println(name + " is going to withdraw for college fees");
		if (amt > bal) {
			System.out.println(name + " balance is insufficient, " + bal + " please wait for deposit");
			try{
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println(name + " after deposit by Rahim, now balanace: " + bal);
		bal -= amt;
	}

	synchronized void deposit(int amt) {
		String name = Thread.currentThread().getName();
		System.out.println(name + " is going to deposit");
		bal +=amt;
		System.out.println(name + " deposit successfull, now you can withdraw");
		notify();
	}
}

class RamThread extends Thread{
	RamAccount ac;
	public RamThread(RamAccount ac){
		this.ac=ac;
	}
	public void run(){
		ac.withdraw(100000);
	}
}

class RahimThread extends Thread{
	RamAccount ac;
	public RahimThread(RamAccount ac){
		this.ac=ac;
	}
	public void run(){
		ac.deposit(10000);
	}
}

public class InterThread{
	public static void main(String[] args) {
		RamAccount ac = new RamAccount();
		RamThread rh1 = new RamThread(ac);
		rh1.setName("RamThread");

		RahimThread rh2 = new RahimThread(ac);
		rh2.setName("RahimThread");

		rh1.start();
		rh2.start();
	}
}