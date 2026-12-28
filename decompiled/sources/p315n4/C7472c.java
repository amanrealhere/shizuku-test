package p315n4;

import a10.C0009b;
import android.os.Looper;
import java.util.ArrayList;
import mh.RunnableC7272e;
import p271kx.C6455o;
import p600z.C12938f0;

/* JADX INFO: renamed from: n4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7472c {

    /* JADX INFO: renamed from: i */
    public static final ThreadLocal f31269i = new ThreadLocal();

    /* JADX INFO: renamed from: e */
    public final C6455o f31274e;

    /* JADX INFO: renamed from: h */
    public C6455o f31277h;

    /* JADX INFO: renamed from: a */
    public final C12938f0 f31270a = new C12938f0(0);

    /* JADX INFO: renamed from: b */
    public final ArrayList f31271b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final C0009b f31272c = new C0009b(27, this);

    /* JADX INFO: renamed from: d */
    public final RunnableC7272e f31273d = new RunnableC7272e(3, this);

    /* JADX INFO: renamed from: f */
    public boolean f31275f = false;

    /* JADX INFO: renamed from: g */
    public float f31276g = 1.0f;

    public C7472c(C6455o c6455o) {
        this.f31274e = c6455o;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m16000a() {
        C6455o c6455o = this.f31274e;
        c6455o.getClass();
        return Thread.currentThread() == ((Looper) c6455o.f28243c).getThread();
    }
}
