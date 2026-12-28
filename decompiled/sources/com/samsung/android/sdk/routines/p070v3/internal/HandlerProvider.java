package com.samsung.android.sdk.routines.p070v3.internal;

import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class HandlerProvider<T> {

    /* JADX INFO: renamed from: a */
    public volatile Object f18070a = null;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f18071b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f18072c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m8640a(String str) {
        return new Object();
    }

    /* JADX INFO: renamed from: b */
    public final void m8642b(String str) {
        Object obj = this.f18072c.get(str);
        if (obj != null) {
            Log.m8646i("HandlerProvider", "notify: tag=" + str + ", notifyAll");
            synchronized (obj) {
                obj.notifyAll();
            }
        }
    }

    public T getWithTimeout(String str, long j11) {
        T t5 = (T) this.f18071b.get(str);
        if (t5 == null) {
            t5 = this.f18070a != null ? (T) this.f18070a : null;
        }
        if (t5 != null) {
            return t5;
        }
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("getWithTimeout: tag=", str, ", wait ", j11);
        sbM19445k.append(" ms until initialized...");
        Log.m8646i("HandlerProvider", sbM19445k.toString());
        waitWithTimeout(str, j11);
        Log.m8646i("HandlerProvider", "getWithTimeout: tag=" + str + ", notified or timeout");
        T t8 = (T) this.f18071b.get(str);
        if (t8 != null) {
            return t8;
        }
        if (this.f18070a != null) {
            return (T) this.f18070a;
        }
        return null;
    }

    public void set(String tag, T handler) {
        if (handler == null) {
            this.f18071b.remove(tag);
        } else {
            this.f18071b.put(tag, handler);
        }
        m8642b(tag);
    }

    public void setDefaultHandler(T handler) {
        this.f18070a = handler;
        if (handler != null) {
            m8641a();
        }
    }

    public void waitWithTimeout(String tag, long timeout) {
        Object objComputeIfAbsent = this.f18072c.computeIfAbsent(tag, new C2824b(5));
        synchronized (objComputeIfAbsent) {
            try {
                objComputeIfAbsent.wait(timeout);
            } catch (InterruptedException e2) {
                Log.m8645e("HandlerProvider", "waitWithTimeout: tag=" + tag + ", InterruptedException", e2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8641a() {
        this.f18072c.keySet().forEach(new Consumer() { // from class: com.samsung.android.sdk.routines.v3.internal.j
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f18120a.m8642b((String) obj);
            }
        });
    }
}
