package p233j4;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.IOException;

/* JADX INFO: renamed from: j4.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6090w0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C6090w0 f27152a = new C6090w0();

    /* JADX INFO: renamed from: b */
    public static final NativeSharedCounter f27153b;

    static {
        System.loadLibrary("datastore_shared_counter");
        f27153b = new NativeSharedCounter();
    }

    /* JADX INFO: renamed from: a */
    public static C6092x0 m13864a(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        NativeSharedCounter nativeSharedCounter = f27153b;
        if (nativeSharedCounter == null) {
            throw new IllegalStateException("DataStore failed to load the native library to create SharedCounter.");
        }
        int fd2 = parcelFileDescriptor.getFd();
        if (nativeSharedCounter.nativeTruncateFile(fd2) != 0) {
            throw new IOException("Failed to truncate counter file");
        }
        long jNativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd2);
        if (jNativeCreateSharedCounter >= 0) {
            return new C6092x0(nativeSharedCounter, jNativeCreateSharedCounter);
        }
        throw new IOException("Failed to mmap counter file");
    }
}
