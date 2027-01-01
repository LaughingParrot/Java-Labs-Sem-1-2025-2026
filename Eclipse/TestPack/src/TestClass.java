public class TestClass {
    public static void main(String[] args) throws Exception {

        Thread t1 = new Thread(() -> {
            try { Thread.sleep(3000); } catch (Exception e) {}
        }, "Worker-1");

        Thread t2 = new Thread(() -> {
            try { Thread.sleep(3000); } catch (Exception e) {}
        }, "Worker-2");

        t1.start();
        t2.start();

        Thread[] threadList = new Thread[10];
        System.out.println("Thread Group: "+Thread.currentThread().getThreadGroup()+"\n Is thread interrupted ?: "+Thread.currentThread().interrupted());

        int count = Thread.enumerate(threadList);

        System.out.println("Active Threads: " + count);

        for (Thread t : threadList) {
            if (t != null)
                System.out.println("Thread name: " + t.getName());
        }
    }
}
