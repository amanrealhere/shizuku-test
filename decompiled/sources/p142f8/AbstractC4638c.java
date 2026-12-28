package p142f8;

import android.graphics.PointF;
import android.view.animation.BaseInterpolator;
import java.util.List;
import p031b8.C1078a;
import p031b8.C1079b;
import p031b8.C1080c;
import p031b8.C1081d;
import p031b8.C1082e;
import p031b8.InterfaceC1083f;
import p143f9.C4679l;
import p171g8.C5093c;
import p171g8.EnumC5091a;
import p214i8.C5662a;
import p214i8.C5663b;
import p474u9.AbstractC10218o8;
import p498v7.C10703i;

/* JADX INFO: renamed from: f8.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4638c {

    /* JADX INFO: renamed from: a */
    public static final C4679l f22800a = C4679l.m12128I("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b */
    public static final C4679l f22801b = C4679l.m12128I("k");

    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    /* JADX INFO: renamed from: a */
    public static C1082e m12094a(C5093c c5093c, C10703i c10703i) {
        C1078a c1078a;
        C1079b c1079bM19484b;
        List list;
        C1079b c1079b;
        C1079b c1079b2;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z9 = c5093c.mo12565y() == EnumC5091a.BEGIN_OBJECT;
        if (z9) {
            c5093c.mo12556d();
        }
        C1079b c1079b3 = null;
        C1079b c1079bM19484b2 = null;
        C1080c c1080cM12091a = null;
        InterfaceC1083f interfaceC1083fM12092b = null;
        C1078a c1078a2 = null;
        C1079b c1079bM19484b3 = null;
        C1078a c1078aM19486d = null;
        C1079b c1079bM19484b4 = null;
        C1079b c1079bM19484b5 = null;
        while (c5093c.mo12560l()) {
            switch (c5093c.mo12551F(f22800a)) {
                case 0:
                    c5093c.mo12556d();
                    while (c5093c.mo12560l()) {
                        if (c5093c.mo12551F(f22801b) != 0) {
                            c5093c.mo12552J();
                            c5093c.mo12553L();
                        } else {
                            c1080cM12091a = AbstractC4634a.m12091a(c5093c, c10703i);
                        }
                    }
                    c5093c.mo12558h();
                    c1079bM19484b2 = c1079bM19484b2;
                    break;
                case 1:
                    interfaceC1083fM12092b = AbstractC4634a.m12092b(c5093c, c10703i);
                    break;
                case 2:
                    c1078a2 = new C1078a(4, AbstractC4658r.m12106a(c5093c, c10703i, 1.0f, C4644f.f22814s, false));
                    c1079bM19484b2 = c1079bM19484b2;
                    break;
                case 3:
                    c10703i.m20026a("Lottie doesn't support 3D layers.");
                    c1079bM19484b = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    list = (List) c1079bM19484b.f4851b;
                    if (list.isEmpty()) {
                        c1079b = c1079bM19484b;
                        c1079b2 = c1079bM19484b2;
                        list.add(new C5662a(c10703i, fValueOf, fValueOf, (BaseInterpolator) null, 0.0f, Float.valueOf(c10703i.f42709m)));
                    } else {
                        c1079b = c1079bM19484b;
                        c1079b2 = c1079bM19484b2;
                        if (((C5662a) list.get(0)).f25770b == null) {
                            list.set(0, new C5662a(c10703i, fValueOf, fValueOf, (BaseInterpolator) null, 0.0f, Float.valueOf(c10703i.f42709m)));
                        }
                    }
                    c1079bM19484b2 = c1079b2;
                    c1079b3 = c1079b;
                    break;
                case 4:
                    c1079bM19484b = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    list = (List) c1079bM19484b.f4851b;
                    if (list.isEmpty()) {
                        c1079b = c1079bM19484b;
                        c1079b2 = c1079bM19484b2;
                        list.add(new C5662a(c10703i, fValueOf, fValueOf, (BaseInterpolator) null, 0.0f, Float.valueOf(c10703i.f42709m)));
                    } else {
                        c1079b = c1079bM19484b;
                        c1079b2 = c1079bM19484b2;
                        if (((C5662a) list.get(0)).f25770b == null) {
                            list.set(0, new C5662a(c10703i, fValueOf, fValueOf, (BaseInterpolator) null, 0.0f, Float.valueOf(c10703i.f42709m)));
                        }
                    }
                    c1079bM19484b2 = c1079b2;
                    c1079b3 = c1079b;
                    break;
                case 5:
                    c1078aM19486d = AbstractC10218o8.m19486d(c5093c, c10703i);
                    break;
                case 6:
                    c1079bM19484b4 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    break;
                case 7:
                    c1079bM19484b5 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    break;
                case 8:
                    c1079bM19484b3 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    break;
                case 9:
                    c1079bM19484b2 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    break;
                default:
                    c5093c.mo12552J();
                    c5093c.mo12553L();
                    break;
            }
        }
        C1079b c1079b4 = c1079bM19484b2;
        if (z9) {
            c5093c.mo12558h();
        }
        C1080c c1080c = (c1080cM12091a == null || (c1080cM12091a.mo2686C0() && ((PointF) ((C5662a) c1080cM12091a.f4837a.get(0)).f25770b).equals(0.0f, 0.0f))) ? null : c1080cM12091a;
        if (interfaceC1083fM12092b == null || (!(interfaceC1083fM12092b instanceof C1081d) && interfaceC1083fM12092b.mo2686C0() && ((PointF) ((C5662a) interfaceC1083fM12092b.mo2685A0().get(0)).f25770b).equals(0.0f, 0.0f))) {
            interfaceC1083fM12092b = null;
        }
        C1079b c1079b5 = (c1079b3 == null || (c1079b3.mo2686C0() && ((Float) ((C5662a) ((List) c1079b3.f4851b).get(0)).f25770b).floatValue() == 0.0f)) ? null : c1079b3;
        if (c1078a2 == null) {
            c1078a = null;
        } else {
            if (c1078a2.mo2686C0()) {
                C5663b c5663b = (C5663b) ((C5662a) ((List) c1078a2.f4851b).get(0)).f25770b;
                if (c5663b.f25785a == 1.0f && c5663b.f25786b == 1.0f) {
                    c1078a = null;
                }
            }
            c1078a = c1078a2;
        }
        return new C1082e(c1080c, interfaceC1083fM12092b, c1078a, c1079b5, c1078aM19486d, c1079bM19484b4, c1079bM19484b5, (c1079bM19484b3 == null || (c1079bM19484b3.mo2686C0() && ((Float) ((C5662a) ((List) c1079bM19484b3.f4851b).get(0)).f25770b).floatValue() == 0.0f)) ? null : c1079bM19484b3, (c1079b4 == null || (c1079b4.mo2686C0() && ((Float) ((C5662a) ((List) c1079b4.f4851b).get(0)).f25770b).floatValue() == 0.0f)) ? null : c1079b4);
    }
}
