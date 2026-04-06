class Resource{
	void login() {
		Thread th = Thread.currentThread();
		String name = th.getName();
		System.out.println(name + " thread is performing login operation....");
	}
}

class LoginThread extends Thread{
	Resource resource;
	public LoginThread(Resource resource){
		this.resource = resource;
	}
	public void run(){
		resource.login();
	}
}

public class ThreadMethodsDemo {
	public static void main(String[] args) {
		Resource resource = new Resource();
		LoginThread lh = new LoginThread(resource);
		lh.setName("th -1 ");
		lh.start();

		LoginThread lh2 = new LoginThread(resource);
		lh2.setName("th -2 ");
		lh2.start();

	}
}