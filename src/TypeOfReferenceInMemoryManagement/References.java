package TypeOfReferenceInMemoryManagement;
import java.lang.ref.*;

class MyObject {
    String name;

    MyObject(String name) {
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println(name + " is being finalized");
    }

    @Override
    public String toString() {
        return name;
    }
}
public class References {
    public static void main(String[] args) throws InterruptedException{

        ReferenceQueue<MyObject> refQueue = new ReferenceQueue<>();

        // Strong Reference
        MyObject strongRef = new MyObject("StrongObject");

        // Soft Reference
        SoftReference<MyObject> softRef = new SoftReference<>(new MyObject("SoftObject"), refQueue);

        // Weak Reference
        WeakReference<MyObject> weakRef = new WeakReference<>(new MyObject("WeakObject"), refQueue);

        // Phantom Reference
        PhantomReference<MyObject> phantomRef = new PhantomReference<>(new MyObject("PhantomObject"), refQueue);

        System.out.println("Before GC:");
        System.out.println("Strong: " + strongRef);
        System.out.println("Soft: " + softRef.get());
        System.out.println("Weak: " + weakRef.get());
        System.out.println("Phantom: " + phantomRef.get()); // always null

        // Request GC
        System.gc();
        Thread.sleep(1000); // wait a little for GC

        System.out.println("\nAfter GC:");
        System.out.println("Strong: " + strongRef); // still alive
        System.out.println("Soft: " + softRef.get()); // might be null if memory low
        System.out.println("Weak: " + weakRef.get()); // likely null
        System.out.println("Phantom: " + phantomRef.get()); // always null

        // Check ReferenceQueue
        Reference<? extends MyObject> refFromQueue;
        while ((refFromQueue = refQueue.poll()) != null) {
            System.out.println("Enqueued reference: " + refFromQueue);
        }
    }
}

