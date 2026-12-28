package p079d0;

import android.graphics.Typeface;
import android.text.Spannable;
import com.google.protobuf.EnumC1814f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p021ay.AbstractC0878d0;
import p106dy.C4061j;
import p108e0.AbstractC4097b0;
import p108e0.C4094a0;
import p108e0.C4141q;
import p134f0.C4462i;
import p256k2.C6309w;
import p274l1.C6518c;
import p300m2.C7077b;
import p306m8.C7238b;
import p334o2.AbstractC7786q;
import p334o2.C7775f;
import p334o2.C7778i;
import p334o2.C7779j;
import p334o2.C7780k;
import p334o2.C7788s;
import p413r2.C8826c;
import p413r2.C8827d;
import p450t0.C9654l;
import p450t0.C9663o;
import p474u9.AbstractC10326z6;
import p517w1.C10909n;
import p578y9.AbstractC12631sc;
import p592yp.C12820a;

/* JADX INFO: renamed from: d0.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3662o0 extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19706b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19707c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3662o0(int i11, Object obj, Object obj2) {
        super(3);
        this.f19706b = i11;
        this.f19707c = obj;
        this.f19708d = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        switch (this.f19706b) {
            case 0:
                C9663o c9663o = (C9663o) obj2;
                ((Number) obj3).intValue();
                c9663o.m18843Q(-353972293);
                InterfaceC3658m0 interfaceC3658m0Mo10887b = ((InterfaceC3656l0) this.f19707c).mo10887b((C4462i) this.f19708d, c9663o);
                boolean zM18861f = c9663o.m18861f(interfaceC3658m0Mo10887b);
                Object objM18834G = c9663o.m18834G();
                if (zM18861f || objM18834G == C9654l.f39858a) {
                    objM18834G = new C3664p0(interfaceC3658m0Mo10887b);
                    c9663o.m18852Z(objM18834G);
                }
                C3664p0 c3664p0 = (C3664p0) objM18834G;
                c9663o.m18871p(false);
                return c3664p0;
            case 1:
                C10909n c10909n = (C10909n) obj;
                C10909n c10909n2 = (C10909n) obj2;
                long j11 = ((C6518c) obj3).f28596a;
                AbstractC4097b0 abstractC4097b0 = (AbstractC4097b0) this.f19707c;
                if (((Boolean) abstractC4097b0.f21006i2.invoke(c10909n)).booleanValue()) {
                    if (!abstractC4097b0.f21011n2) {
                        if (abstractC4097b0.f21009l2 == null) {
                            abstractC4097b0.f21009l2 = AbstractC10326z6.m19579a(EnumC1814f0.EDITION_MAX_VALUE, 6, null);
                        }
                        abstractC4097b0.f21011n2 = true;
                        AbstractC0878d0.m2345C(abstractC4097b0.m11933j0(), null, null, new C4094a0(abstractC4097b0, null), 3);
                    }
                    AbstractC12631sc.m22157a((C12820a) this.f19708d, c10909n);
                    long jM14525g = C6518c.m14525g(c10909n2.f43472c, j11);
                    C4061j c4061j = abstractC4097b0.f21009l2;
                    if (c4061j != null) {
                        c4061j.mo11473c(new C4141q(jM14525g));
                    }
                }
                return Unit.f28134a;
            default:
                C6309w c6309w = (C6309w) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                Spannable spannable = (Spannable) this.f19707c;
                C8826c c8826c = (C8826c) this.f19708d;
                AbstractC7786q abstractC7786q = c6309w.f27891f;
                C7780k c7780k = c6309w.f27888c;
                if (c7780k == null) {
                    c7780k = C7780k.f32541c;
                }
                C7778i c7778i = c6309w.f27889d;
                int i11 = c7778i != null ? c7778i.f32538a : 0;
                C7779j c7779j = c6309w.f27890e;
                int i12 = c7779j != null ? c7779j.f32539a : 1;
                C8827d c8827d = c8826c.f36817b;
                C7788s c7788sM16454b = ((C7775f) c8827d.f36827e).m16454b(abstractC7786q, c7780k, i11, i12);
                if (c7788sM16454b instanceof C7788s) {
                    Object obj4 = c7788sM16454b.f32555a;
                    AbstractC6405j.m14276d(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj4;
                } else {
                    C7238b c7238b = new C7238b(c7788sM16454b, c8827d.f36820M);
                    c8827d.f36820M = c7238b;
                    Object obj5 = c7238b.f30699d;
                    AbstractC6405j.m14276d(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj5;
                }
                spannable.setSpan(new C7077b(1, typeface), iIntValue, iIntValue2, 33);
                return Unit.f28134a;
        }
    }
}
