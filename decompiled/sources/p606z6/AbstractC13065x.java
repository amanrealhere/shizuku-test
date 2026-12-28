package p606z6;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import p578y9.AbstractC12723xe;

/* JADX INFO: renamed from: z6.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13065x {

    /* JADX INFO: renamed from: a */
    public final Context f48226a;

    /* JADX INFO: renamed from: b */
    public final WorkerParameters f48227b;

    /* JADX INFO: renamed from: c */
    public final AtomicInteger f48228c = new AtomicInteger(-256);

    /* JADX INFO: renamed from: d */
    public boolean f48229d;

    public AbstractC13065x(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f48226a = context;
        this.f48227b = workerParameters;
    }

    /* JADX INFO: renamed from: a */
    public ListenableFuture mo2132a() {
        return AbstractC12723xe.m22240a(new C13060s());
    }

    /* JADX INFO: renamed from: b */
    public void mo2133b() {
    }

    /* JADX INFO: renamed from: c */
    public abstract ListenableFuture mo2134c();

    /* JADX INFO: renamed from: d */
    public final void m22546d(int i11) {
        if (this.f48228c.compareAndSet(-256, i11)) {
            mo2133b();
        }
    }
}
