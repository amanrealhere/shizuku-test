package p042c2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p003a2.AbstractC0016c;
import p003a2.AbstractC0055s0;
import p003a2.C0040l;
import p023b0.C0960d;
import p274l1.C6518c;
import p299m1.C7048f0;
import p522w9.AbstractC11247pd;

/* JADX INFO: renamed from: c2.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1436i0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0055s0 f5786a;

    /* JADX INFO: renamed from: c */
    public boolean f5788c;

    /* JADX INFO: renamed from: d */
    public boolean f5789d;

    /* JADX INFO: renamed from: e */
    public boolean f5790e;

    /* JADX INFO: renamed from: f */
    public boolean f5791f;

    /* JADX INFO: renamed from: g */
    public boolean f5792g;

    /* JADX INFO: renamed from: h */
    public InterfaceC1408a f5793h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f5795j;

    /* JADX INFO: renamed from: b */
    public boolean f5787b = true;

    /* JADX INFO: renamed from: i */
    public final HashMap f5794i = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public C1436i0(InterfaceC1408a interfaceC1408a, int i11) {
        this.f5795j = i11;
        this.f5786a = (AbstractC0055s0) interfaceC1408a;
    }

    /* JADX WARN: Type inference failed for: r10v4, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.h] */
    /* JADX WARN: Type inference failed for: r9v4, types: [a2.s0, c2.a] */
    /* JADX INFO: renamed from: a */
    public static final void m3191a(C1436i0 c1436i0, C0040l c0040l, int i11, AbstractC1440j1 abstractC1440j1) {
        HashMap map = c1436i0.f5794i;
        float f11 = i11;
        long jM20526a = AbstractC11247pd.m20526a(f11, f11);
        while (true) {
            switch (c1436i0.f5795j) {
                case 0:
                    C7048f0 c7048f0 = AbstractC1440j1.f5807w2;
                    jM20526a = abstractC1440j1.m3227T0(jM20526a);
                    break;
                default:
                    AbstractC1478w0 abstractC1478w0Mo3078z0 = abstractC1440j1.mo3078z0();
                    AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
                    long j11 = abstractC1478w0Mo3078z0.f5964Y;
                    jM20526a = C6518c.m14526h(AbstractC11247pd.m20526a((int) (j11 >> 32), (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)), jM20526a);
                    break;
            }
            abstractC1440j1 = abstractC1440j1.f5814Z;
            AbstractC6405j.m14275c(abstractC1440j1);
            if (abstractC1440j1.equals(c1436i0.f5786a.mo3070g())) {
                int iRound = Math.round(c0040l instanceof C0040l ? C6518c.m14523e(jM20526a) : C6518c.m14522d(jM20526a));
                if (map.containsKey(c0040l)) {
                    int iIntValue = ((Number) AbstractC7313b0.m15637d(c0040l, map)).intValue();
                    C0040l c0040l2 = AbstractC0016c.f44a;
                    iRound = ((Number) c0040l.f90a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                }
                map.put(c0040l, Integer.valueOf(iRound));
                return;
            }
            if (c1436i0.m3192b(abstractC1440j1).containsKey(c0040l)) {
                float fM3193c = c1436i0.m3193c(abstractC1440j1, c0040l);
                jM20526a = AbstractC11247pd.m20526a(fM3193c, fM3193c);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map m3192b(AbstractC1440j1 abstractC1440j1) {
        switch (this.f5795j) {
            case 0:
                return abstractC1440j1.mo3235k0().mo101a();
            default:
                AbstractC1478w0 abstractC1478w0Mo3078z0 = abstractC1440j1.mo3078z0();
                AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
                return abstractC1478w0Mo3078z0.mo3235k0().mo101a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m3193c(AbstractC1440j1 abstractC1440j1, C0040l c0040l) {
        switch (this.f5795j) {
            case 0:
                return abstractC1440j1.mo107S(c0040l);
            default:
                AbstractC1478w0 abstractC1478w0Mo3078z0 = abstractC1440j1.mo3078z0();
                AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
                return abstractC1478w0Mo3078z0.mo107S(c0040l);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3194d() {
        return this.f5788c || this.f5790e || this.f5791f || this.f5792g;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3195e() {
        m3198h();
        return this.f5793h != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a2.s0, c2.a] */
    /* JADX INFO: renamed from: f */
    public final void m3196f() {
        this.f5787b = true;
        ?? r1 = this.f5786a;
        InterfaceC1408a interfaceC1408aMo3071i = r1.mo3071i();
        if (interfaceC1408aMo3071i == null) {
            return;
        }
        if (this.f5788c) {
            interfaceC1408aMo3071i.mo3068P();
        } else if (this.f5790e || this.f5789d) {
            interfaceC1408aMo3071i.requestLayout();
        }
        if (this.f5791f) {
            r1.mo3068P();
        }
        if (this.f5792g) {
            r1.requestLayout();
        }
        interfaceC1408aMo3071i.mo3069a().m3196f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [a2.s0, c2.a] */
    /* JADX INFO: renamed from: g */
    public final void m3197g() {
        HashMap map = this.f5794i;
        map.clear();
        C0960d c0960d = new C0960d(3, this);
        ?? r5 = this.f5786a;
        r5.mo3072r(c0960d);
        map.putAll(m3192b(r5.mo3070g()));
        this.f5787b = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [a2.s0, c2.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [c2.a] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX INFO: renamed from: h */
    public final void m3198h() {
        InterfaceC1408a interfaceC1408a;
        C1436i0 c1436i0Mo3069a;
        C1436i0 c1436i0Mo3069a2;
        boolean zM3194d = m3194d();
        ?? r1 = this.f5786a;
        ?? r5 = r1;
        if (!zM3194d) {
            InterfaceC1408a interfaceC1408aMo3071i = r1.mo3071i();
            if (interfaceC1408aMo3071i == null) {
                return;
            }
            InterfaceC1408a interfaceC1408a2 = interfaceC1408aMo3071i.mo3069a().f5793h;
            if (interfaceC1408a2 == null) {
                interfaceC1408a = this.f5793h;
                if (interfaceC1408a != null) {
                    return;
                } else {
                    return;
                }
            }
            boolean zM3194d2 = interfaceC1408a2.mo3069a().m3194d();
            r5 = interfaceC1408a2;
            if (!zM3194d2) {
                interfaceC1408a = this.f5793h;
                if (interfaceC1408a != null || interfaceC1408a.mo3069a().m3194d()) {
                    return;
                }
                InterfaceC1408a interfaceC1408aMo3071i2 = interfaceC1408a.mo3071i();
                if (interfaceC1408aMo3071i2 != null && (c1436i0Mo3069a2 = interfaceC1408aMo3071i2.mo3069a()) != null) {
                    c1436i0Mo3069a2.m3198h();
                }
                InterfaceC1408a interfaceC1408aMo3071i3 = interfaceC1408a.mo3071i();
                r5 = (interfaceC1408aMo3071i3 == null || (c1436i0Mo3069a = interfaceC1408aMo3071i3.mo3069a()) == null) ? 0 : c1436i0Mo3069a.f5793h;
            }
        }
        this.f5793h = r5;
    }
}
