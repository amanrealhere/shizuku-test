package p605z5;

import androidx.sqlite.SQLiteConnection;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7328k;
import my.AbstractC7421i;
import my.C7419g;
import my.C7420h;
import nu.C7654d;
import p474u9.AbstractC10184l7;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.t */
/* JADX INFO: loaded from: classes.dex */
public final class C13017t {

    /* JADX INFO: renamed from: a */
    public final int f48128a;

    /* JADX INFO: renamed from: b */
    public final Function0 f48129b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f48130c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public int f48131d;

    /* JADX INFO: renamed from: e */
    public boolean f48132e;

    /* JADX INFO: renamed from: f */
    public final C13004g[] f48133f;

    /* JADX INFO: renamed from: g */
    public final C7420h f48134g;

    /* JADX INFO: renamed from: h */
    public final C7328k f48135h;

    public C13017t(int i11, Function0 function0) {
        this.f48128a = i11;
        this.f48129b = function0;
        this.f48133f = new C13004g[i11];
        int i12 = AbstractC7421i.f31053a;
        this.f48134g = new C7420h(i11);
        this.f48135h = new C7328k(i11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public final Object m22525a(AbstractC9529c abstractC9529c) {
        C13015r c13015r;
        C7328k c7328k = this.f48135h;
        if (abstractC9529c instanceof C13015r) {
            c13015r = (C13015r) abstractC9529c;
            int i11 = c13015r.f48121s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c13015r.f48121s = i11 - Integer.MIN_VALUE;
            } else {
                c13015r = new C13015r(this, abstractC9529c);
            }
        } else {
            c13015r = new C13015r(this, abstractC9529c);
        }
        Object obj = c13015r.f48119e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c13015r.f48121s;
        C7420h c7420h = this.f48134g;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c13015r.f48121s = 1;
            if (c7420h.m15946b(c13015r) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f48130c;
            reentrantLock.lock();
            try {
                if (this.f48132e) {
                    AbstractC10184l7.m19464b(21, "Connection pool is closed");
                    throw null;
                }
                if (c7328k.isEmpty() && this.f48131d < this.f48128a) {
                    C13004g c13004g = new C13004g((SQLiteConnection) this.f48129b.invoke());
                    C13004g[] c13004gArr = this.f48133f;
                    int i13 = this.f48131d;
                    this.f48131d = i13 + 1;
                    c13004gArr[i13] = c13004g;
                    c7328k.addLast(c13004g);
                }
                C13004g c13004g2 = (C13004g) c7328k.removeLast();
                reentrantLock.unlock();
                return c13004g2;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            c7420h.m15948e();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:20:0x0041, B:25:0x005e, B:29:0x0072, B:31:0x0078, B:34:0x0083, B:32:0x007a, B:39:0x0091, B:40:0x0097), top: B:62:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8 A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:45:0x00a4, B:47:0x00a8, B:51:0x00b0, B:55:0x00b7), top: B:60:0x00a4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0 A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:45:0x00a4, B:47:0x00a8, B:51:0x00b0, B:55:0x00b7), top: B:60:0x00a4 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7 A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #0 {all -> 0x00ac, blocks: (B:45:0x00a4, B:47:0x00a8, B:51:0x00b0, B:55:0x00b7), top: B:60:0x00a4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008a -> B:38:0x008c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m22526b(long r11, p144fa.C4698e r13, su.AbstractC9529c r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof p605z5.C13016s
            if (r0 == 0) goto L13
            r0 = r14
            z5.s r0 = (p605z5.C13016s) r0
            int r1 = r0.f48124M
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48124M = r1
            goto L18
        L13:
            z5.s r0 = new z5.s
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f48122H
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f48124M
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            long r11 = r0.f48125e
            kotlin.jvm.internal.t r13 = r0.f48127s
            kotlin.jvm.functions.Function0 r2 = r0.f48126f
            p522w9.AbstractC11267qe.m20542b(r14)     // Catch: java.lang.Throwable -> L2e
            goto L8c
        L2e:
            r14 = move-exception
            goto L9f
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            p522w9.AbstractC11267qe.m20542b(r14)
        L3c:
            kotlin.jvm.internal.t r14 = new kotlin.jvm.internal.t
            r14.<init>()
            m7.m r2 = new m7.m     // Catch: java.lang.Throwable -> L9d
            r5 = 10
            r2.<init>(r14, r10, r4, r5)     // Catch: java.lang.Throwable -> L9d
            r0.f48126f = r13     // Catch: java.lang.Throwable -> L9d
            r0.f48127s = r14     // Catch: java.lang.Throwable -> L9d
            r0.f48125e = r11     // Catch: java.lang.Throwable -> L9d
            r0.f48124M = r3     // Catch: java.lang.Throwable -> L9d
            int r5 = p597yx.C12896a.f47662d     // Catch: java.lang.Throwable -> L9d
            r5 = 0
            int r7 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            r8 = 0
            if (r7 <= 0) goto L5b
            r7 = r3
            goto L5c
        L5b:
            r7 = r8
        L5c:
            if (r7 != r3) goto L81
            yx.c r5 = p597yx.EnumC12898c.NANOSECONDS     // Catch: java.lang.Throwable -> L9d
            r6 = 999999(0xf423f, double:4.94065E-318)
            long r5 = p578y9.AbstractC12543ne.m22071f(r6, r5)     // Catch: java.lang.Throwable -> L9d
            long r5 = p597yx.C12896a.m22381e(r11, r5)     // Catch: java.lang.Throwable -> L9d
            int r7 = (int) r5     // Catch: java.lang.Throwable -> L9d
            r7 = r7 & r3
            if (r7 != r3) goto L70
            r8 = r3
        L70:
            if (r8 == 0) goto L7a
            boolean r7 = p597yx.C12896a.m22380d(r5)     // Catch: java.lang.Throwable -> L9d
            if (r7 != 0) goto L7a
            long r5 = r5 >> r3
            goto L83
        L7a:
            yx.c r7 = p597yx.EnumC12898c.MILLISECONDS     // Catch: java.lang.Throwable -> L9d
            long r5 = p597yx.C12896a.m22382f(r5, r7)     // Catch: java.lang.Throwable -> L9d
            goto L83
        L81:
            if (r7 != 0) goto L91
        L83:
            java.lang.Object r2 = p021ay.AbstractC0878d0.m2356N(r5, r2, r0)     // Catch: java.lang.Throwable -> L9d
            if (r2 != r1) goto L8a
            return r1
        L8a:
            r2 = r13
            r13 = r14
        L8c:
            r14 = r13
            r13 = r2
            r2 = r0
            r0 = r4
            goto La4
        L91:
            androidx.fragment.app.e0 r2 = new androidx.fragment.app.e0     // Catch: java.lang.Throwable -> L9d
            r5 = 7
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L9d
            throw r2     // Catch: java.lang.Throwable -> L9d
        L98:
            r9 = r2
            r2 = r13
            r13 = r14
            r14 = r9
            goto L9f
        L9d:
            r2 = move-exception
            goto L98
        L9f:
            r9 = r14
            r14 = r13
            r13 = r2
            r2 = r0
            r0 = r9
        La4:
            boolean r5 = r0 instanceof p021ay.C0930u1     // Catch: java.lang.Throwable -> Lac
            if (r5 == 0) goto Lae
            r13.invoke()     // Catch: java.lang.Throwable -> Lac
            goto Lb5
        Lac:
            r11 = move-exception
            goto Lb8
        Lae:
            if (r0 != 0) goto Lb7
            java.lang.Object r14 = r14.f28155a     // Catch: java.lang.Throwable -> Lac
            if (r14 == 0) goto Lb5
            return r14
        Lb5:
            r0 = r2
            goto L3c
        Lb7:
            throw r0     // Catch: java.lang.Throwable -> Lac
        Lb8:
            java.lang.Object r12 = r14.f28155a
            z5.g r12 = (p605z5.C13004g) r12
            if (r12 == 0) goto Lc1
            r10.m22529e(r12)
        Lc1:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p605z5.C13017t.m22526b(long, fa.e, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final void m22527c() {
        ReentrantLock reentrantLock = this.f48130c;
        reentrantLock.lock();
        try {
            this.f48132e = true;
            for (C13004g c13004g : this.f48133f) {
                if (c13004g != null) {
                    c13004g.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m22528d(StringBuilder sb2) {
        C7328k c7328k = this.f48135h;
        ReentrantLock reentrantLock = this.f48130c;
        reentrantLock.lock();
        try {
            C7654d c7654dM15775e = AbstractC7333p.m15775e();
            int i11 = c7328k.f30916c;
            for (int i12 = 0; i12 < i11; i12++) {
                c7654dM15775e.add(c7328k.get(i12));
            }
            C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
            sb2.append('\t' + toString() + " (");
            sb2.append("capacity=" + this.f48128a + ArcCommonLog.TAG_COMMA);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("permits=");
            C7420h c7420h = this.f48134g;
            c7420h.getClass();
            sb3.append(Math.max(C7419g.f31050s.get(c7420h), 0));
            sb3.append(ArcCommonLog.TAG_COMMA);
            sb2.append(sb3.toString());
            sb2.append("queue=(size=" + c7654dM15773c.mo15650e() + ")[" + AbstractC7332o.m15727O(c7654dM15773c, null, null, null, null, 63) + ']');
            sb2.append(")");
            sb2.append('\n');
            C13004g[] c13004gArr = this.f48133f;
            int length = c13004gArr.length;
            int i13 = 0;
            for (int i14 = 0; i14 < length; i14++) {
                C13004g c13004g = c13004gArr[i14];
                i13++;
                StringBuilder sb4 = new StringBuilder();
                sb4.append("\t\t[");
                sb4.append(i13);
                sb4.append("] - ");
                sb4.append(c13004g != null ? c13004g.f48082a.toString() : null);
                sb2.append(sb4.toString());
                sb2.append('\n');
                if (c13004g != null) {
                    c13004g.m22523e(sb2);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m22529e(C13004g connection) {
        AbstractC6405j.m14278f(connection, "connection");
        ReentrantLock reentrantLock = this.f48130c;
        reentrantLock.lock();
        try {
            this.f48135h.addLast(connection);
            reentrantLock.unlock();
            this.f48134g.m15948e();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
