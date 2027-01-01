//If two threads are waiting for each other
//forever , such type of infinite waiting is called
//deadlock.
//• synchronized keyword is the only reason for
//deadlock situation , hence while using
//synchronized keyword , we have to take
//special care.
//• There are no resolution techniques for
//deadlock but several prevention techniques
//are available
//→ Example
class A {
	public synchronized void d1(B b) {
		System.out.println("Thread1 starts execution of d1() method");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
		}
		System.out.println("Thread1 trying to call B’s last() method");
		b.last();
	}

	public synchronized void last() {
		System.out.println("Inside A, this is last() method");
	}
}

class B {
	public synchronized void d2(A a) {
		System.out.println("Thread2 starts execution of d2() method");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
		}
		System.out.println("Thread2 trying to call A’s last() method");
		a.last();
	}

	public synchronized void last() {
		System.out.println("Inside B, this is last() method");
	}
}

class DeadLock extends Thread {
	A a = new A();
	B b = new B();

	public void m1() {
		this.start();
		a.d1(b);
	}

	public void run() {
		b.d2(a);
	}

	public static void main(String args[]) {
		DeadLock d = new DeadLock();
		d.m1();
	}
}