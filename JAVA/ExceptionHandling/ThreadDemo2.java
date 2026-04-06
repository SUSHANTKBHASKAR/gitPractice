class MyThread extends Thread{
	public void run(){
		for (int i=1;i<=5 ; i++) {
			System.out.println("Hi executing task by :"+Thread.currentThread().getName());
		}	
	}
}
class MyThread2 extends Thread{
	public void run(){
		for (int i=1;i<=5 ; i++) {
			System.out.println("Hello executing task by :"+Thread.currentThread().getName());
		}	
	}
}

public class ThreadDemo2{
	public static void main(String[] args) {
		MyThread mth = new MyThread();
		mth.start();
		MyThread2 mth2 = new MyThread2();
		mth2.start();
	}
}