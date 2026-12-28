package com.samsung.android.sdk.routines.p070v3.internal;

import cg.C1701c;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0004J\u001f\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/TagProviderStore;", "T", "", "<init>", "()V", "provider", "", "setDefaultProvider", "(Ljava/lang/Object;)V", "", "tag", "set", "(Ljava/lang/String;Ljava/lang/Object;)V", ExtensionConst.VALUE_SCS_OP_CLEAR, "", "timeout", "getWithTimeout", "(Ljava/lang/String;J)Ljava/lang/Object;", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TagProviderStore<T> {

    /* JADX INFO: renamed from: a */
    public Object f18082a;

    /* JADX INFO: renamed from: b */
    public final HashMap f18083b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f18084c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final void m8659a(String str, long j11) {
        Object objM20541a;
        ConcurrentHashMap concurrentHashMap = this.f18084c;
        final C1701c c1701c = new C1701c(6);
        Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(str, new Function() { // from class: com.samsung.android.sdk.routines.v3.internal.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return TagProviderStore.m8658a(c1701c, obj);
            }
        });
        AbstractC6405j.m14277e(objComputeIfAbsent, "computeIfAbsent(...)");
        synchronized (objComputeIfAbsent) {
            try {
                objComputeIfAbsent.wait(j11);
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                Log.m8645e("TagProviderStore", "waitWithTimeout: tag=" + str + ", exception", thM14262a);
            }
        }
    }

    public final void clear() {
        this.f18082a = null;
        this.f18083b.clear();
        Set<String> setKeySet = this.f18084c.keySet();
        AbstractC6405j.m14277e(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            Object obj = this.f18084c.get(str);
            if (obj != null) {
                Log.m8646i("TagProviderStore", "notify: tag=" + str + ", notifyAll");
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        }
    }

    public final T getWithTimeout(String tag, long timeout) {
        AbstractC6405j.m14278f(tag, "tag");
        T t5 = (T) this.f18083b.get(tag);
        if (t5 == null) {
            t5 = (T) this.f18082a;
        }
        if (t5 != null) {
            return t5;
        }
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("getWithTimeout: tag=", tag, ", wait ", timeout);
        sbM19445k.append(" ms until initialized...");
        Log.m8646i("TagProviderStore", sbM19445k.toString());
        m8659a(tag, timeout);
        Log.m8646i("TagProviderStore", "getWithTimeout: tag=" + tag + ", notified or timeout");
        T t8 = (T) this.f18083b.get(tag);
        return t8 != null ? t8 : (T) this.f18082a;
    }

    public final void set(String tag, T provider) {
        AbstractC6405j.m14278f(tag, "tag");
        this.f18083b.put(tag, provider);
        Object obj = this.f18084c.get(tag);
        if (obj == null) {
            return;
        }
        Log.m8646i("TagProviderStore", "notify: tag=" + tag + ", notifyAll");
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public final void setDefaultProvider(T provider) {
        this.f18082a = provider;
        if (provider != null) {
            Set<String> setKeySet = this.f18084c.keySet();
            AbstractC6405j.m14277e(setKeySet, "<get-keys>(...)");
            for (String str : setKeySet) {
                Object obj = this.f18084c.get(str);
                if (obj != null) {
                    Log.m8646i("TagProviderStore", "notify: tag=" + str + ", notifyAll");
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m8657a(String it) {
        AbstractC6405j.m14278f(it, "it");
        return new Object();
    }

    /* JADX INFO: renamed from: a */
    public static final Object m8658a(Function1 function1, Object obj) {
        return function1.invoke(obj);
    }
}
