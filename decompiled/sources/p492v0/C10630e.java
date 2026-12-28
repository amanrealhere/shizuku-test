package p492v0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p534wx.C11563k;
import su.AbstractC9533g;

/* JADX INFO: renamed from: v0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10630e extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f42458H;

    /* JADX INFO: renamed from: L */
    public int f42459L;

    /* JADX INFO: renamed from: M */
    public int f42460M;

    /* JADX INFO: renamed from: Q */
    public int f42461Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ C10631f f42462V1;

    /* JADX INFO: renamed from: X */
    public long f42463X;

    /* JADX INFO: renamed from: Y */
    public int f42464Y;

    /* JADX INFO: renamed from: Z */
    public /* synthetic */ Object f42465Z;

    /* JADX INFO: renamed from: f */
    public Object[] f42466f;

    /* JADX INFO: renamed from: s */
    public long[] f42467s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10630e(C10631f c10631f, Continuation continuation) {
        super(2, continuation);
        this.f42462V1 = c10631f;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C10630e c10630e = new C10630e(this.f42462V1, continuation);
        c10630e.f42465Z = obj;
        return c10630e;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10630e) create((C11563k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:23:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:20:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0088 -> B:20:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f42464Y
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2c
            if (r2 != r5) goto L24
            int r2 = r0.f42461Q
            int r6 = r0.f42460M
            long r7 = r0.f42463X
            int r9 = r0.f42459L
            int r10 = r0.f42458H
            long[] r11 = r0.f42467s
            java.lang.Object[] r12 = r0.f42466f
            java.lang.Object r13 = r0.f42465Z
            wx.k r13 = (p534wx.C11563k) r13
            p522w9.AbstractC11267qe.m20542b(r21)
            goto L8b
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            p522w9.AbstractC11267qe.m20542b(r21)
            java.lang.Object r2 = r0.f42465Z
            wx.k r2 = (p534wx.C11563k) r2
            v0.f r6 = r0.f42462V1
            z.y r6 = r6.f42468a
            java.lang.Object[] r7 = r6.f47928b
            long[] r6 = r6.f47927a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L99
            r9 = r3
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L94
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = r3
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L62:
            if (r2 >= r6) goto L8e
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L8b
            int r14 = r9 << 3
            int r14 = r14 + r2
            r14 = r12[r14]
            r0.f42465Z = r13
            r0.f42466f = r12
            r0.f42467s = r11
            r0.f42458H = r10
            r0.f42459L = r9
            r0.f42463X = r7
            r0.f42460M = r6
            r0.f42461Q = r2
            r0.f42464Y = r5
            ru.a r14 = r13.m20808c(r14, r0)
            if (r14 != r1) goto L8b
            return r1
        L8b:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L62
        L8e:
            if (r6 != r4) goto L99
            r8 = r10
            r6 = r11
            r7 = r12
            r2 = r13
        L94:
            if (r9 == r8) goto L99
            int r9 = r9 + 1
            goto L41
        L99:
            kotlin.Unit r0 = kotlin.Unit.f28134a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p492v0.C10630e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
