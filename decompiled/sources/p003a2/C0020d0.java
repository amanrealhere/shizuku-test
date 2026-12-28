package p003a2;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.foundation.layout.AbstractC0290c;
import com.samsung.android.app.smartcapture.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import lu.InterfaceC6856e;
import p004a3.AbstractC0073a;
import p023b0.C0960d;
import p024b1.C0972b;
import p041c1.AbstractC1327l;
import p041c1.C1323h;
import p041c1.C1324i;
import p041c1.InterfaceC1325j;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p081d2.AbstractC3787q0;
import p081d2.C3790r;
import p106dy.C4061j;
import p108e0.AbstractC4097b0;
import p108e0.C4138p;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4961i;
import p163g0.AbstractC4969m;
import p163g0.AbstractC4978q0;
import p163g0.C4970m0;
import p163g0.C4982s0;
import p163g0.C4986u0;
import p180h0.C5209i;
import p206i0.C5563j0;
import p206i0.C5576q;
import p206i0.C5577r;
import p206i0.C5581v;
import p208i2.AbstractC5613j;
import p208i2.C5614k;
import p274l1.C6518c;
import p382q0.AbstractC8399i;
import p382q0.AbstractC8435r;
import p382q0.AbstractC8454v2;
import p382q0.C8368a3;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9665o1;
import p450t0.InterfaceC9631d1;
import p465u0.C9965b;
import p465u0.C9972f;
import p474u9.AbstractC10084c6;
import p474u9.AbstractC10289w;
import p494v2.C10640a;
import p517w1.C10909n;
import p522w9.AbstractC10990c2;
import p578y9.AbstractC12631sc;
import p592yp.C12820a;

/* JADX INFO: renamed from: a2.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0020d0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f48b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f49c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f50d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0020d0(int i11, Object obj, Object obj2) {
        super(2);
        this.f48b = i11;
        this.f50d = obj;
        this.f49c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i11 = this.f48b;
        C9664o0 c9664o0 = C9654l.f39858a;
        C4516i c4516i = C4516i.f22167a;
        int i12 = 1;
        Unit unit = Unit.f28134a;
        Object obj3 = this.f49c;
        Object obj4 = this.f50d;
        switch (i11) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Boolean bool = (Boolean) ((C0060v) obj4).f122f.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    Function2 function2 = (Function2) obj3;
                    c9663o.m18845S(bool);
                    boolean zM18862g = c9663o.m18862g(zBooleanValue);
                    c9663o.m18843Q(-869707859);
                    if (zBooleanValue) {
                        function2.invoke(c9663o, 0);
                    } else {
                        if (c9663o.f39904k != 0) {
                            C9629d.m18778s("No nodes can be emitted before calling dactivateToEndGroup");
                            throw null;
                        }
                        if (!c9663o.f39892O) {
                            if (zM18862g) {
                                C9665o1 c9665o1 = c9663o.f39883F;
                                int i13 = c9665o1.f39932g;
                                int i14 = c9665o1.f39933h;
                                C9965b c9965b = c9663o.f39889L;
                                c9965b.getClass();
                                c9965b.m19254d(false);
                                c9965b.f40821b.f40818a.m19263g(C9972f.f40847c);
                                C9629d.m18774o(i13, i14, c9663o.f39911r);
                                c9663o.f39883F.m18896m();
                            } else {
                                c9663o.m18837K();
                            }
                        }
                    }
                    c9663o.m18871p(false);
                    if (c9663o.f39917x && c9663o.f39883F.f39934i == c9663o.f39918y) {
                        c9663o.f39918y = -1;
                        c9663o.f39917x = false;
                    }
                    c9663o.m18871p(false);
                }
                return unit;
            case 1:
                ((Number) obj2).intValue();
                AbstractC0015b1.m59c((InterfaceC4519l) obj4, (Function2) obj3, (C9663o) obj, C9629d.m18758P(1));
                return unit;
            case 2:
                ((Number) obj2).intValue();
                AbstractC10084c6.m19334a((InterfaceC4519l) obj4, (Function1) obj3, (C9663o) obj, C9629d.m18758P(1));
                return unit;
            case 3:
                ((Number) obj2).intValue();
                AbstractC3787q0.m11118a((C3790r) obj4, (Function2) obj3, (C9663o) obj, C9629d.m18758P(1));
                return unit;
            case 4:
                long j11 = ((C6518c) obj2).f28596a;
                AbstractC12631sc.m22157a((C12820a) obj4, (C10909n) obj);
                C4061j c4061j = ((AbstractC4097b0) obj3).f21009l2;
                if (c4061j != null) {
                    c4061j.mo11473c(new C4138p(j11));
                }
                return unit;
            case 5:
                C9663o c9663o2 = (C9663o) obj;
                int iIntValue = ((Number) obj2).intValue();
                C5577r c5577r = (C5577r) obj4;
                C5576q c5576q = (C5576q) obj3;
                Object obj5 = c5576q.f25503a;
                if ((iIntValue & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    C5209i c5209i = (C5209i) c5577r.f25509b.invoke();
                    int iMo533d = c5576q.f25505c;
                    if ((iMo533d >= c5209i.m12674c() || !c5209i.m12675d(iMo533d).equals(obj5)) && (iMo533d = c5209i.f24309d.mo533d(obj5)) != -1) {
                        c5576q.f25505c = iMo533d;
                    }
                    int i15 = iMo533d;
                    if (i15 != -1) {
                        c9663o2.m18843Q(-660479623);
                        AbstractC10990c2.m20349a(c5209i, c5577r.f25508a, i15, obj5, c9663o2, 0);
                        c9663o2.m18871p(false);
                    } else {
                        c9663o2.m18843Q(-660272047);
                        c9663o2.m18871p(false);
                    }
                    boolean zM18863h = c9663o2.m18863h(c5576q);
                    Object objM18834G = c9663o2.m18834G();
                    if (zM18863h || objM18834G == c9664o0) {
                        objM18834G = new C0960d(21, c5576q);
                        c9663o2.m18852Z(objM18834G);
                    }
                    C9629d.m18762c(obj5, (Function1) objM18834G, c9663o2);
                }
                return unit;
            case 6:
                return (InterfaceC0037j0) ((Function2) obj3).invoke(new C5581v((C5577r) obj4, (InterfaceC0027f1) obj), new C10640a(((C10640a) obj2).f42514a));
            case 7:
                C9663o c9663o3 = (C9663o) obj;
                C5563j0 c5563j0 = (C5563j0) obj4;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o3.m18879x()) {
                    c9663o3.m18838L();
                } else {
                    c9663o3.m18843Q(-796080049);
                    C1323h c1323h = (C1323h) AbstractC10289w.m19553b(new Object[0], C1323h.f5452d, C1324i.f5456c, c9663o3, 3072, 4);
                    c1323h.f5455c = (InterfaceC1325j) c9663o3.m18866k(AbstractC1327l.f5462a);
                    c9663o3.m18871p(false);
                    c5563j0.f25469b.setValue(c1323h);
                    ((C0972b) obj3).invoke(c5563j0, c9663o3, 0);
                }
                return unit;
            case 8:
                C9663o c9663o4 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o4.m18879x()) {
                    c9663o4.m18838L();
                } else {
                    c9663o4.m18866k(AbstractC3787q0.f20151a);
                    String string = ((Context) c9663o4.m18866k(AbstractC3787q0.f20152b)).getResources().getString(R.string.m3c_dialog);
                    float f11 = AbstractC8399i.f35610a;
                    InterfaceC4519l interfaceC4519lM761i = AbstractC0290c.m761i((InterfaceC4519l) obj4);
                    boolean zM18861f = c9663o4.m18861f(string);
                    Object objM18834G2 = c9663o4.m18834G();
                    if (zM18861f || objM18834G2 == c9664o0) {
                        objM18834G2 = new C5614k(string, i12);
                        c9663o4.m18852Z(objM18834G2);
                    }
                    InterfaceC4519l interfaceC4519lMo11932d = interfaceC4519lM761i.mo11932d(AbstractC5613j.m13123a(c4516i, (Function1) objM18834G2));
                    C0972b c0972b = (C0972b) obj3;
                    InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(C4508a.f22151a, true);
                    int i16 = c9663o4.f39893P;
                    InterfaceC9631d1 interfaceC9631d1M18868m = c9663o4.m18868m();
                    InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lMo11932d, c9663o4);
                    InterfaceC1441k.f5830g.getClass();
                    C1435i c1435i = C1438j.f5799b;
                    c9663o4.m18846T();
                    if (c9663o4.f39892O) {
                        c9663o4.m18867l(c1435i);
                    } else {
                        c9663o4.m18858c0();
                    }
                    C9629d.m18755M(interfaceC0035i0M12398d, C1438j.f5803f, c9663o4);
                    C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o4);
                    C1432h c1432h = C1438j.f5804g;
                    if (c9663o4.f39892O || !AbstractC6405j.m14274b(c9663o4.m18834G(), Integer.valueOf(i16))) {
                        AbstractC0073a.m173y(i16, c9663o4, i16, c1432h);
                    }
                    C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o4);
                    c0972b.invoke(c9663o4, 0);
                    c9663o4.m18871p(true);
                }
                return unit;
            case 9:
                C9663o c9663o5 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o5.m18879x()) {
                    c9663o5.m18838L();
                } else {
                    InterfaceC4519l interfaceC4519lM746d = AbstractC0289b.m746d(AbstractC0290c.m753a(c4516i, AbstractC8435r.f35785c, AbstractC8435r.f35786d), (C4970m0) obj4);
                    Function3 function3 = (Function3) obj3;
                    C4982s0 c4982s0M12409a = AbstractC4978q0.m12409a(AbstractC4961i.f23490e, c9663o5, 54);
                    int i17 = c9663o5.f39893P;
                    InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o5.m18868m();
                    InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(interfaceC4519lM746d, c9663o5);
                    InterfaceC1441k.f5830g.getClass();
                    C1435i c1435i2 = C1438j.f5799b;
                    c9663o5.m18846T();
                    if (c9663o5.f39892O) {
                        c9663o5.m18867l(c1435i2);
                    } else {
                        c9663o5.m18858c0();
                    }
                    C9629d.m18755M(c4982s0M12409a, C1438j.f5803f, c9663o5);
                    C9629d.m18755M(interfaceC9631d1M18868m2, C1438j.f5802e, c9663o5);
                    C1432h c1432h2 = C1438j.f5804g;
                    if (c9663o5.f39892O || !AbstractC6405j.m14274b(c9663o5.m18834G(), Integer.valueOf(i17))) {
                        AbstractC0073a.m173y(i17, c9663o5, i17, c1432h2);
                    }
                    C9629d.m18755M(interfaceC4519lM11936c2, C1438j.f5801d, c9663o5);
                    function3.invoke(C4986u0.f23553a, c9663o5, 6);
                    c9663o5.m18871p(true);
                }
                return unit;
            default:
                C9663o c9663o6 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o6.m18879x()) {
                    c9663o6.m18838L();
                } else {
                    AbstractC8454v2.m17527a(((C8368a3) obj4).f35444j, (Function2) obj3, c9663o6, 0);
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0020d0(Object obj, InterfaceC6856e interfaceC6856e, int i11, int i12) {
        super(2);
        this.f48b = i12;
        this.f50d = obj;
        this.f49c = interfaceC6856e;
    }
}
