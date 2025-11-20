package TypeOfReferenceInMemoryManagement;

import java.lang.ref.*;

public class Example {
    public static void main(String[] args) throws InterruptedException {
        ReferenceQueue<Object> queue = new ReferenceQueue<>();

        Object softObj = new Object();
        Object weakObj = new Object();
        Object phantomObj = new Object();

        SoftReference<Object> softRef = new SoftReference<>(softObj, queue);
        WeakReference<Object> weakRef = new WeakReference<>(weakObj, queue);
        PhantomReference<Object> phantomRef = new PhantomReference<>(phantomObj, queue);

// Remove strong references
        softObj = null;
        weakObj = null;
        phantomObj = null;

// Request GC
        System.gc();
        Thread.sleep(1000);

// Access references from queue
        Reference<?> ref;
        while ((ref = queue.poll()) != null) {
            if (ref instanceof SoftReference) System.out.println("SoftReference collected");
            if (ref instanceof WeakReference) System.out.println("WeakReference collected");
            if (ref instanceof PhantomReference) System.out.println("PhantomReference collected");
        }

    }
}
