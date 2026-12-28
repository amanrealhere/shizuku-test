package c20;

import androidx.fragment.app.C0468m0;
import ca.C1610h;
import ca.C1615m;
import com.google.common.util.concurrent.ListenableFuture;
import f00.C4469b;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import md.RunnableC7261p;
import p115e8.C4208e;
import p228j.ExecutorC5963t;
import p305m7.RunnableC7219h;
import p489uw.C10470c;
import tm.C9809a;

/* JADX INFO: renamed from: c20.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1500l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6031a;

    /* JADX INFO: renamed from: b */
    public final Object f6032b;

    /* JADX INFO: renamed from: c */
    public final Object f6033c;

    /* JADX INFO: renamed from: d */
    public final Object f6034d;

    public AbstractC1500l(C4469b c4469b, byte[] bArr, String str) {
        this.f6031a = 0;
        this.f6032b = str;
        this.f6033c = c4469b;
        this.f6034d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public C1615m m3341a(Executor executor, Callable callable, C9809a c9809a) {
        if (((AtomicInteger) this.f6033c).get() <= 0) {
            throw new IllegalStateException();
        }
        if (((C1615m) c9809a.f40245b).m3460e()) {
            C1615m c1615m = new C1615m();
            c1615m.m3464i();
            return c1615m;
        }
        C4208e c4208e = new C4208e(3);
        C1610h c1610h = new C1610h((C9809a) c4208e.f21324b);
        ((C0468m0) this.f6032b).m1377p(new RunnableC7261p(this, c9809a, c4208e, callable, c1610h), new ExecutorC5963t(executor, c9809a, c4208e, c1610h));
        return c1610h.f6535a;
    }

    /* JADX INFO: renamed from: b */
    public abstract C10470c mo3342b();

    /* JADX INFO: renamed from: c */
    public void m3343c() {
        ((ListenableFuture) this.f6034d).addListener(new RunnableC7219h(this), (Executor) this.f6032b);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo3344d();

    /* JADX INFO: renamed from: e */
    public abstract void mo3345e();

    /* JADX INFO: renamed from: f */
    public abstract byte[] mo3346f(Object obj);

    public String toString() {
        switch (this.f6031a) {
            case 1:
                return getClass().getSimpleName() + ": " + mo3342b();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ AbstractC1500l(Object obj, Object obj2, Object obj3, int i11) {
        this.f6031a = i11;
        this.f6032b = obj;
        this.f6033c = obj2;
        this.f6034d = obj3;
    }

    public AbstractC1500l() {
        this.f6031a = 3;
        this.f6033c = new AtomicInteger(0);
        this.f6034d = new AtomicBoolean(false);
        this.f6032b = new C0468m0(4);
    }

    public AbstractC1500l(C0468m0 c0468m0) {
        this.f6031a = 3;
        this.f6033c = new AtomicInteger(0);
        this.f6034d = new AtomicBoolean(false);
        this.f6032b = c0468m0;
    }
}
