package p021ay;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p534wx.C11563k;
import su.AbstractC9533g;

/* JADX INFO: renamed from: ay.g1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0888g1 extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f3933H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f3934L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C0891h1 f3935M;

    /* JADX INFO: renamed from: f */
    public C0900k1 f3936f;

    /* JADX INFO: renamed from: s */
    public C0916q f3937s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0888g1(C0891h1 c0891h1, Continuation continuation) {
        super(2, continuation);
        this.f3935M = c0891h1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C0888g1 c0888g1 = new C0888g1(this.f3935M, continuation);
        c0888g1.f3934L = obj;
        return c0888g1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0888g1) create((C11563k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0069 -> B:27:0x007f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:27:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            ru.a r0 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r1 = r6.f3933H
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            ay.q r1 = r6.f3937s
            ay.k1 r3 = r6.f3936f
            java.lang.Object r4 = r6.f3934L
            wx.k r4 = (p534wx.C11563k) r4
            p522w9.AbstractC11267qe.m20542b(r7)
            goto L7f
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L20:
            p522w9.AbstractC11267qe.m20542b(r7)
            goto L84
        L24:
            p522w9.AbstractC11267qe.m20542b(r7)
            java.lang.Object r7 = r6.f3934L
            wx.k r7 = (p534wx.C11563k) r7
            ay.h1 r1 = r6.f3935M
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = p021ay.C0891h1.f3940a
            java.lang.Object r1 = r4.get(r1)
            boolean r4 = r1 instanceof p021ay.C0916q
            if (r4 == 0) goto L44
            ay.q r1 = (p021ay.C0916q) r1
            ay.h1 r1 = r1.f3968e
            r6.f3933H = r3
            ru.a r6 = r7.m20808c(r1, r6)
            if (r6 != r0) goto L84
            goto L7e
        L44:
            boolean r3 = r1 instanceof p021ay.InterfaceC0938x0
            if (r3 == 0) goto L84
            ay.x0 r1 = (p021ay.InterfaceC0938x0) r1
            ay.k1 r1 = r1.mo2339b()
            if (r1 == 0) goto L84
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = p203hy.C5524i.f25380a
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.AbstractC6405j.m14276d(r3, r4)
            hy.i r3 = (p203hy.C5524i) r3
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r7
        L61:
            boolean r7 = r1.equals(r3)
            if (r7 != 0) goto L84
            boolean r7 = r1 instanceof p021ay.C0916q
            if (r7 == 0) goto L7f
            r7 = r1
            ay.q r7 = (p021ay.C0916q) r7
            ay.h1 r5 = r7.f3968e
            r6.f3934L = r4
            r6.f3936f = r3
            r6.f3937s = r7
            r6.f3933H = r2
            ru.a r7 = r4.m20808c(r5, r6)
            if (r7 != r0) goto L7f
        L7e:
            return r0
        L7f:
            hy.i r1 = r1.m13065g()
            goto L61
        L84:
            kotlin.Unit r6 = kotlin.Unit.f28134a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p021ay.C0888g1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
