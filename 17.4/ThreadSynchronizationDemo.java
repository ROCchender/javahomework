import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ThreadSynchronizationDemo {
    
    private int counter = 0;
    private final Lock lock = new ReentrantLock();
    private final Object lockObject = new Object();
    
    public synchronized void synchronizedMethod() {
        for (int i = 0; i < 5; i++) {
            counter++;
            System.out.println(
                Thread.currentThread().getName() + " - 方法同步 = " + counter);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
        }
    }
    
    public void synchronizedBlock() {
        synchronized (lockObject) {
            for (int i = 0; i < 5; i++) {
                counter++;
                System.out.println(
                    Thread.currentThread().getName() + " - 块同步 = " + counter);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
            }
        }
    }
    
    public void lockSynchronization() {
        lock.lock();
        try {
            for (int i = 0; i < 5; i++) {
                counter++;
                System.out.println(
                    Thread.currentThread().getName() + " - Lock锁同步 = " + counter);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
            }
        } finally {
            lock.unlock();
        }
    }
    
    public static void main(String[] args) {
        ThreadSynchronizationDemo demo = new ThreadSynchronizationDemo();
        
        System.out.println("=== 方法同步演示 ===");
        Runnable methodTask = demo::synchronizedMethod;
        Thread methodThread1 = new Thread(methodTask, "线程A");
        Thread methodThread2 = new Thread(methodTask, "线程B");
        
        methodThread1.start();
        methodThread2.start();
        
        try {
            methodThread1.join();
            methodThread2.join();
        } catch (InterruptedException e) {
        }
        
        System.out.println("\n=== 块同步演示 ===");
        Runnable blockTask = demo::synchronizedBlock;
        Thread blockThread1 = new Thread(blockTask, "线程C");
        Thread blockThread2 = new Thread(blockTask, "线程D");
        
        blockThread1.start();
        blockThread2.start();
        
        try {
            blockThread1.join();
            blockThread2.join();
        } catch (InterruptedException e) {
        }
        
        System.out.println("\n=== Lock锁同步演示 ===");
        Runnable lockTask = demo::lockSynchronization;
        Thread lockThread1 = new Thread(lockTask, "线程E");
        Thread lockThread2 = new Thread(lockTask, "线程F");
        
        lockThread1.start();
        lockThread2.start();
        
        try {
            lockThread1.join();
            lockThread2.join();
        } catch (InterruptedException e) {
        }
        
        System.out.println("\n所有同步方式演示完成！最终计数器值: " + demo.counter);
    }
}