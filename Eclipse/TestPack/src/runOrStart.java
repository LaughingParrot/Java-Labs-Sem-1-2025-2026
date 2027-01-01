	class MyThread2 implements Runnable {
		public void start() {
			Thread t = null;
			if(t==null) {
				t=new Thread(this);
				t.start();}
			System.out.println("start method");
		}
	
		public void run() {
			System.out.println("run method");
		}
	}
	
	class runOrStart {
		public static void main(String args[]) {
			var r = new MyThread2();
//			Thread t=new Thread(r);
			r.start();
			System.out.println("main method");
		}
	}
