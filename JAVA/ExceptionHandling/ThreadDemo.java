class MyRunnable implements Runnable{

	public void run(){
		System.out.println("executing task by: "+Thread.currentThread().getName());
	}
}

public class ThreadDemo{
	public static void main(String[] args) {
		MyRunnable mr = new MyRunnable();
		Thread th = new Thread(mr);
		th.start();
		Thread th2 = new Thread(mr);
		th2.start();
	}
}