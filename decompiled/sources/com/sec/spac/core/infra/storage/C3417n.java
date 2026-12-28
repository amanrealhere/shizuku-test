package com.sec.spac.core.infra.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.Mutex;
import mu.AbstractC7333p;
import my.C7414b;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p079d0.C3634d;
import p086d7.C3952j;
import p099dq.AbstractC4012c;
import p131ey.AbstractC4374e1;
import p203hy.C5518c;
import p233j4.C6093y;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C3417n {

    /* JADX INFO: renamed from: l */
    public static final C3410g f19118l = new C3410g("com.sec.spac.user.secure_prefs", "com.sec.spac.user.preferences");

    /* JADX INFO: renamed from: m */
    public static final C3410g f19119m = new C3410g("com.sec.spac.transparency_report.secure_prefs", null);

    /* JADX INFO: renamed from: n */
    public static final List f19120n = AbstractC7333p.m15780j("com.sec.spac.user.secure_prefs", "com.sec.spac.transparency_report.secure_prefs");

    /* JADX INFO: renamed from: o */
    public static final ConcurrentHashMap f19121o = new ConcurrentHashMap();

    /* JADX INFO: renamed from: p */
    public static final Object f19122p = new Object();

    /* JADX INFO: renamed from: q */
    public static C3424u f19123q;

    /* JADX INFO: renamed from: a */
    public final Context f19124a;

    /* JADX INFO: renamed from: b */
    public final String f19125b;

    /* JADX INFO: renamed from: c */
    public final String f19126c;

    /* JADX INFO: renamed from: d */
    public final C6093y f19127d;

    /* JADX INFO: renamed from: e */
    public final ReentrantLock f19128e = new ReentrantLock();

    /* JADX INFO: renamed from: f */
    public final C7414b f19129f = new C7414b();

    /* JADX INFO: renamed from: g */
    public final C7414b f19130g = new C7414b();

    /* JADX INFO: renamed from: h */
    public final ConcurrentHashMap f19131h = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public final C5518c f19132i;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f19133j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f19134k;

    public C3417n(Context context, String str, String str2, C6093y c6093y, C0921r1 c0921r1) {
        this.f19124a = context;
        this.f19125b = str;
        this.f19126c = str2;
        this.f19127d = c6093y;
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.f19132i = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ExecutorC6236e.f27668c, c0921r1));
        this.f19133j = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public final long m10392a(long j11, String str) {
        m10403l();
        Object obj = this.f19131h.get(str);
        C3419p c3419p = obj instanceof C3419p ? (C3419p) obj : null;
        return c3419p != null ? c3419p.f19136a : j11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m10393b(C3409f c3409f, AbstractC9529c abstractC9529c) throws Throwable {
        C3411h c3411h;
        C7414b c7414b;
        Throwable th2;
        Mutex mutex;
        if (abstractC9529c instanceof C3411h) {
            c3411h = (C3411h) abstractC9529c;
            int i11 = c3411h.f19089L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3411h.f19089L = i11 - Integer.MIN_VALUE;
            } else {
                c3411h = new C3411h(this, abstractC9529c);
            }
        } else {
            c3411h = new C3411h(this, abstractC9529c);
        }
        Object obj = c3411h.f19092s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3411h.f19089L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                m10397f(c3409f);
                c3411h.f19090e = this;
                c7414b = this.f19129f;
                c3411h.f19091f = c7414b;
                c3411h.f19089L = 1;
                if (c7414b.mo14314a(c3411h) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) c3411h.f19090e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    mutex.mo14315d(null);
                    return Unit.f28134a;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex.mo14315d(null);
                    throw th2;
                }
            }
            C7414b c7414b2 = c3411h.f19091f;
            C3417n c3417n = (C3417n) c3411h.f19090e;
            AbstractC11267qe.m20542b(obj);
            c7414b = c7414b2;
            this = c3417n;
            c3411h.f19090e = c7414b;
            c3411h.f19091f = null;
            c3411h.f19089L = 2;
            if (this.m10402k(c3411h) != enumC9174a) {
                mutex = c7414b;
                mutex.mo14315d(null);
                return Unit.f28134a;
            }
            return enumC9174a;
        } catch (Throwable th4) {
            C7414b c7414b3 = c7414b;
            th2 = th4;
            mutex = c7414b3;
            mutex.mo14315d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r5.m10393b(r7, r0) == r1) goto L21;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10394c(Function1 function1, AbstractC9529c abstractC9529c) {
        C3412i c3412i;
        if (abstractC9529c instanceof C3412i) {
            c3412i = (C3412i) abstractC9529c;
            int i11 = c3412i.f19094L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3412i.f19094L = i11 - Integer.MIN_VALUE;
            } else {
                c3412i = new C3412i(this, abstractC9529c);
            }
        } else {
            c3412i = new C3412i(this, abstractC9529c);
        }
        Object obj = c3412i.f19097s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3412i.f19094L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c3412i.f19095e = this;
            c3412i.f19096f = function1;
            c3412i.f19094L = 1;
            if (m10395d(c3412i) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            function1 = c3412i.f19096f;
            this = c3412i.f19095e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
        C3409f c3409f = new C3409f();
        function1.invoke(c3409f);
        c3412i.f19095e = null;
        c3412i.f19096f = null;
        c3412i.f19094L = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: d */
    public final Object m10395d(AbstractC9529c abstractC9529c) throws Throwable {
        C3414k c3414k;
        Mutex mutex;
        Throwable th2;
        Mutex mutex2;
        C3417n c3417n;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C3414k) {
            c3414k = (C3414k) abstractC9529c;
            int i11 = c3414k.f19102L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3414k.f19102L = i11 - Integer.MIN_VALUE;
            } else {
                c3414k = new C3414k(this, abstractC9529c);
            }
        } else {
            c3414k = new C3414k(this, abstractC9529c);
        }
        Object obj = c3414k.f19105s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3414k.f19102L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (this.f19134k) {
                    return unit;
                }
                mutex = this.f19130g;
                c3414k.f19103e = this;
                c3414k.f19104f = mutex;
                c3414k.f19102L = 1;
                if (mutex.mo14314a(c3414k) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = c3414k.f19104f;
                c3417n = c3414k.f19103e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    c3417n.f19134k = true;
                    mutex2.mo14315d(null);
                    return unit;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.mo14315d(null);
                    throw th2;
                }
            }
            Mutex mutex3 = c3414k.f19104f;
            C3417n c3417n2 = c3414k.f19103e;
            AbstractC11267qe.m20542b(obj);
            mutex = mutex3;
            this = c3417n2;
            if (this.f19134k) {
                mutex.mo14315d(null);
                return unit;
            }
            c3414k.f19103e = this;
            c3414k.f19104f = mutex;
            c3414k.f19102L = 2;
            if (this.m10399h(c3414k) != enumC9174a) {
                c3417n = this;
                mutex2 = mutex;
                c3417n.f19134k = true;
                mutex2.mo14315d(null);
                return unit;
            }
            return enumC9174a;
        } catch (Throwable th4) {
            Mutex mutex4 = mutex;
            th2 = th4;
            mutex2 = mutex4;
            mutex2.mo14315d(null);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m10396e(String str, String str2) {
        String str3;
        m10403l();
        Object obj = this.f19131h.get(str);
        C3420q c3420q = obj instanceof C3420q ? (C3420q) obj : null;
        return (c3420q == null || (str3 = c3420q.f19137a) == null) ? str2 : str3;
    }

    /* JADX INFO: renamed from: f */
    public final void m10397f(C3409f c3409f) {
        ConcurrentHashMap concurrentHashMap;
        ReentrantLock reentrantLock = this.f19128e;
        reentrantLock.lock();
        try {
            c3409f.getClass();
            Iterator it = c3409f.f19085b.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                concurrentHashMap = this.f19131h;
                if (!zHasNext) {
                    break;
                } else {
                    concurrentHashMap.remove((String) it.next());
                }
            }
            for (Map.Entry entry : c3409f.f19084a.entrySet()) {
                concurrentHashMap.put((String) entry.getKey(), (AbstractC3421r) entry.getValue());
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10398g(String str) {
        m10403l();
        Object obj = this.f19131h.get(str);
        C3418o c3418o = obj instanceof C3418o ? (C3418o) obj : null;
        if (c3418o != null) {
            return c3418o.f19135a;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m10399h(AbstractC9529c abstractC9529c) {
        C3415l c3415l;
        if (abstractC9529c instanceof C3415l) {
            c3415l = (C3415l) abstractC9529c;
            int i11 = c3415l.f19106H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3415l.f19106H = i11 - Integer.MIN_VALUE;
            } else {
                c3415l = new C3415l(this, abstractC9529c);
            }
        } else {
            c3415l = new C3415l(this, abstractC9529c);
        }
        Object objM11846m = c3415l.f19108f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3415l.f19106H;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11846m);
            C3952j c3952j = this.f19127d.f27163d;
            c3415l.f19107e = this;
            c3415l.f19106H = 1;
            objM11846m = AbstractC4374e1.m11846m(c3952j, c3415l);
            if (objM11846m != enumC9174a) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM11846m);
            return unit;
        }
        this = c3415l.f19107e;
        AbstractC11267qe.m20542b(objM11846m);
        this.f19131h.clear();
        this.f19131h.putAll(((C3425v) objM11846m).f19146a);
        c3415l.f19107e = null;
        c3415l.f19106H = 2;
        return this.m10401j(c3415l) == enumC9174a ? enumC9174a : unit;
    }

    /* JADX INFO: renamed from: i */
    public final void m10400i(String str) {
        try {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null && mainLooper.getThread() == Thread.currentThread()) {
                AbstractC4012c.m11454f("SecurePreferencesStore", str + " is blocking on the main thread for " + this.f19125b + "; prefer warmUpAsync() / ensureLoadedSuspend() / editSuspend()", null);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.sec.spac.core.infra.storage.n] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.sec.spac.core.infra.storage.m, kotlin.coroutines.Continuation, su.c] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v8, types: [my.b] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: j */
    public final Object m10401j(AbstractC9529c abstractC9529c) throws Throwable {
        ?? c3416m;
        ?? r5;
        ?? r11;
        SharedPreferences sharedPreferences;
        ConcurrentHashMap concurrentHashMap;
        String str;
        String str2;
        SharedPreferences sharedPreferences2;
        ?? r1;
        LinkedHashMap linkedHashMap;
        AbstractC3421r c3418o;
        String str3;
        ?? r12;
        ?? r13;
        LinkedHashMap linkedHashMap2;
        SharedPreferences sharedPreferences3;
        ?? r14;
        ?? r15;
        C3417n c3417n = this;
        if (abstractC9529c instanceof C3416m) {
            C3416m c3416m2 = (C3416m) abstractC9529c;
            int i11 = c3416m2.f19114X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3416m2.f19114X = i11 - Integer.MIN_VALUE;
                c3416m = c3416m2;
            } else {
                c3416m = new C3416m(c3417n, abstractC9529c);
            }
        } else {
            c3416m = new C3416m(c3417n, abstractC9529c);
        }
        Object obj = c3416m.f19112M;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3416m.f19114X;
        String str4 = "SecurePreferencesStore";
        Unit unit = Unit.f28134a;
        try {
            try {
                try {
                    if (i12 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        Context context = c3417n.f19124a;
                        String str5 = c3417n.f19126c;
                        if (str5 != null && c3417n.f19133j.compareAndSet(false, true)) {
                            sharedPreferences = context.getSharedPreferences(str5, 0);
                            Map<String, ?> all = sharedPreferences.getAll();
                            if (!all.isEmpty()) {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                                while (true) {
                                    boolean zHasNext = it.hasNext();
                                    concurrentHashMap = c3417n.f19131h;
                                    if (!zHasNext) {
                                        break;
                                    }
                                    try {
                                        Map.Entry<String, ?> next = it.next();
                                        String key = next.getKey();
                                        Object value = next.getValue();
                                        if (!concurrentHashMap.containsKey(key)) {
                                            if (value instanceof String) {
                                                c3418o = new C3420q((String) value);
                                                str = str4;
                                            } else if (value instanceof Long) {
                                                str = str4;
                                                c3418o = new C3419p(((Number) value).longValue());
                                            } else {
                                                str = str4;
                                                if (value instanceof Integer) {
                                                    c3418o = new C3419p(((Number) value).intValue());
                                                } else {
                                                    c3418o = value instanceof Boolean ? new C3418o(((Boolean) value).booleanValue()) : null;
                                                }
                                            }
                                            if (c3418o != null) {
                                                try {
                                                    linkedHashMap3.put(key, c3418o);
                                                } catch (Exception e2) {
                                                    e = e2;
                                                }
                                            }
                                            str4 = str;
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        str = str4;
                                    }
                                    e = e2;
                                    r5 = str;
                                    r11 = str5;
                                    AbstractC4012c.m11454f(r5, "Failed to migrate legacy SharedPreferences " + r11, e);
                                    return unit;
                                }
                                str = str4;
                                if (linkedHashMap3.isEmpty()) {
                                    str2 = str;
                                    r15 = str5;
                                } else {
                                    ReentrantLock reentrantLock = c3417n.f19128e;
                                    reentrantLock.lock();
                                    try {
                                        try {
                                            concurrentHashMap.putAll(linkedHashMap3);
                                            reentrantLock.unlock();
                                            ?? r16 = c3417n.f19129f;
                                            c3416m.f19115e = c3417n;
                                            c3416m.f19116f = str5;
                                            c3416m.f19117s = sharedPreferences;
                                            c3416m.f19110H = linkedHashMap3;
                                            c3416m.f19111L = r16;
                                            c3416m.f19114X = 1;
                                            if (r16.mo14314a(c3416m) != obj2) {
                                                sharedPreferences2 = sharedPreferences;
                                                r1 = r16;
                                                linkedHashMap = linkedHashMap3;
                                                r12 = c3417n;
                                                str3 = str5;
                                            }
                                            return obj2;
                                        } catch (Throwable th2) {
                                            reentrantLock.unlock();
                                            throw th2;
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        r5 = obj2;
                                        r11 = str5;
                                    }
                                }
                                sharedPreferences.edit().clear().apply();
                                AbstractC4012c.m11453e(str2, "Cleared legacy SharedPreferences " + r15 + " after migration");
                                return unit;
                            }
                        }
                        return unit;
                    }
                    if (i12 != 1) {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Mutex mutex = (Mutex) c3416m.f19110H;
                        linkedHashMap2 = (LinkedHashMap) c3416m.f19117s;
                        sharedPreferences3 = (SharedPreferences) c3416m.f19116f;
                        String str6 = (String) c3416m.f19115e;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            str = "SecurePreferencesStore";
                            c3416m = str6;
                            r13 = mutex;
                            try {
                                r13.mo14315d(null);
                                str2 = str;
                                AbstractC4012c.m11453e(str2, "Migrated " + linkedHashMap2.size() + " legacy preference(s) from " + c3416m);
                                r15 = c3416m;
                                sharedPreferences = sharedPreferences3;
                                sharedPreferences.edit().clear().apply();
                                AbstractC4012c.m11453e(str2, "Cleared legacy SharedPreferences " + r15 + " after migration");
                                return unit;
                            } catch (Exception e13) {
                                e = e13;
                                obj2 = str;
                                r11 = c3416m;
                                r5 = obj2;
                                AbstractC4012c.m11454f(r5, "Failed to migrate legacy SharedPreferences " + r11, e);
                                return unit;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r14 = mutex;
                            r14.mo14315d(null);
                            throw th;
                        }
                    }
                    C7414b c7414b = c3416m.f19111L;
                    linkedHashMap = (LinkedHashMap) c3416m.f19110H;
                    sharedPreferences2 = (SharedPreferences) c3416m.f19117s;
                    String str7 = (String) c3416m.f19116f;
                    C3417n c3417n2 = (C3417n) c3416m.f19115e;
                    AbstractC11267qe.m20542b(obj);
                    r1 = c7414b;
                    str = "SecurePreferencesStore";
                    r12 = c3417n2;
                    str3 = str7;
                    c3416m.f19115e = str3;
                    c3416m.f19116f = sharedPreferences2;
                    c3416m.f19117s = linkedHashMap;
                    c3416m.f19110H = r1;
                    c3416m.f19111L = null;
                    c3416m.f19114X = 2;
                    if (r12.m10402k(c3416m) != obj2) {
                        r13 = r1;
                        linkedHashMap2 = linkedHashMap;
                        sharedPreferences3 = sharedPreferences2;
                        c3416m = str3;
                        r13.mo14315d(null);
                        str2 = str;
                        AbstractC4012c.m11453e(str2, "Migrated " + linkedHashMap2.size() + " legacy preference(s) from " + c3416m);
                        r15 = c3416m;
                        sharedPreferences = sharedPreferences3;
                        sharedPreferences.edit().clear().apply();
                        AbstractC4012c.m11453e(str2, "Cleared legacy SharedPreferences " + r15 + " after migration");
                        return unit;
                    }
                    return obj2;
                } catch (Throwable th4) {
                    th = th4;
                    r14 = r1;
                    r14.mo14315d(null);
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                r5 = "SecurePreferencesStore";
            }
        } catch (Exception e15) {
            e = e15;
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m10402k(AbstractC9529c abstractC9529c) {
        ReentrantLock reentrantLock = this.f19128e;
        reentrantLock.lock();
        try {
            HashMap map = new HashMap(this.f19131h);
            reentrantLock.unlock();
            Object objMo13861a = this.f19127d.mo13861a(new C3634d(map, null, 2), abstractC9529c);
            return objMo13861a == EnumC9174a.COROUTINE_SUSPENDED ? objMo13861a : Unit.f28134a;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m10403l() {
        if (this.f19134k) {
            return;
        }
        m10400i("ensureLoaded");
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C3413j(this, null, 0));
    }
}
