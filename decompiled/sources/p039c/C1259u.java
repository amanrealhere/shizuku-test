package p039c;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: c.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1259u extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5233b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1264z f5234c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1259u(C1264z c1264z, int i11) {
        super(1);
        this.f5233b = i11;
        this.f5234c = c1264z;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v5 java.lang.Object, still in use, count: 2, list:
          (r1v5 java.lang.Object) from 0x005f: PHI (r1 I:??) = (r1v2 java.lang.Object), (r1v5 java.lang.Object) binds: [B:24:0x005e, B:37:0x005f] A[DONT_GENERATE, DONT_INLINE]
          (r1v5 java.lang.Object) from 0x0057: CHECK_CAST (c.t) (r1v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.f5233b
            switch(r0) {
                case 0: goto L39;
                default: goto L5;
            }
        L5:
            c.a r4 = (p039c.C1235a) r4
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r4, r0)
            c.z r3 = r3.f5234c
            c.t r0 = r3.f5249c
            if (r0 != 0) goto L31
            mu.k r3 = r3.f5248b
            int r0 = r3.mo15650e()
            java.util.ListIterator r3 = r3.listIterator(r0)
        L1c:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r3.previous()
            r1 = r0
            c.t r1 = (p039c.AbstractC1258t) r1
            boolean r1 = r1.f5230a
            if (r1 == 0) goto L1c
            goto L2f
        L2e:
            r0 = 0
        L2f:
            c.t r0 = (p039c.AbstractC1258t) r0
        L31:
            if (r0 == 0) goto L36
            r0.mo1448c(r4)
        L36:
            kotlin.Unit r3 = kotlin.Unit.f28134a
            return r3
        L39:
            c.a r4 = (p039c.C1235a) r4
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r4, r0)
            c.z r3 = r3.f5234c
            mu.k r0 = r3.f5248b
            int r1 = r0.mo15650e()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L4c:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L5e
            java.lang.Object r1 = r0.previous()
            r2 = r1
            c.t r2 = (p039c.AbstractC1258t) r2
            boolean r2 = r2.f5230a
            if (r2 == 0) goto L4c
            goto L5f
        L5e:
            r1 = 0
        L5f:
            c.t r1 = (p039c.AbstractC1258t) r1
            c.t r0 = r3.f5249c
            if (r0 == 0) goto L68
            r3.m2989b()
        L68:
            r3.f5249c = r1
            if (r1 == 0) goto L6f
            r1.mo1449d(r4)
        L6f:
            kotlin.Unit r3 = kotlin.Unit.f28134a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p039c.C1259u.invoke(java.lang.Object):java.lang.Object");
    }
}
