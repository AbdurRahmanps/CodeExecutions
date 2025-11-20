package TypeOfReferenceInMemoryManagement;
import java.lang.ref.*;
class NativeResource {
    private long nativePtr; // pretend this is native memory address

    public NativeResource(long ptr) {
        this.nativePtr = ptr;
    }

    public long getNativePtr() {
        return nativePtr;
    }
}

class NativeCleaner {
    private long ptr;

    public NativeCleaner(long ptr) {
        this.ptr = ptr;
    }

    public void clean() {
        System.out.println("✔ Cleaning native memory at pointer: " + ptr);
    }
}

public class RealExample {
    public static void main(String[] args) throws Exception {

        ReferenceQueue<NativeResource> refQueue = new ReferenceQueue<>();

        //  Create resource and PhantomReference
        NativeResource res = new NativeResource(9999);
        NativeCleaner cleaner = new NativeCleaner(res.getNativePtr());

        PhantomReference<NativeResource> phantom =
                new PhantomReference<>(res, refQueue);

        // Remove strong reference so object becomes eligible for GC
        res = null;

        System.out.println("Requesting GC...");
        System.gc();

        //  Wait for PhantomReference to be enqueued
        Reference<? extends NativeResource> ref = refQueue.remove();
        System.out.println("Phantom reference enqueued!");

        // Clean external/native resources
        cleaner.clean();

        //Clear phantom reference
        ref.clear();

        System.out.println("Done!");
    }
}
