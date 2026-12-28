package p474u9;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p021ay.C0904m;
import p108e0.C4115h0;
import p334o2.C7774e;
import p405qu.C8704h;
import p517w1.C10916u;
import p517w1.C10918w;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: u9.d7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10096d7 {
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[LOOP:0: B:22:0x0062->B:26:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x004c A[EDGE_INSN: B:31:0x004c->B:18:0x004c BREAK  A[LOOP:0: B:22:0x0062->B:26:0x006f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0056 -> B:21:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m19344a(p517w1.C10916u r7, su.AbstractC9527a r8) {
        /*
            boolean r0 = r8 instanceof p108e0.C4112g0
            if (r0 == 0) goto L13
            r0 = r8
            e0.g0 r0 = (p108e0.C4112g0) r0
            int r1 = r0.f21063s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21063s = r1
            goto L18
        L13:
            e0.g0 r0 = new e0.g0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f21062f
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f21063s
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            w1.u r7 = r0.f21061e
            p522w9.AbstractC11267qe.m20542b(r8)
            goto L59
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            p522w9.AbstractC11267qe.m20542b(r8)
            w1.w r8 = r7.f43508e
            w1.g r8 = r8.f43514j2
            java.lang.Object r8 = r8.f43465a
            int r2 = r8.size()
            r5 = r3
        L40:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            w1.n r6 = (p517w1.C10909n) r6
            boolean r6 = r6.f43473d
            if (r6 == 0) goto L72
        L4c:
            w1.h r8 = p517w1.EnumC10903h.Final
            r0.f21061e = r7
            r0.f21063s = r4
            java.lang.Object r8 = r7.m20305d(r8, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            w1.g r8 = (p517w1.C10902g) r8
            java.lang.Object r8 = r8.f43465a
            int r2 = r8.size()
            r5 = r3
        L62:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            w1.n r6 = (p517w1.C10909n) r6
            boolean r6 = r6.f43473d
            if (r6 == 0) goto L6f
            goto L4c
        L6f:
            int r5 = r5 + 1
            goto L62
        L72:
            int r5 = r5 + 1
            goto L40
        L75:
            kotlin.Unit r7 = kotlin.Unit.f28134a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p474u9.AbstractC10096d7.m19344a(w1.u, su.a):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static final Object m19345b(C10918w c10918w, Function2 function2, AbstractC9534h abstractC9534h) {
        EnumC9174a enumC9174a;
        Unit unit;
        C4115h0 c4115h0 = new C4115h0(abstractC9534h.getContext(), function2, null);
        c10918w.getClass();
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9534h));
        c0904m.m2459p();
        C10916u c10916u = new C10916u(c10918w, c0904m);
        synchronized (c10918w.f43515k2) {
            c10918w.f43515k2.m19930b(c10916u);
            Continuation continuationM20977b = AbstractC11698d8.m20977b(AbstractC11698d8.m20976a(c10916u, c10916u, c4115h0));
            enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            C8704h c8704h = new C8704h(continuationM20977b, enumC9174a);
            unit = Unit.f28134a;
            c8704h.resumeWith(unit);
        }
        c0904m.m2461s(new C7774e(7, c10916u));
        Object objM2458o = c0904m.m2458o();
        return objM2458o == enumC9174a ? objM2458o : unit;
    }
}
