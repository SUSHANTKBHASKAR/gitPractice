class MyUserThread extends Thread{
	public void run(){
		for (int i = 1; i <= 5 ; i++) {//3.Running
			System.out.println("Executing Task.... "+ i);
			try{
				Thread.sleep(1000);
			}catch(InterruptedException e){//4. non-runnable
				e.printStackTrace();
			}
		}
		System.out.println("Thread is Terminated....");
	}//5. Terminated/dead
}
public class ThreadLifeCycleDemo {
	public static void main(String[] args) {
		MyUserThread th = new MyUserThread();// 1. new
		th.start();//2. runnable
	}
}