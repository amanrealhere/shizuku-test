package p450t0;

import kotlin.jvm.internal.AbstractC6405j;
import p002a1.C0007b;
import p131ey.C4410q1;
import p405qu.InterfaceC8702f;
import p516w0.InterfaceC10893b;
import p570y0.C12190c;
import p570y0.C12198k;
import p601z0.C12960a;
import p601z0.C12961b;

/* JADX INFO: renamed from: t0.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9664o0 implements InterfaceC8702f, InterfaceC9689w1 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C9664o0 f39920b = new C9664o0(0);

    /* JADX INFO: renamed from: c */
    public static final C9664o0 f39921c = new C9664o0(1);

    /* JADX INFO: renamed from: d */
    public static final C9664o0 f39922d = new C9664o0(2);

    /* JADX INFO: renamed from: e */
    public static final C9664o0 f39923e = new C9664o0(3);

    /* JADX INFO: renamed from: f */
    public static final C9664o0 f39924f = new C9664o0(4);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39925a;

    public /* synthetic */ C9664o0(int i11) {
        this.f39925a = i11;
    }

    /* JADX INFO: renamed from: b */
    public static final void m18882b(C9664o0 c9664o0) {
        C4410q1 c4410q1;
        InterfaceC10893b interfaceC10893b;
        C12961b c12961b;
        C4410q1 c4410q2 = C9653k1.f39835v;
        do {
            c4410q1 = C9653k1.f39835v;
            interfaceC10893b = (InterfaceC10893b) c4410q1.getValue();
            c12961b = (C12961b) interfaceC10893b;
            C12190c c12190cM21706a = c12961b.f47949c;
            C12960a c12960a = (C12960a) c12190cM21706a.get(c9664o0);
            if (c12960a != null) {
                Object obj = c12960a.f47944a;
                Object obj2 = c12960a.f47945b;
                C12198k c12198k = c12190cM21706a.f46163a;
                C12198k c12198kM21731v = c12198k.m21731v(c9664o0 != null ? c9664o0.hashCode() : 0, 0, c9664o0);
                if (c12198k != c12198kM21731v) {
                    c12190cM21706a = c12198kM21731v == null ? C12190c.f46162c : new C12190c(c12198kM21731v, c12190cM21706a.f46164b - 1);
                }
                C0007b c0007b = C0007b.f31a;
                if (obj != c0007b) {
                    Object obj3 = c12190cM21706a.get(obj);
                    AbstractC6405j.m14275c(obj3);
                    c12190cM21706a = c12190cM21706a.m21706a(obj, new C12960a(((C12960a) obj3).f47944a, obj2));
                }
                if (obj2 != c0007b) {
                    Object obj4 = c12190cM21706a.get(obj2);
                    AbstractC6405j.m14275c(obj4);
                    c12190cM21706a = c12190cM21706a.m21706a(obj2, new C12960a(obj, ((C12960a) obj4).f47945b));
                }
                Object obj5 = obj != c0007b ? c12961b.f47947a : obj2;
                if (obj2 != c0007b) {
                    obj = c12961b.f47948b;
                }
                c12961b = new C12961b(obj5, obj, c12190cM21706a);
            }
            if (interfaceC10893b == c12961b) {
                return;
            }
        } while (!c4410q1.m11856l(interfaceC10893b, c12961b));
    }

    @Override // p450t0.InterfaceC9689w1
    /* JADX INFO: renamed from: a */
    public boolean mo18883a(Object obj, Object obj2) {
        switch (this.f39925a) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return AbstractC6405j.m14274b(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f39925a) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
        }
    }
}
