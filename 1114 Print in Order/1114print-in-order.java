import java.util.concurrent.Semaphore;

class Foo {
    private final Semaphore semSecond = new Semaphore(0);
    private final Semaphore semThird = new Semaphore(0);

    public Foo() {}

    public void first(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        semSecond.release();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        semSecond.acquire();
        printSecond.run();
        semThird.release();
    }

    public void third(Runnable printThird) throws InterruptedException {
        semThird.acquire();
        printThird.run();
    }
}
