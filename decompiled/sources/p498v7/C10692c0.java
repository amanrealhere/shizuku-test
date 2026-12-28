package p498v7;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p188h8.AbstractC5359b;
import p188h8.ThreadFactoryC5360c;
import p491v.RunnableC10523f1;

/* JADX INFO: renamed from: v7.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10692c0 {

    /* JADX INFO: renamed from: e */
    public static final ExecutorService f42675e = Executors.newCachedThreadPool(new ThreadFactoryC5360c());

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f42676a = new LinkedHashSet(1);

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f42677b = new LinkedHashSet(1);

    /* JADX INFO: renamed from: c */
    public final Handler f42678c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public volatile C10688a0 f42679d = null;

    public C10692c0(C10703i c10703i) {
        m20025d(new C10688a0(c10703i));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m20022a(InterfaceC10720y interfaceC10720y) {
        Throwable th2;
        try {
            C10688a0 c10688a0 = this.f42679d;
            if (c10688a0 != null && (th2 = c10688a0.f42673b) != null) {
                interfaceC10720y.onResult(th2);
            }
            this.f42677b.add(interfaceC10720y);
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m20023b(InterfaceC10720y interfaceC10720y) {
        C10703i c10703i;
        try {
            C10688a0 c10688a0 = this.f42679d;
            if (c10688a0 != null && (c10703i = c10688a0.f42672a) != null) {
                interfaceC10720y.onResult(c10703i);
            }
            this.f42676a.add(interfaceC10720y);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m20024c() {
        C10688a0 c10688a0 = this.f42679d;
        if (c10688a0 == null) {
            return;
        }
        C10703i c10703i = c10688a0.f42672a;
        if (c10703i != null) {
            synchronized (this) {
                Iterator it = new ArrayList(this.f42676a).iterator();
                while (it.hasNext()) {
                    ((InterfaceC10720y) it.next()).onResult(c10703i);
                }
            }
            return;
        }
        Throwable th2 = c10688a0.f42673b;
        synchronized (this) {
            ArrayList arrayList = new ArrayList(this.f42677b);
            if (arrayList.isEmpty()) {
                AbstractC5359b.m12838c("Lottie encountered an error but no failure listener was added:", th2);
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((InterfaceC10720y) it2.next()).onResult(th2);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m20025d(C10688a0 c10688a0) {
        if (this.f42679d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f42679d = c10688a0;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m20024c();
        } else {
            this.f42678c.post(new RunnableC10523f1(3, this));
        }
    }

    public C10692c0(Callable callable, boolean z9) {
        if (z9) {
            try {
                m20025d((C10688a0) callable.call());
                return;
            } catch (Throwable th2) {
                m20025d(new C10688a0(th2));
                return;
            }
        }
        ExecutorService executorService = f42675e;
        C10690b0 c10690b0 = new C10690b0(callable);
        c10690b0.f42674a = this;
        executorService.execute(c10690b0);
    }
}
