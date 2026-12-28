package p593yq;

import androidx.room.C0637e1;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import ls.C6840g;
import my.C7414b;
import np.C7586e0;
import np.C7608l1;
import np.C7629w;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p021ay.C0919r;
import p099dq.AbstractC4012c;
import p203hy.C5518c;
import p233j4.C6054f;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p334o2.C7783n;
import p359ow.C8055d;
import p359ow.C8056e;
import p376pp.AbstractC8244c;
import p376pp.C8242a;
import p428rp.InterfaceC8966a;
import p428rp.InterfaceC8967b;
import p428rp.InterfaceC8968c;
import p434ry.C9275a1;
import p522w9.AbstractC11267qe;
import p559xq.C12077q;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C12846z {

    /* JADX INFO: renamed from: h */
    public static C12833m f47546h;

    /* JADX INFO: renamed from: a */
    public static final C12846z f47539a = new C12846z();

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f47540b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f47541c = new AtomicReference(null);

    /* JADX INFO: renamed from: d */
    public static final AtomicBoolean f47542d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public static final AtomicReference f47543e = new AtomicReference(null);

    /* JADX INFO: renamed from: f */
    public static final Object f47544f = new Object();

    /* JADX INFO: renamed from: g */
    public static final C7414b f47545g = new C7414b();

    /* JADX INFO: renamed from: i */
    public static final AtomicReference f47547i = new AtomicReference(null);

    /* JADX INFO: renamed from: a */
    public static Object m22334a(CoroutineScope coroutineScope, AbstractC9529c abstractC9529c) throws Throwable {
        C12832l c12832l = C12832l.f47463a;
        boolean zM22315h = C12832l.m22315h();
        Unit unit = Unit.f28134a;
        if (!zM22315h) {
            AbstractC4012c.m11453e("SpacSdkBootstrapper", "Network unavailable during init; skipping proactive credential refresh check.");
            return unit;
        }
        Continuation continuation = null;
        C6054f c6054f = new C6054f(1, null, 7);
        if (coroutineScope != null) {
            AbstractC0878d0.m2345C(coroutineScope, null, null, new C0637e1(c6054f, continuation, 12), 3);
            return unit;
        }
        Object objInvoke = c6054f.invoke(abstractC9529c);
        return objInvoke == EnumC9174a.COROUTINE_SUSPENDED ? objInvoke : unit;
    }

    /* JADX INFO: renamed from: g */
    public static void m22335g() throws NoSuchAlgorithmException {
        C12832l c12832l = C12832l.f47463a;
        String strM22327w = C12832l.m22327w();
        if (!C12832l.f47465c.get()) {
            throw new IllegalStateException("SpacRuntime must be initialized before reading the persisted policy/auth config fingerprint");
        }
        C12077q c12077q = C12832l.f47468f;
        if (c12077q == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        if (AbstractC6405j.m14274b(c12077q.f45976b.m10396e("policy_auth_config_fingerprint", null), strM22327w)) {
            return;
        }
        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Persisted policy/auth config fingerprint missing or changed; will clear local policy and tokens before re-initializing.");
        f47542d.set(true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (r4.m16150f(false, true, r0) == r5) goto L23;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22336b(AbstractC9529c abstractC9529c) {
        C12834n c12834n;
        if (abstractC9529c instanceof C12834n) {
            c12834n = (C12834n) abstractC9529c;
            int i11 = c12834n.f47493s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12834n.f47493s = i11 - Integer.MIN_VALUE;
            } else {
                c12834n = new C12834n(this, abstractC9529c);
            }
        } else {
            c12834n = new C12834n(this, abstractC9529c);
        }
        Object objM16149e = c12834n.f47491e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12834n.f47493s;
        if (i12 != 0) {
            if (i12 == 1) {
                AbstractC11267qe.m20542b(objM16149e);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM16149e);
            }
            return Unit.f28134a;
        }
        AbstractC11267qe.m20542b(objM16149e);
        C12832l c12832l = C12832l.f47463a;
        C8055d c8055dM22328x = C12832l.m22328x();
        c12834n.f47493s = 1;
        objM16149e = ((C7629w) ((InterfaceC8966a) c8055dM22328x.f34114a)).m16149e(true, c12834n);
        if (objM16149e != enumC9174a) {
        }
        return enumC9174a;
        if (!((Boolean) objM16149e).booleanValue()) {
            throw new C8242a("SAK authentication failed", null, 6);
        }
        C12832l c12832l2 = C12832l.f47463a;
        C8055d c8055dM22328x2 = C12832l.m22328x();
        c12834n.f47493s = 2;
        C7629w c7629w = (C7629w) ((InterfaceC8966a) c8055dM22328x2.f34114a);
        c7629w.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m22337c(CoroutineScope coroutineScope, AbstractC9529c abstractC9529c) {
        C12837q c12837q;
        if (abstractC9529c instanceof C12837q) {
            c12837q = (C12837q) abstractC9529c;
            int i11 = c12837q.f47501L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12837q.f47501L = i11 - Integer.MIN_VALUE;
            } else {
                c12837q = new C12837q(this, abstractC9529c);
            }
        } else {
            c12837q = new C12837q(this, abstractC9529c);
        }
        Object objM16156l = c12837q.f47504s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12837q.f47501L;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16156l);
            C12832l c12832l = C12832l.f47463a;
            C8055d c8055dM22328x = C12832l.m22328x();
            c12837q.f47502e = this;
            c12837q.f47503f = coroutineScope;
            c12837q.f47501L = 1;
            objM16156l = ((C7629w) ((InterfaceC8966a) c8055dM22328x.f34114a)).m16156l(c12837q);
            if (objM16156l != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                AbstractC11267qe.m20542b(objM16156l);
                return unit;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM16156l);
            return unit;
        }
        coroutineScope = c12837q.f47503f;
        this = c12837q.f47502e;
        AbstractC11267qe.m20542b(objM16156l);
        if (!((Boolean) objM16156l).booleanValue()) {
            c12837q.f47502e = null;
            c12837q.f47503f = null;
            c12837q.f47501L = 3;
            if (this.m22336b(c12837q) == enumC9174a) {
                return enumC9174a;
            }
            return unit;
        }
        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Valid LTT session found; checking proactive renewal for LTT and FPT.");
        c12837q.f47502e = null;
        c12837q.f47503f = null;
        c12837q.f47501L = 2;
        this.getClass();
        if (m22334a(coroutineScope, c12837q) == enumC9174a) {
            return enumC9174a;
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m22338d(AbstractC9529c abstractC9529c) {
        C12835o c12835o;
        C12833m c12833m;
        if (abstractC9529c instanceof C12835o) {
            c12835o = (C12835o) abstractC9529c;
            int i11 = c12835o.f47496s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12835o.f47496s = i11 - Integer.MIN_VALUE;
            } else {
                c12835o = new C12835o(this, abstractC9529c);
            }
        } else {
            c12835o = new C12835o(this, abstractC9529c);
        }
        Object obj = c12835o.f47494e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12835o.f47496s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            synchronized (f47544f) {
                c12833m = f47546h;
                f47546h = null;
            }
            if (c12833m == null) {
                return Unit.f28134a;
            }
            C0915p1 c0915p1 = c12833m.f47490b;
            c12835o.f47496s = 1;
            if (AbstractC0878d0.m2370l(c0915p1, c12835o) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Cancelled policy refresh for previous configuration.");
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[Catch: all -> 0x00f1, TryCatch #0 {, blocks: (B:47:0x00d4, B:49:0x00d8, B:51:0x00e0, B:53:0x00e8, B:58:0x00f3), top: B:74:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3 A[Catch: all -> 0x00f1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:47:0x00d4, B:49:0x00d8, B:51:0x00e0, B:53:0x00e8, B:58:0x00f3), top: B:74:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        if (r7.m22342i(r0) == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b8, code lost:
    
        if (r8.m22341h(r7, r0) == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0120, code lost:
    
        if (r8.m22342i(r0) == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0149, code lost:
    
        if (r7.m22341h(null, r0) == r1) goto L70;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22339e(CoroutineScope coroutineScope, AbstractC9529c abstractC9529c) throws NoSuchAlgorithmException {
        C12838r c12838r;
        C12846z c12846z;
        CoroutineScope coroutineScope2;
        AbstractC8244c e2;
        C12846z c12846z2;
        String strM22327w;
        C12833m c12833m;
        if (abstractC9529c instanceof C12838r) {
            c12838r = (C12838r) abstractC9529c;
            int i11 = c12838r.f47506L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12838r.f47506L = i11 - Integer.MIN_VALUE;
            } else {
                c12838r = new C12838r(this, abstractC9529c);
            }
        } else {
            c12838r = new C12838r(this, abstractC9529c);
        }
        Object objM16115k = c12838r.f47509s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        Continuation continuation = null;
        switch (c12838r.f47506L) {
            case 0:
                AbstractC11267qe.m20542b(objM16115k);
                C12832l c12832l = C12832l.f47463a;
                C8056e c8056eM22329y = C12832l.m22329y();
                c12838r.f47507e = this;
                c12838r.f47508f = coroutineScope;
                c12838r.f47506L = 1;
                objM16115k = ((C7586e0) ((InterfaceC8967b) c8056eM22329y.f34116b)).m16115k(c12838r);
                if (objM16115k != enumC9174a) {
                    if (((Boolean) objM16115k).booleanValue()) {
                        c12838r.f47507e = null;
                        c12838r.f47508f = null;
                        c12838r.f47506L = 2;
                    } else {
                        C12832l c12832l2 = C12832l.f47463a;
                        c12838r.f47507e = this;
                        c12838r.f47508f = coroutineScope;
                        c12838r.f47506L = 3;
                        objM16115k = c12832l2.m22333v(c12838r);
                        if (objM16115k != enumC9174a) {
                            CoroutineScope coroutineScope3 = coroutineScope;
                            c12846z = this;
                            coroutineScope2 = coroutineScope3;
                            if (!((Boolean) objM16115k).booleanValue()) {
                                AbstractC4012c.m11453e("SpacSdkBootstrapper", "Local policy older than refresh interval (or missing fetch time); attempting background refresh (stale-if-error).");
                                if (coroutineScope2 != null) {
                                    c12846z.getClass();
                                    C12832l c12832l3 = C12832l.f47463a;
                                    strM22327w = C12832l.m22327w();
                                    synchronized (f47544f) {
                                        c12833m = f47546h;
                                        if (c12833m == null && c12833m.f47490b.mo2415a() && AbstractC6405j.m14274b(c12833m.f47489a, strM22327w)) {
                                            AbstractC4012c.m11451c("SpacSdkBootstrapper", "Policy refresh already in progress for current configuration.");
                                        } else {
                                            C6415t c6415t = new C6415t();
                                            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(coroutineScope2, null, CoroutineStart.LAZY, new C0637e1(c6415t, continuation, 14), 1);
                                            C12833m c12833m2 = new C12833m(strM22327w, c0915p1M2345C);
                                            c6415t.f28155a = c12833m2;
                                            f47546h = c12833m2;
                                            c0915p1M2345C.start();
                                        }
                                    }
                                    break;
                                } else {
                                    try {
                                        c12838r.f47507e = c12846z;
                                        c12838r.f47508f = null;
                                        c12838r.f47506L = 5;
                                    } catch (AbstractC8244c e11) {
                                        C12846z c12846z3 = c12846z;
                                        e2 = e11;
                                        c12846z2 = c12846z3;
                                        AbstractC4012c.m11454f("SpacSdkBootstrapper", "Foreground policy refresh failed; continuing with restored local policy: " + e2.getMessage(), e2);
                                        c12838r.f47507e = null;
                                        c12838r.f47508f = null;
                                        c12838r.f47506L = 6;
                                    }
                                    break;
                                }
                                return Unit.f28134a;
                            }
                            AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy restored from local storage; within refresh interval; skipping network fetch.");
                            c12838r.f47507e = null;
                            c12838r.f47508f = null;
                            c12838r.f47506L = 4;
                        }
                    }
                    break;
                }
                return enumC9174a;
            case 1:
                coroutineScope = c12838r.f47508f;
                this = c12838r.f47507e;
                AbstractC11267qe.m20542b(objM16115k);
                if (((Boolean) objM16115k).booleanValue()) {
                    C12832l c12832l4 = C12832l.f47463a;
                    c12838r.f47507e = this;
                    c12838r.f47508f = coroutineScope;
                    c12838r.f47506L = 3;
                    objM16115k = c12832l4.m22333v(c12838r);
                    if (objM16115k != enumC9174a) {
                        CoroutineScope coroutineScope4 = coroutineScope;
                        c12846z = this;
                        coroutineScope2 = coroutineScope4;
                        if (!((Boolean) objM16115k).booleanValue()) {
                            AbstractC4012c.m11453e("SpacSdkBootstrapper", "Local policy older than refresh interval (or missing fetch time); attempting background refresh (stale-if-error).");
                            if (coroutineScope2 != null) {
                                c12846z.getClass();
                                C12832l c12832l5 = C12832l.f47463a;
                                strM22327w = C12832l.m22327w();
                                synchronized (f47544f) {
                                    c12833m = f47546h;
                                    if (c12833m == null) {
                                        C6415t c6415t2 = new C6415t();
                                        C0915p1 c0915p1M2345C2 = AbstractC0878d0.m2345C(coroutineScope2, null, CoroutineStart.LAZY, new C0637e1(c6415t2, continuation, 14), 1);
                                        C12833m c12833m3 = new C12833m(strM22327w, c0915p1M2345C2);
                                        c6415t2.f28155a = c12833m3;
                                        f47546h = c12833m3;
                                        c0915p1M2345C2.start();
                                    } else {
                                        C6415t c6415t3 = new C6415t();
                                        C0915p1 c0915p1M2345C3 = AbstractC0878d0.m2345C(coroutineScope2, null, CoroutineStart.LAZY, new C0637e1(c6415t3, continuation, 14), 1);
                                        C12833m c12833m4 = new C12833m(strM22327w, c0915p1M2345C3);
                                        c6415t3.f28155a = c12833m4;
                                        f47546h = c12833m4;
                                        c0915p1M2345C3.start();
                                    }
                                    break;
                                }
                            } else {
                                c12838r.f47507e = c12846z;
                                c12838r.f47508f = null;
                                c12838r.f47506L = 5;
                                break;
                            }
                            return Unit.f28134a;
                        }
                        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy restored from local storage; within refresh interval; skipping network fetch.");
                        c12838r.f47507e = null;
                        c12838r.f47508f = null;
                        c12838r.f47506L = 4;
                    }
                    break;
                } else {
                    c12838r.f47507e = null;
                    c12838r.f47508f = null;
                    c12838r.f47506L = 2;
                    break;
                }
                return enumC9174a;
            case 2:
                AbstractC11267qe.m20542b(objM16115k);
                return Unit.f28134a;
            case 3:
                coroutineScope2 = c12838r.f47508f;
                c12846z = c12838r.f47507e;
                AbstractC11267qe.m20542b(objM16115k);
                if (!((Boolean) objM16115k).booleanValue()) {
                    AbstractC4012c.m11453e("SpacSdkBootstrapper", "Local policy older than refresh interval (or missing fetch time); attempting background refresh (stale-if-error).");
                    if (coroutineScope2 != null) {
                        c12846z.getClass();
                        C12832l c12832l6 = C12832l.f47463a;
                        strM22327w = C12832l.m22327w();
                        synchronized (f47544f) {
                            c12833m = f47546h;
                            if (c12833m == null) {
                                C6415t c6415t4 = new C6415t();
                                C0915p1 c0915p1M2345C4 = AbstractC0878d0.m2345C(coroutineScope2, null, CoroutineStart.LAZY, new C0637e1(c6415t4, continuation, 14), 1);
                                C12833m c12833m5 = new C12833m(strM22327w, c0915p1M2345C4);
                                c6415t4.f28155a = c12833m5;
                                f47546h = c12833m5;
                                c0915p1M2345C4.start();
                            } else {
                                C6415t c6415t5 = new C6415t();
                                C0915p1 c0915p1M2345C5 = AbstractC0878d0.m2345C(coroutineScope2, null, CoroutineStart.LAZY, new C0637e1(c6415t5, continuation, 14), 1);
                                C12833m c12833m6 = new C12833m(strM22327w, c0915p1M2345C5);
                                c6415t5.f28155a = c12833m6;
                                f47546h = c12833m6;
                                c0915p1M2345C5.start();
                            }
                            break;
                        }
                    } else {
                        c12838r.f47507e = c12846z;
                        c12838r.f47508f = null;
                        c12838r.f47506L = 5;
                        break;
                    }
                    return Unit.f28134a;
                }
                AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy restored from local storage; within refresh interval; skipping network fetch.");
                c12838r.f47507e = null;
                c12838r.f47508f = null;
                c12838r.f47506L = 4;
                break;
                return enumC9174a;
            case 4:
                AbstractC11267qe.m20542b(objM16115k);
                return Unit.f28134a;
            case 5:
                c12846z2 = c12838r.f47507e;
                try {
                    AbstractC11267qe.m20542b(objM16115k);
                    break;
                } catch (AbstractC8244c e12) {
                    e2 = e12;
                    AbstractC4012c.m11454f("SpacSdkBootstrapper", "Foreground policy refresh failed; continuing with restored local policy: " + e2.getMessage(), e2);
                    c12838r.f47507e = null;
                    c12838r.f47508f = null;
                    c12838r.f47506L = 6;
                    break;
                }
                return Unit.f28134a;
            case 6:
                AbstractC11267qe.m20542b(objM16115k);
                return Unit.f28134a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m22340f(AbstractC9529c abstractC9529c) {
        C12836p c12836p;
        if (abstractC9529c instanceof C12836p) {
            c12836p = (C12836p) abstractC9529c;
            int i11 = c12836p.f47499s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12836p.f47499s = i11 - Integer.MIN_VALUE;
            } else {
                c12836p = new C12836p(this, abstractC9529c);
            }
        } else {
            c12836p = new C12836p(this, abstractC9529c);
        }
        Object obj = c12836p.f47497e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12836p.f47499s;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            Job job = (Job) f47547i.getAndSet(null);
            if (job == null) {
                return unit;
            }
            c12836p.f47499s = 1;
            if (AbstractC0878d0.m2370l(job, c12836p) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Cancelled TUF refresh for previous configuration.");
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007a A[PHI: r13
      0x007a: PHI (r13v2 kotlinx.coroutines.CoroutineScope) = (r13v1 kotlinx.coroutines.CoroutineScope), (r13v4 kotlinx.coroutines.CoroutineScope) binds: [B:31:0x0076, B:59:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
    
        if (r12 == r14) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f4, code lost:
    
        if (r12 == r14) goto L57;
     */
    /* JADX WARN: Path cross not found for [B:35:0x0084, B:40:0x0095], limit reached: 60 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00f4 -> B:58:0x00f7). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22341h(CoroutineScope coroutineScope, AbstractC9529c abstractC9529c) {
        C12839s c12839s;
        AtomicReference atomicReference;
        Job job;
        CoroutineScope coroutineScopeM2361c;
        C0915p1 c0915p1M2345C;
        Job job2;
        C7783n c7783n;
        if (abstractC9529c instanceof C12839s) {
            c12839s = (C12839s) abstractC9529c;
            int i11 = c12839s.f47510H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12839s.f47510H = i11 - Integer.MIN_VALUE;
            } else {
                c12839s = new C12839s(this, abstractC9529c);
            }
        } else {
            c12839s = new C12839s(this, abstractC9529c);
        }
        Object objM16125i = c12839s.f47512f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12839s.f47510H;
        Unit unit = Unit.f28134a;
        if (i12 != 0) {
            if (i12 == 1) {
                coroutineScope = c12839s.f47511e;
                AbstractC11267qe.m20542b(objM16125i);
            } else {
                if (i12 == 2) {
                    AbstractC11267qe.m20542b(objM16125i);
                    return unit;
                }
                if (i12 == 3) {
                    AbstractC11267qe.m20542b(objM16125i);
                    return unit;
                }
                if (i12 == 4) {
                    AbstractC11267qe.m20542b(objM16125i);
                    return unit;
                }
                if (i12 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = c12839s.f47511e;
                AbstractC11267qe.m20542b(objM16125i);
            }
            if (!((Boolean) objM16125i).booleanValue()) {
                atomicReference = f47547i;
                job = (Job) atomicReference.get();
                if (job == null && job.mo2415a()) {
                    c12839s.f47511e = null;
                    c12839s.f47510H = 2;
                    if (job.mo2426l(c12839s) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (coroutineScope == null) {
                        C6237f c6237f = AbstractC0899k0.f3948a;
                        coroutineScopeM2361c = AbstractC0878d0.m2361c(ExecutorC6236e.f27668c);
                    } else {
                        coroutineScopeM2361c = coroutineScope;
                    }
                    c0915p1M2345C = AbstractC0878d0.m2345C(coroutineScopeM2361c, null, CoroutineStart.LAZY, new C6840g(2, null, 2), 1);
                    if (atomicReference.compareAndSet(null, c0915p1M2345C)) {
                        c0915p1M2345C.mo2419e(null);
                        job2 = (Job) atomicReference.get();
                        if (job2 != null) {
                            c12839s.f47511e = null;
                            c12839s.f47510H = 4;
                            if (job2.mo2426l(c12839s) == enumC9174a) {
                            }
                        } else {
                            C12832l c12832l = C12832l.f47463a;
                            c7783n = C12832l.f47486x;
                            if (c7783n != null) {
                                AbstractC6405j.m14283k("tufUpdateApi");
                                throw null;
                            }
                            c12839s.f47511e = coroutineScope;
                            c12839s.f47510H = 5;
                            objM16125i = ((C7608l1) ((InterfaceC8968c) c7783n.f32546a)).m16125i(c12839s);
                        }
                        return enumC9174a;
                    }
                    c0915p1M2345C.mo2405J(new C9275a1(10, c0915p1M2345C));
                    c0915p1M2345C.start();
                    c12839s.f47511e = null;
                    c12839s.f47510H = 3;
                    if (c0915p1M2345C.mo2426l(c12839s) == enumC9174a) {
                        return enumC9174a;
                    }
                }
            }
            return unit;
        }
        AbstractC11267qe.m20542b(objM16125i);
        C12832l c12832l2 = C12832l.f47463a;
        C7783n c7783n2 = C12832l.f47486x;
        if (c7783n2 == null) {
            AbstractC6405j.m14283k("tufUpdateApi");
            throw null;
        }
        c12839s.f47511e = coroutineScope;
        c12839s.f47510H = 1;
        objM16125i = ((C7608l1) ((InterfaceC8968c) c7783n2.f32546a)).m16125i(c12839s);
        if (!((Boolean) objM16125i).booleanValue()) {
            atomicReference = f47547i;
            job = (Job) atomicReference.get();
            if (job == null) {
            }
            if (coroutineScope == null) {
                C6237f c6237f2 = AbstractC0899k0.f3948a;
                coroutineScopeM2361c = AbstractC0878d0.m2361c(ExecutorC6236e.f27668c);
            } else {
                coroutineScopeM2361c = coroutineScope;
            }
            c0915p1M2345C = AbstractC0878d0.m2345C(coroutineScopeM2361c, null, CoroutineStart.LAZY, new C6840g(2, null, 2), 1);
            if (atomicReference.compareAndSet(null, c0915p1M2345C)) {
                c0915p1M2345C.mo2419e(null);
                job2 = (Job) atomicReference.get();
                if (job2 != null) {
                    c12839s.f47511e = null;
                    c12839s.f47510H = 4;
                    if (job2.mo2426l(c12839s) == enumC9174a) {
                    }
                } else {
                    C12832l c12832l3 = C12832l.f47463a;
                    c7783n = C12832l.f47486x;
                    if (c7783n != null) {
                        AbstractC6405j.m14283k("tufUpdateApi");
                        throw null;
                    }
                    c12839s.f47511e = coroutineScope;
                    c12839s.f47510H = 5;
                    objM16125i = ((C7608l1) ((InterfaceC8968c) c7783n.f32546a)).m16125i(c12839s);
                }
                return enumC9174a;
            }
            c0915p1M2345C.mo2405J(new C9275a1(10, c0915p1M2345C));
            c0915p1M2345C.start();
            c12839s.f47511e = null;
            c12839s.f47510H = 3;
            if (c0915p1M2345C.mo2426l(c12839s) == enumC9174a) {
                return enumC9174a;
            }
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m22342i(AbstractC9529c abstractC9529c) throws Throwable {
        C12840t c12840t;
        if (abstractC9529c instanceof C12840t) {
            c12840t = (C12840t) abstractC9529c;
            int i11 = c12840t.f47516s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12840t.f47516s = i11 - Integer.MIN_VALUE;
            } else {
                c12840t = new C12840t(this, abstractC9529c);
            }
        } else {
            c12840t = new C12840t(this, abstractC9529c);
        }
        Object obj = c12840t.f47514e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12840t.f47516s;
        Unit unit = Unit.f28134a;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                C12832l c12832l = C12832l.f47463a;
                C8056e c8056eM22329y = C12832l.m22329y();
                c12840t.f47516s = 1;
                Object objM16113e = ((C7586e0) ((InterfaceC8967b) c8056eM22329y.f34116b)).m16113e(c12840t);
                if (objM16113e != enumC9174a) {
                    objM16113e = unit;
                }
                if (objM16113e == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            AbstractC4012c.m11453e("SpacSdkBootstrapper", "Fetch Policy Success");
            return unit;
        } catch (AbstractC8244c e2) {
            AbstractC4012c.m11452d("SpacSdkBootstrapper", "Fetch Policy Failed: " + e2.getMessage(), e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:19:0x004a, B:68:0x0135, B:14:0x003e, B:65:0x0124, B:57:0x00fd, B:59:0x0106, B:62:0x0114), top: B:72:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    /* JADX WARN: Code duplicated, block: B:62:0x0114 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:19:0x004a, B:68:0x0135, B:14:0x003e, B:65:0x0124, B:57:0x00fd, B:59:0x0106, B:62:0x0114), top: B:72:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x0124 A[Catch: Exception -> 0x0043, PHI: r2 r10 r11
      0x0124: PHI (r2v4 ??) = (r2v7 ??), (r2v8 ??) binds: [B:63:0x0121, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r10v21 ay.r) = (r10v33 ay.r), (r10v34 ay.r) binds: [B:63:0x0121, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r11v19 kotlinx.coroutines.CoroutineScope) = (r11v24 kotlinx.coroutines.CoroutineScope), (r11v25 kotlinx.coroutines.CoroutineScope) binds: [B:63:0x0121, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0043, blocks: (B:19:0x004a, B:68:0x0135, B:14:0x003e, B:65:0x0124, B:57:0x00fd, B:59:0x0106, B:62:0x0114), top: B:72:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:0: B:41:0x00be->B:77:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e1, code lost:
    
        if (r12 == r1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0132, code lost:
    
        if (r2.m22337c(r11, r0) == r1) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, yq.z] */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlinx.coroutines.CompletableDeferred] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, yq.z] */
    /* JADX WARN: Type inference failed for: r10v23, types: [kotlinx.coroutines.CompletableDeferred] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, yq.z] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v5, types: [yq.z] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, yq.z] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [yq.z] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00e1 -> B:22:0x0058). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22343j(C5518c c5518c, AbstractC9529c abstractC9529c) throws Exception {
        C12841u c12841u;
        CoroutineScope coroutineScope;
        ?? r11;
        ?? r5;
        ?? r12;
        CoroutineScope coroutineScope2;
        ?? r13;
        CoroutineScope coroutineScope3;
        CoroutineScope coroutineScope4;
        CompletableDeferred completableDeferred;
        C0919r c0919rM2360b;
        Object objM22339e;
        ?? r14;
        CoroutineScope coroutineScope5;
        CoroutineScope coroutineScope6;
        C0919r c0919r;
        ?? r15;
        CompletableDeferred completableDeferred2;
        if (abstractC9529c instanceof C12841u) {
            c12841u = (C12841u) abstractC9529c;
            int i11 = c12841u.f47519M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12841u.f47519M = i11 - Integer.MIN_VALUE;
            } else {
                c12841u = new C12841u(this, abstractC9529c);
            }
        } else {
            c12841u = new C12841u(this, abstractC9529c);
        }
        Object obj = c12841u.f47517H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12841u.f47519M;
        AtomicReference atomicReference = f47543e;
        Unit unit = Unit.f28134a;
        AtomicBoolean atomicBoolean = f47540b;
        try {
            switch (i12) {
                case 0:
                    AbstractC11267qe.m20542b(obj);
                    c12841u.f47520e = this;
                    c12841u.f47521f = c5518c;
                    c12841u.f47519M = 1;
                    Object objM22346m = m22346m(c12841u);
                    this = this;
                    coroutineScope = c5518c;
                    if (objM22346m != enumC9174a) {
                        if (atomicBoolean.get()) {
                            r11.getClass();
                            m22335g();
                            r5 = r11;
                            coroutineScope4 = coroutineScope;
                            while (true) {
                                completableDeferred = (CompletableDeferred) atomicReference.get();
                                if (completableDeferred != null) {
                                    c12841u.f47520e = r5;
                                    c12841u.f47521f = coroutineScope4;
                                    c12841u.f47519M = 4;
                                    if (completableDeferred.mo2387x(c12841u) != enumC9174a) {
                                        coroutineScope3 = coroutineScope4;
                                        r13 = r5;
                                        c12841u.f47520e = r13;
                                        c12841u.f47521f = coroutineScope3;
                                        c12841u.f47519M = 5;
                                        Object objM22346m2 = r13.m22346m(c12841u);
                                        coroutineScope5 = coroutineScope3;
                                        r14 = r13;
                                    }
                                    break;
                                } else {
                                    c0919rM2360b = AbstractC0878d0.m2360b();
                                    if (atomicReference.compareAndSet(null, c0919rM2360b)) {
                                        if (f47542d.getAndSet(false)) {
                                            c12841u.f47520e = c0919rM2360b;
                                            c12841u.f47521f = null;
                                            c12841u.f47519M = 6;
                                            this = c0919rM2360b;
                                            if (r5.m22347n(c12841u) == enumC9174a) {
                                            }
                                            C12832l c12832l = C12832l.f47463a;
                                            String strM22327w = C12832l.m22327w();
                                            f47541c.set(strM22327w);
                                            C12832l.m22326s(strM22327w);
                                            atomicBoolean.set(true);
                                            this.m14306M(unit);
                                            AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy/auth initialization succeeded.");
                                            return unit;
                                        }
                                        c12841u.f47520e = r5;
                                        c12841u.f47521f = coroutineScope4;
                                        c12841u.f47522s = c0919rM2360b;
                                        c12841u.f47519M = 7;
                                        objM22339e = r5.m22339e(coroutineScope4, c12841u);
                                        r15 = r5;
                                        c0919r = c0919rM2360b;
                                        coroutineScope6 = coroutineScope4;
                                        if (objM22339e != enumC9174a) {
                                            c12841u.f47520e = c0919r;
                                            c12841u.f47521f = null;
                                            c12841u.f47522s = null;
                                            c12841u.f47519M = 8;
                                            this = c0919r;
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            c12841u.f47520e = r11;
                            c12841u.f47521f = coroutineScope;
                            c12841u.f47519M = 2;
                            if (r11.m22341h(coroutineScope, c12841u) != enumC9174a) {
                                CoroutineScope coroutineScope7 = coroutineScope;
                                r12 = r11;
                                coroutineScope2 = coroutineScope7;
                                c12841u.f47520e = null;
                                c12841u.f47521f = null;
                                c12841u.f47519M = 3;
                                if (r12.m22345l(coroutineScope2, c12841u) == enumC9174a) {
                                    return unit;
                                }
                            }
                        }
                    }
                    return enumC9174a;
                case 1:
                    CoroutineScope coroutineScope8 = c12841u.f47521f;
                    C12846z c12846z = (C12846z) c12841u.f47520e;
                    AbstractC11267qe.m20542b(obj);
                    r11 = c12846z;
                    coroutineScope = coroutineScope8;
                    if (atomicBoolean.get()) {
                        r11.getClass();
                        m22335g();
                        r5 = r11;
                        coroutineScope4 = coroutineScope;
                        while (true) {
                            completableDeferred = (CompletableDeferred) atomicReference.get();
                            if (completableDeferred != null) {
                                c12841u.f47520e = r5;
                                c12841u.f47521f = coroutineScope4;
                                c12841u.f47519M = 4;
                                if (completableDeferred.mo2387x(c12841u) != enumC9174a) {
                                    coroutineScope3 = coroutineScope4;
                                    r13 = r5;
                                    c12841u.f47520e = r13;
                                    c12841u.f47521f = coroutineScope3;
                                    c12841u.f47519M = 5;
                                    Object objM22346m3 = r13.m22346m(c12841u);
                                    coroutineScope5 = coroutineScope3;
                                    r14 = r13;
                                }
                                break;
                            } else {
                                c0919rM2360b = AbstractC0878d0.m2360b();
                                if (atomicReference.compareAndSet(null, c0919rM2360b)) {
                                    if (f47542d.getAndSet(false)) {
                                        c12841u.f47520e = c0919rM2360b;
                                        c12841u.f47521f = null;
                                        c12841u.f47519M = 6;
                                        this = c0919rM2360b;
                                        if (r5.m22347n(c12841u) == enumC9174a) {
                                        }
                                        C12832l c12832l2 = C12832l.f47463a;
                                        String strM22327w2 = C12832l.m22327w();
                                        f47541c.set(strM22327w2);
                                        C12832l.m22326s(strM22327w2);
                                        atomicBoolean.set(true);
                                        this.m14306M(unit);
                                        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy/auth initialization succeeded.");
                                        return unit;
                                    }
                                    c12841u.f47520e = r5;
                                    c12841u.f47521f = coroutineScope4;
                                    c12841u.f47522s = c0919rM2360b;
                                    c12841u.f47519M = 7;
                                    objM22339e = r5.m22339e(coroutineScope4, c12841u);
                                    r15 = r5;
                                    c0919r = c0919rM2360b;
                                    coroutineScope6 = coroutineScope4;
                                    if (objM22339e != enumC9174a) {
                                        c12841u.f47520e = c0919r;
                                        c12841u.f47521f = null;
                                        c12841u.f47522s = null;
                                        c12841u.f47519M = 8;
                                        this = c0919r;
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        c12841u.f47520e = r11;
                        c12841u.f47521f = coroutineScope;
                        c12841u.f47519M = 2;
                        if (r11.m22341h(coroutineScope, c12841u) != enumC9174a) {
                            CoroutineScope coroutineScope9 = coroutineScope;
                            r12 = r11;
                            coroutineScope2 = coroutineScope9;
                            c12841u.f47520e = null;
                            c12841u.f47521f = null;
                            c12841u.f47519M = 3;
                            if (r12.m22345l(coroutineScope2, c12841u) == enumC9174a) {
                                return unit;
                            }
                        }
                    }
                    return enumC9174a;
                case 2:
                    CoroutineScope coroutineScope10 = c12841u.f47521f;
                    C12846z c12846z2 = (C12846z) c12841u.f47520e;
                    AbstractC11267qe.m20542b(obj);
                    coroutineScope2 = coroutineScope10;
                    r12 = c12846z2;
                    c12841u.f47520e = null;
                    c12841u.f47521f = null;
                    c12841u.f47519M = 3;
                    if (r12.m22345l(coroutineScope2, c12841u) == enumC9174a) {
                        return enumC9174a;
                    }
                    return unit;
                case 3:
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                case 4:
                    CoroutineScope coroutineScope11 = c12841u.f47521f;
                    C12846z c12846z3 = (C12846z) c12841u.f47520e;
                    AbstractC11267qe.m20542b(obj);
                    coroutineScope3 = coroutineScope11;
                    r13 = c12846z3;
                    c12841u.f47520e = r13;
                    c12841u.f47521f = coroutineScope3;
                    c12841u.f47519M = 5;
                    Object objM22346m4 = r13.m22346m(c12841u);
                    coroutineScope5 = coroutineScope3;
                    r14 = r13;
                    break;
                case 5:
                    CoroutineScope coroutineScope12 = c12841u.f47521f;
                    C12846z c12846z4 = (C12846z) c12841u.f47520e;
                    AbstractC11267qe.m20542b(obj);
                    coroutineScope5 = coroutineScope12;
                    r14 = c12846z4;
                    ?? r16 = r14;
                    coroutineScope4 = coroutineScope5;
                    if (!atomicBoolean.get()) {
                        r16.getClass();
                        m22335g();
                        r5 = r16;
                        while (true) {
                            completableDeferred = (CompletableDeferred) atomicReference.get();
                            if (completableDeferred != null) {
                                c12841u.f47520e = r5;
                                c12841u.f47521f = coroutineScope4;
                                c12841u.f47519M = 4;
                                if (completableDeferred.mo2387x(c12841u) != enumC9174a) {
                                    coroutineScope3 = coroutineScope4;
                                    r13 = r5;
                                    c12841u.f47520e = r13;
                                    c12841u.f47521f = coroutineScope3;
                                    c12841u.f47519M = 5;
                                    Object objM22346m5 = r13.m22346m(c12841u);
                                    coroutineScope5 = coroutineScope3;
                                    r14 = r13;
                                }
                                break;
                            } else {
                                c0919rM2360b = AbstractC0878d0.m2360b();
                                if (atomicReference.compareAndSet(null, c0919rM2360b)) {
                                    if (f47542d.getAndSet(false)) {
                                        c12841u.f47520e = c0919rM2360b;
                                        c12841u.f47521f = null;
                                        c12841u.f47519M = 6;
                                        this = c0919rM2360b;
                                        if (r5.m22347n(c12841u) == enumC9174a) {
                                        }
                                        C12832l c12832l3 = C12832l.f47463a;
                                        String strM22327w3 = C12832l.m22327w();
                                        f47541c.set(strM22327w3);
                                        C12832l.m22326s(strM22327w3);
                                        atomicBoolean.set(true);
                                        this.m14306M(unit);
                                        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy/auth initialization succeeded.");
                                        return unit;
                                    }
                                    c12841u.f47520e = r5;
                                    c12841u.f47521f = coroutineScope4;
                                    c12841u.f47522s = c0919rM2360b;
                                    c12841u.f47519M = 7;
                                    objM22339e = r5.m22339e(coroutineScope4, c12841u);
                                    r15 = r5;
                                    c0919r = c0919rM2360b;
                                    coroutineScope6 = coroutineScope4;
                                    if (objM22339e != enumC9174a) {
                                        c12841u.f47520e = c0919r;
                                        c12841u.f47521f = null;
                                        c12841u.f47522s = null;
                                        c12841u.f47519M = 8;
                                        this = c0919r;
                                        break;
                                    }
                                }
                            }
                            return enumC9174a;
                        }
                    }
                    return unit;
                case 6:
                    completableDeferred2 = (CompletableDeferred) c12841u.f47520e;
                    AbstractC11267qe.m20542b(obj);
                    this = completableDeferred2;
                    C12832l c12832l4 = C12832l.f47463a;
                    String strM22327w4 = C12832l.m22327w();
                    f47541c.set(strM22327w4);
                    C12832l.m22326s(strM22327w4);
                    atomicBoolean.set(true);
                    this.m14306M(unit);
                    AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy/auth initialization succeeded.");
                    return unit;
                case 7:
                    C0919r c0919r2 = c12841u.f47522s;
                    CoroutineScope coroutineScope13 = c12841u.f47521f;
                    C12846z c12846z5 = (C12846z) c12841u.f47520e;
                    AbstractC11267qe.m20542b(obj);
                    r15 = c12846z5;
                    c0919r = c0919r2;
                    coroutineScope6 = coroutineScope13;
                    c12841u.f47520e = c0919r;
                    c12841u.f47521f = null;
                    c12841u.f47522s = null;
                    c12841u.f47519M = 8;
                    this = c0919r;
                    break;
                case 8:
                    completableDeferred2 = (CompletableDeferred) c12841u.f47520e;
                    AbstractC11267qe.m20542b(obj);
                    this = completableDeferred2;
                    C12832l c12832l5 = C12832l.f47463a;
                    String strM22327w5 = C12832l.m22327w();
                    f47541c.set(strM22327w5);
                    C12832l.m22326s(strM22327w5);
                    atomicBoolean.set(true);
                    this.m14306M(unit);
                    AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy/auth initialization succeeded.");
                    return unit;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e2) {
            atomicReference.set(null);
            this.mo2465L(e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m22344k(AbstractC9529c abstractC9529c) {
        C12842v c12842v;
        if (abstractC9529c instanceof C12842v) {
            c12842v = (C12842v) abstractC9529c;
            int i11 = c12842v.f47525s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12842v.f47525s = i11 - Integer.MIN_VALUE;
            } else {
                c12842v = new C12842v(this, abstractC9529c);
            }
        } else {
            c12842v = new C12842v(this, abstractC9529c);
        }
        Object obj = c12842v.f47523e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12842v.f47525s;
        Unit unit = Unit.f28134a;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                C12832l c12832l = C12832l.f47463a;
                C8056e c8056eM22329y = C12832l.m22329y();
                c12842v.f47525s = 1;
                Object objM16114j = ((C7586e0) ((InterfaceC8967b) c8056eM22329y.f34116b)).m16114j(c12842v);
                if (objM16114j != enumC9174a) {
                    objM16114j = unit;
                }
                if (objM16114j == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            AbstractC4012c.m11453e("SpacSdkBootstrapper", "Policy invalidated and refreshed for new effective config.");
            return unit;
        } catch (AbstractC8244c e2) {
            AbstractC4012c.m11452d("SpacSdkBootstrapper", "Policy refresh failed after config change: " + e2.getMessage(), e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m22345l(CoroutineScope coroutineScope, AbstractC9529c abstractC9529c) {
        C12845y c12845y;
        C12846z c12846z;
        CoroutineScope coroutineScope2;
        if (abstractC9529c instanceof C12845y) {
            c12845y = (C12845y) abstractC9529c;
            int i11 = c12845y.f47535L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12845y.f47535L = i11 - Integer.MIN_VALUE;
            } else {
                c12845y = new C12845y(this, abstractC9529c);
            }
        } else {
            c12845y = new C12845y(this, abstractC9529c);
        }
        Object objM16156l = c12845y.f47538s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12845y.f47535L;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16156l);
            c12845y.f47536e = this;
            c12845y.f47537f = coroutineScope;
            c12845y.f47535L = 1;
            if (m22339e(coroutineScope, c12845y) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            coroutineScope = c12845y.f47537f;
            this = c12845y.f47536e;
            AbstractC11267qe.m20542b(objM16156l);
        } else {
            if (i12 != 2) {
                if (i12 == 3) {
                    AbstractC11267qe.m20542b(objM16156l);
                    return unit;
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM16156l);
                return unit;
            }
            coroutineScope2 = c12845y.f47537f;
            c12846z = c12845y.f47536e;
            AbstractC11267qe.m20542b(objM16156l);
        }
        if (!((Boolean) objM16156l).booleanValue()) {
            AbstractC4012c.m11453e("SpacSdkBootstrapper", "initialize() completed but session expired; re-authenticating.");
            c12845y.f47536e = null;
            c12845y.f47537f = null;
            c12845y.f47535L = 4;
            if (c12846z.m22337c(coroutineScope2, c12845y) != enumC9174a) {
                return enumC9174a;
            }
            return unit;
        }
        AbstractC4012c.m11453e("SpacSdkBootstrapper", "initialize() already completed; reusing existing policy and session.");
        c12845y.f47536e = null;
        c12845y.f47537f = null;
        c12845y.f47535L = 3;
        c12846z.getClass();
        if (m22334a(coroutineScope2, c12845y) != enumC9174a) {
            return enumC9174a;
        }
        return unit;
        C12832l c12832l = C12832l.f47463a;
        C8055d c8055dM22328x = C12832l.m22328x();
        c12845y.f47536e = this;
        c12845y.f47537f = coroutineScope;
        c12845y.f47535L = 2;
        objM16156l = ((C7629w) ((InterfaceC8966a) c8055dM22328x.f34114a)).m16156l(c12845y);
        if (objM16156l != enumC9174a) {
            CoroutineScope coroutineScope3 = coroutineScope;
            c12846z = this;
            coroutineScope2 = coroutineScope3;
            if (!((Boolean) objM16156l).booleanValue()) {
                AbstractC4012c.m11453e("SpacSdkBootstrapper", "initialize() already completed; reusing existing policy and session.");
                c12845y.f47536e = null;
                c12845y.f47537f = null;
                c12845y.f47535L = 3;
                c12846z.getClass();
                if (m22334a(coroutineScope2, c12845y) != enumC9174a) {
                    return unit;
                }
            } else {
                AbstractC4012c.m11453e("SpacSdkBootstrapper", "initialize() completed but session expired; re-authenticating.");
                c12845y.f47536e = null;
                c12845y.f47537f = null;
                c12845y.f47535L = 4;
                if (c12846z.m22337c(coroutineScope2, c12845y) != enumC9174a) {
                    return unit;
                }
            }
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:14:0x0034, B:49:0x00ab, B:51:0x00c0), top: B:60:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m22346m(AbstractC9529c abstractC9529c) throws Throwable {
        C12843w c12843w;
        Mutex mutex;
        Mutex mutex2;
        Throwable th2;
        CompletableDeferred completableDeferred;
        if (abstractC9529c instanceof C12843w) {
            c12843w = (C12843w) abstractC9529c;
            int i11 = c12843w.f47526H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12843w.f47526H = i11 - Integer.MIN_VALUE;
            } else {
                c12843w = new C12843w(this, abstractC9529c);
            }
        } else {
            c12843w = new C12843w(this, abstractC9529c);
        }
        Object obj = c12843w.f47528f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12843w.f47526H;
        C12846z c12846z = f47539a;
        AtomicReference atomicReference = f47541c;
        AtomicBoolean atomicBoolean = f47540b;
        Unit unit = Unit.f28134a;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                mutex = f47545g;
                c12843w.f47527e = mutex;
                c12843w.f47526H = 1;
                if (mutex.mo14314a(c12843w) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = c12843w.f47527e;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        atomicBoolean.set(false);
                        atomicReference.set(null);
                        f47542d.set(true);
                        completableDeferred = (CompletableDeferred) f47543e.getAndSet(null);
                        if (completableDeferred != null) {
                            completableDeferred.mo2419e(null);
                        }
                        mutex2.mo14315d(null);
                        return unit;
                    } catch (Throwable th3) {
                        th2 = th3;
                        mutex2.mo14315d(null);
                        throw th2;
                    }
                }
                Mutex mutex3 = c12843w.f47527e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    mutex = mutex3;
                    c12843w.f47527e = mutex;
                    c12843w.f47526H = 3;
                    if (c12846z.m22340f(c12843w) != enumC9174a) {
                        mutex2 = mutex;
                        atomicBoolean.set(false);
                        atomicReference.set(null);
                        f47542d.set(true);
                        completableDeferred = (CompletableDeferred) f47543e.getAndSet(null);
                        if (completableDeferred != null) {
                            completableDeferred.mo2419e(null);
                        }
                        mutex2.mo14315d(null);
                        return unit;
                    }
                    return enumC9174a;
                } catch (Throwable th4) {
                    th2 = th4;
                    mutex2 = mutex3;
                    mutex2.mo14315d(null);
                    throw th2;
                }
            }
            Mutex mutex4 = c12843w.f47527e;
            AbstractC11267qe.m20542b(obj);
            mutex = mutex4;
            if (!atomicBoolean.get()) {
                mutex.mo14315d(null);
                return unit;
            }
            String str = (String) atomicReference.get();
            if (str == null) {
                mutex.mo14315d(null);
                return unit;
            }
            C12832l c12832l = C12832l.f47463a;
            if (str.equals(C12832l.m22327w())) {
                mutex.mo14315d(null);
                return unit;
            }
            AbstractC4012c.m11453e("SpacSdkBootstrapper", "Effective config changed since last policy/auth initialization; clearing stale state.");
            c12843w.f47527e = mutex;
            c12843w.f47526H = 2;
            if (c12846z.m22338d(c12843w) != enumC9174a) {
                c12843w.f47527e = mutex;
                c12843w.f47526H = 3;
                if (c12846z.m22340f(c12843w) != enumC9174a) {
                    mutex2 = mutex;
                    atomicBoolean.set(false);
                    atomicReference.set(null);
                    f47542d.set(true);
                    completableDeferred = (CompletableDeferred) f47543e.getAndSet(null);
                    if (completableDeferred != null) {
                        completableDeferred.mo2419e(null);
                    }
                    mutex2.mo14315d(null);
                    return unit;
                }
            }
            return enumC9174a;
        } catch (Throwable th5) {
            mutex2 = mutex;
            th2 = th5;
            mutex2.mo14315d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m22347n(AbstractC9529c abstractC9529c) throws Throwable {
        C12844x c12844x;
        if (abstractC9529c instanceof C12844x) {
            c12844x = (C12844x) abstractC9529c;
            int i11 = c12844x.f47530H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12844x.f47530H = i11 - Integer.MIN_VALUE;
            } else {
                c12844x = new C12844x(this, abstractC9529c);
            }
        } else {
            c12844x = new C12844x(this, abstractC9529c);
        }
        Object obj = c12844x.f47532f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12844x.f47530H;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C12832l c12832l = C12832l.f47463a;
            C8055d c8055dM22328x = C12832l.m22328x();
            c12844x.f47531e = this;
            c12844x.f47530H = 1;
            Object objM16153i = ((C7629w) ((InterfaceC8966a) c8055dM22328x.f34114a)).m16153i(c12844x);
            if (objM16153i != enumC9174a) {
                objM16153i = unit;
            }
            if (objM16153i != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = c12844x.f47531e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 == 2) {
                this = c12844x.f47531e;
                AbstractC11267qe.m20542b(obj);
                c12844x.f47531e = this;
                c12844x.f47530H = 3;
                if (this.m22344k(c12844x) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            }
            this = c12844x.f47531e;
            AbstractC11267qe.m20542b(obj);
        }
        c12844x.f47531e = null;
        c12844x.f47530H = 4;
        if (this.m22336b(c12844x) != enumC9174a) {
            return enumC9174a;
        }
        return unit;
        C7608l1 c7608l1 = C12832l.f47480r;
        if (c7608l1 == null) {
            AbstractC6405j.m14283k("tufUpdateRepository");
            throw null;
        }
        c12844x.f47531e = this;
        c12844x.f47530H = 2;
        if (c7608l1.m16130o(c12844x) != enumC9174a) {
            c12844x.f47531e = this;
            c12844x.f47530H = 3;
            if (this.m22344k(c12844x) != enumC9174a) {
                c12844x.f47531e = null;
                c12844x.f47530H = 4;
                if (this.m22336b(c12844x) != enumC9174a) {
                    return unit;
                }
            }
        }
        return enumC9174a;
    }
}
