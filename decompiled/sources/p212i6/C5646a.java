package p212i6;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: i6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5646a {

    /* JADX INFO: renamed from: e */
    public static final HashMap f25732e = new HashMap();

    /* JADX INFO: renamed from: a */
    public final boolean f25733a;

    /* JADX INFO: renamed from: b */
    public final File f25734b;

    /* JADX INFO: renamed from: c */
    public final Lock f25735c;

    /* JADX INFO: renamed from: d */
    public FileChannel f25736d;

    public C5646a(String str, File file, boolean z9) {
        Lock lock;
        this.f25733a = z9;
        this.f25734b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = f25732e;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f25735c = lock;
    }

    /* JADX INFO: renamed from: a */
    public final void m13171a(boolean z9) {
        this.f25735c.lock();
        if (z9) {
            File file = this.f25734b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f25736d = channel;
            } catch (IOException e2) {
                this.f25736d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13172b() {
        try {
            FileChannel fileChannel = this.f25736d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f25735c.unlock();
    }
}
