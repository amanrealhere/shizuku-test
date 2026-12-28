package p600z;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p534wx.C11560h;
import p534wx.C11563k;
import su.AbstractC9533g;

/* JADX INFO: renamed from: z.z */
/* JADX INFO: loaded from: classes.dex */
public final class C12959z extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public long[] f47932H;

    /* JADX INFO: renamed from: L */
    public int f47933L;

    /* JADX INFO: renamed from: M */
    public int f47934M;

    /* JADX INFO: renamed from: Q */
    public int f47935Q;

    /* JADX INFO: renamed from: V1 */
    public /* synthetic */ Object f47936V1;

    /* JADX INFO: renamed from: X */
    public int f47937X;

    /* JADX INFO: renamed from: Y */
    public long f47938Y;

    /* JADX INFO: renamed from: Z */
    public int f47939Z;

    /* JADX INFO: renamed from: f */
    public C11560h f47940f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ C12928a0 f47941h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ C11560h f47942i2;

    /* JADX INFO: renamed from: s */
    public C12928a0 f47943s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12959z(C12928a0 c12928a0, C11560h c11560h, Continuation continuation) {
        super(2, continuation);
        this.f47941h2 = c12928a0;
        this.f47942i2 = c11560h;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C12959z c12959z = new C12959z(this.f47941h2, this.f47942i2, continuation);
        c12959z.f47936V1 = obj;
        return c12959z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12959z) create((C11563k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0051 -> B:23:0x00a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:14:0x0066). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006f -> B:20:0x0097). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0094 -> B:20:0x0097). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f47939Z
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2e
            if (r2 != r5) goto L26
            int r2 = r0.f47937X
            int r6 = r0.f47935Q
            long r7 = r0.f47938Y
            int r9 = r0.f47934M
            int r10 = r0.f47933L
            long[] r11 = r0.f47932H
            z.a0 r12 = r0.f47943s
            wx.h r13 = r0.f47940f
            java.lang.Object r14 = r0.f47936V1
            wx.k r14 = (p534wx.C11563k) r14
            p522w9.AbstractC11267qe.m20542b(r22)
            goto L97
        L26:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2e:
            p522w9.AbstractC11267qe.m20542b(r22)
            java.lang.Object r2 = r0.f47936V1
            wx.k r2 = (p534wx.C11563k) r2
            z.a0 r6 = r0.f47941h2
            z.y r7 = r6.f47839b
            long[] r7 = r7.f47927a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La7
            wx.h r9 = r0.f47942i2
            r10 = 0
        L43:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto La2
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = 0
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L66:
            if (r2 >= r6) goto L9a
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.32E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L97
            int r15 = r9 << 3
            int r15 = r15 + r2
            r13.f44671b = r15
            z.y r3 = r12.f47839b
            java.lang.Object[] r3 = r3.f47928b
            r3 = r3[r15]
            r0.f47936V1 = r14
            r0.f47940f = r13
            r0.f47943s = r12
            r0.f47932H = r11
            r0.f47933L = r10
            r0.f47934M = r9
            r0.f47938Y = r7
            r0.f47935Q = r6
            r0.f47937X = r2
            r0.f47939Z = r5
            ru.a r3 = r14.m20808c(r3, r0)
            if (r3 != r1) goto L97
            return r1
        L97:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L66
        L9a:
            if (r6 != r4) goto La7
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        La2:
            if (r10 == r8) goto La7
            int r10 = r10 + 1
            goto L43
        La7:
            kotlin.Unit r0 = kotlin.Unit.f28134a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p600z.C12959z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
