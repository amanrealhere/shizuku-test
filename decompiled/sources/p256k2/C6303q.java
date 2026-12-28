package p256k2;

import androidx.fragment.app.C0436e0;
import aq.C0725b;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7333p;
import mu.C7339v;
import p041c1.C1317b;
import p274l1.C6518c;
import p299m1.AbstractC7044d0;
import p299m1.C7050g0;
import p299m1.C7064p;
import p334o2.C7778i;
import p334o2.C7779j;
import p334o2.C7780k;
import p384q2.C8492a;
import p384q2.C8493b;
import p467u2.C10000a;
import p467u2.C10006g;
import p467u2.C10007h;
import p467u2.C10008i;
import p467u2.C10011l;
import p467u2.C10012m;
import p494v2.C10651l;
import p494v2.C10652m;

/* JADX INFO: renamed from: k2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C6303q extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public static final C6303q f27816H;

    /* JADX INFO: renamed from: L */
    public static final C6303q f27817L;

    /* JADX INFO: renamed from: M */
    public static final C6303q f27818M;

    /* JADX INFO: renamed from: Q */
    public static final C6303q f27819Q;

    /* JADX INFO: renamed from: V1 */
    public static final C6303q f27820V1;

    /* JADX INFO: renamed from: X */
    public static final C6303q f27821X;

    /* JADX INFO: renamed from: Y */
    public static final C6303q f27822Y;

    /* JADX INFO: renamed from: Z */
    public static final C6303q f27823Z;

    /* JADX INFO: renamed from: c */
    public static final C6303q f27824c;

    /* JADX INFO: renamed from: d */
    public static final C6303q f27825d;

    /* JADX INFO: renamed from: e */
    public static final C6303q f27826e;

    /* JADX INFO: renamed from: f */
    public static final C6303q f27827f;

    /* JADX INFO: renamed from: h2 */
    public static final C6303q f27828h2;

    /* JADX INFO: renamed from: i2 */
    public static final C6303q f27829i2;

    /* JADX INFO: renamed from: j2 */
    public static final C6303q f27830j2;

    /* JADX INFO: renamed from: k2 */
    public static final C6303q f27831k2;

    /* JADX INFO: renamed from: l2 */
    public static final C6303q f27832l2;

    /* JADX INFO: renamed from: m2 */
    public static final C6303q f27833m2;

    /* JADX INFO: renamed from: n2 */
    public static final C6303q f27834n2;

    /* JADX INFO: renamed from: o2 */
    public static final C6303q f27835o2;

    /* JADX INFO: renamed from: p2 */
    public static final C6303q f27836p2;

    /* JADX INFO: renamed from: s */
    public static final C6303q f27837s;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f27838b;

    static {
        int i11 = 2;
        f27824c = new C6303q(i11, 0);
        f27825d = new C6303q(i11, 1);
        f27826e = new C6303q(i11, 2);
        f27827f = new C6303q(i11, 3);
        f27837s = new C6303q(i11, 4);
        f27816H = new C6303q(i11, 5);
        f27817L = new C6303q(i11, 6);
        f27818M = new C6303q(i11, 7);
        f27819Q = new C6303q(i11, 8);
        f27821X = new C6303q(i11, 9);
        f27822Y = new C6303q(i11, 10);
        f27823Z = new C6303q(i11, 11);
        f27820V1 = new C6303q(i11, 12);
        f27828h2 = new C6303q(i11, 13);
        f27829i2 = new C6303q(i11, 14);
        f27830j2 = new C6303q(i11, 15);
        f27831k2 = new C6303q(i11, 16);
        f27832l2 = new C6303q(i11, 17);
        f27833m2 = new C6303q(i11, 18);
        f27834n2 = new C6303q(i11, 19);
        f27835o2 = new C6303q(i11, 20);
        f27836p2 = new C6303q(i11, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6303q(int i11, int i12) {
        super(i11);
        this.f27838b = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EnumC6289e enumC6289e;
        int i11 = 0;
        switch (this.f27838b) {
            case 0:
                C1317b c1317b = (C1317b) obj;
                C6285c c6285c = (C6285c) obj2;
                String str = c6285c.f27776a;
                C0725b c0725b = AbstractC6308v.f27866a;
                List list = c6285c.f27777b;
                List list2 = C7339v.f30921a;
                if (list == null) {
                    list = list2;
                }
                C0725b c0725b2 = AbstractC6308v.f27866a;
                Object objM14135a = AbstractC6308v.m14135a(list, c0725b2, c1317b);
                List list3 = c6285c.f27778c;
                if (list3 != null) {
                    list2 = list3;
                }
                return AbstractC7333p.m15771a(str, objM14135a, AbstractC6308v.m14135a(list2, c0725b2, c1317b), AbstractC6308v.m14135a(c6285c.f27779d, c0725b2, c1317b));
            case 1:
                C1317b c1317b2 = (C1317b) obj;
                List list4 = (List) obj2;
                ArrayList arrayList = new ArrayList(list4.size());
                int size = list4.size();
                while (i11 < size) {
                    arrayList.add(AbstractC6308v.m14135a((C6283b) list4.get(i11), AbstractC6308v.f27867b, c1317b2));
                    i11++;
                }
                return arrayList;
            case 2:
                C1317b c1317b3 = (C1317b) obj;
                C6283b c6283b = (C6283b) obj2;
                Object objM14135a2 = c6283b.f27769a;
                if (objM14135a2 instanceof C6299m) {
                    enumC6289e = EnumC6289e.Paragraph;
                } else if (objM14135a2 instanceof C6309w) {
                    enumC6289e = EnumC6289e.Span;
                } else if (objM14135a2 instanceof C6292f0) {
                    enumC6289e = EnumC6289e.VerbatimTts;
                } else if (objM14135a2 instanceof C6290e0) {
                    enumC6289e = EnumC6289e.Url;
                } else if (objM14135a2 instanceof C6293g) {
                    enumC6289e = EnumC6289e.Link;
                } else {
                    enumC6289e = objM14135a2 instanceof C6291f ? EnumC6289e.Clickable : EnumC6289e.String;
                }
                switch (AbstractC6305s.f27862a[enumC6289e.ordinal()]) {
                    case 1:
                        AbstractC6405j.m14276d(objM14135a2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        objM14135a2 = AbstractC6308v.m14135a((C6299m) objM14135a2, AbstractC6308v.f27872g, c1317b3);
                        break;
                    case 2:
                        AbstractC6405j.m14276d(objM14135a2, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        objM14135a2 = AbstractC6308v.m14135a((C6309w) objM14135a2, AbstractC6308v.f27873h, c1317b3);
                        break;
                    case 3:
                        AbstractC6405j.m14276d(objM14135a2, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        objM14135a2 = AbstractC6308v.m14135a((C6292f0) objM14135a2, AbstractC6308v.f27868c, c1317b3);
                        break;
                    case 4:
                        AbstractC6405j.m14276d(objM14135a2, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        objM14135a2 = AbstractC6308v.m14135a((C6290e0) objM14135a2, AbstractC6308v.f27869d, c1317b3);
                        break;
                    case 5:
                        AbstractC6405j.m14276d(objM14135a2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        objM14135a2 = AbstractC6308v.m14135a((C6293g) objM14135a2, AbstractC6308v.f27870e, c1317b3);
                        break;
                    case 6:
                        AbstractC6405j.m14276d(objM14135a2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        objM14135a2 = AbstractC6308v.m14135a((C6291f) objM14135a2, AbstractC6308v.f27871f, c1317b3);
                        break;
                    case 7:
                        C0725b c0725b3 = AbstractC6308v.f27866a;
                        break;
                    default:
                        throw new C0436e0(7);
                }
                return AbstractC7333p.m15771a(enumC6289e, objM14135a2, Integer.valueOf(c6283b.f27770b), Integer.valueOf(c6283b.f27771c), c6283b.f27772d);
            case 3:
                return Float.valueOf(((C10000a) obj2).f40931a);
            case 4:
                C6291f c6291f = (C6291f) obj2;
                String str2 = c6291f.f27787a;
                C0725b c0725b4 = AbstractC6308v.f27866a;
                return AbstractC7333p.m15771a(str2, AbstractC6308v.m14135a(c6291f.f27788b, AbstractC6308v.f27874i, (C1317b) obj));
            case 5:
                long j11 = ((C7064p) obj2).f30212a;
                return j11 == 16 ? Boolean.FALSE : Integer.valueOf(AbstractC7044d0.m15280t(j11));
            case 6:
                return Integer.valueOf(((C7780k) obj2).f32544a);
            case 7:
                C6293g c6293g = (C6293g) obj2;
                String str3 = c6293g.f27790a;
                C0725b c0725b5 = AbstractC6308v.f27866a;
                return AbstractC7333p.m15771a(str3, AbstractC6308v.m14135a(c6293g.f27791b, AbstractC6308v.f27874i, (C1317b) obj));
            case 8:
                C1317b c1317b4 = (C1317b) obj;
                List list5 = ((C8493b) obj2).f36008a;
                ArrayList arrayList2 = new ArrayList(list5.size());
                int size2 = list5.size();
                while (i11 < size2) {
                    arrayList2.add(AbstractC6308v.m14135a((C8492a) list5.get(i11), AbstractC6308v.f27885t, c1317b4));
                    i11++;
                }
                return arrayList2;
            case 9:
                return ((C8492a) obj2).f36006a.toLanguageTag();
            case 10:
                long j12 = ((C6518c) obj2).f28596a;
                if (C6518c.m14520b(j12, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(C6518c.m14522d(j12));
                C0725b c0725b6 = AbstractC6308v.f27866a;
                return AbstractC7333p.m15771a(fValueOf, Float.valueOf(C6518c.m14523e(j12)));
            case 11:
                C1317b c1317b5 = (C1317b) obj;
                C6299m c6299m = (C6299m) obj2;
                C10006g c10006g = new C10006g(c6299m.f27804a);
                C0725b c0725b7 = AbstractC6308v.f27866a;
                C10008i c10008i = new C10008i(c6299m.f27805b);
                Object objM14135a3 = AbstractC6308v.m14135a(new C10651l(c6299m.f27806c), AbstractC6308v.f27882q, c1317b5);
                C10012m c10012m = c6299m.f27807d;
                C10012m c10012m2 = C10012m.f40949c;
                return AbstractC7333p.m15771a(c10006g, c10008i, objM14135a3, AbstractC6308v.m14135a(c10012m, AbstractC6308v.f27877l, c1317b5));
            case 12:
                C1317b c1317b6 = (C1317b) obj;
                C7050g0 c7050g0 = (C7050g0) obj2;
                return AbstractC7333p.m15771a(AbstractC6308v.m14135a(new C7064p(c7050g0.f30177a), AbstractC6308v.f27881p, c1317b6), AbstractC6308v.m14135a(new C6518c(c7050g0.f30178b), AbstractC6308v.f27883r, c1317b6), Float.valueOf(c7050g0.f30179c));
            case 13:
                C1317b c1317b7 = (C1317b) obj;
                C6309w c6309w = (C6309w) obj2;
                C7064p c7064p = new C7064p(c6309w.f27886a.mo19279a());
                C6307u c6307u = AbstractC6308v.f27881p;
                Object objM14135a4 = AbstractC6308v.m14135a(c7064p, c6307u, c1317b7);
                C10651l c10651l = new C10651l(c6309w.f27887b);
                C6307u c6307u2 = AbstractC6308v.f27882q;
                Object objM14135a5 = AbstractC6308v.m14135a(c10651l, c6307u2, c1317b7);
                C7780k c7780k = c6309w.f27888c;
                C7780k c7780k2 = C7780k.f32540b;
                Object objM14135a6 = AbstractC6308v.m14135a(c7780k, AbstractC6308v.f27878m, c1317b7);
                C7778i c7778i = c6309w.f27889d;
                C7779j c7779j = c6309w.f27890e;
                String str4 = c6309w.f27892g;
                Object objM14135a7 = AbstractC6308v.m14135a(new C10651l(c6309w.f27893h), c6307u2, c1317b7);
                Object objM14135a8 = AbstractC6308v.m14135a(c6309w.f27894i, AbstractC6308v.f27879n, c1317b7);
                Object objM14135a9 = AbstractC6308v.m14135a(c6309w.f27895j, AbstractC6308v.f27876k, c1317b7);
                C8493b c8493b = c6309w.f27896k;
                C8493b c8493b2 = C8493b.f36007c;
                Object objM14135a10 = AbstractC6308v.m14135a(c8493b, AbstractC6308v.f27884s, c1317b7);
                Object objM14135a11 = AbstractC6308v.m14135a(new C7064p(c6309w.f27897l), c6307u, c1317b7);
                Object objM14135a12 = AbstractC6308v.m14135a(c6309w.f27898m, AbstractC6308v.f27875j, c1317b7);
                C7050g0 c7050g1 = c6309w.f27899n;
                C7050g0 c7050g2 = C7050g0.f30176d;
                return AbstractC7333p.m15771a(objM14135a4, objM14135a5, objM14135a6, c7778i, c7779j, -1, str4, objM14135a7, objM14135a8, objM14135a9, objM14135a10, objM14135a11, objM14135a12, AbstractC6308v.m14135a(c7050g1, AbstractC6308v.f27880o, c1317b7));
            case 14:
                return Integer.valueOf(((C10007h) obj2).f40943a);
            case 15:
                C10011l c10011l = (C10011l) obj2;
                return AbstractC7333p.m15771a(Float.valueOf(c10011l.f40947a), Float.valueOf(c10011l.f40948b));
            case 16:
                C1317b c1317b8 = (C1317b) obj;
                C10012m c10012m3 = (C10012m) obj2;
                C10651l c10651l2 = new C10651l(c10012m3.f40950a);
                C6307u c6307u3 = AbstractC6308v.f27882q;
                return AbstractC7333p.m15771a(AbstractC6308v.m14135a(c10651l2, c6307u3, c1317b8), AbstractC6308v.m14135a(new C10651l(c10012m3.f40951b), c6307u3, c1317b8));
            case 17:
                C1317b c1317b9 = (C1317b) obj;
                C6282a0 c6282a0 = (C6282a0) obj2;
                C6309w c6309w2 = c6282a0.f27765a;
                C0725b c0725b8 = AbstractC6308v.f27873h;
                return AbstractC7333p.m15771a(AbstractC6308v.m14135a(c6309w2, c0725b8, c1317b9), AbstractC6308v.m14135a(c6282a0.f27766b, c0725b8, c1317b9), AbstractC6308v.m14135a(c6282a0.f27767c, c0725b8, c1317b9), AbstractC6308v.m14135a(c6282a0.f27768d, c0725b8, c1317b9));
            case 18:
                long j13 = ((C6284b0) obj2).f27775a;
                int i12 = C6284b0.f27774c;
                Integer numValueOf = Integer.valueOf((int) (j13 >> 32));
                C0725b c0725b9 = AbstractC6308v.f27866a;
                return AbstractC7333p.m15771a(numValueOf, Integer.valueOf((int) (j13 & SeslTokenColorPrimitives.basic_token_gray_white)));
            case 19:
                long j14 = ((C10651l) obj2).f42532a;
                if (C10651l.m19979a(j14, C10651l.f42531c)) {
                    return Boolean.FALSE;
                }
                Float fValueOf2 = Float.valueOf(C10651l.m19981c(j14));
                C0725b c0725b10 = AbstractC6308v.f27866a;
                return AbstractC7333p.m15771a(fValueOf2, new C10652m(C10651l.m19980b(j14)));
            case 20:
                String str5 = ((C6290e0) obj2).f27786a;
                C0725b c0725b11 = AbstractC6308v.f27866a;
                return str5;
            default:
                String str6 = ((C6292f0) obj2).f27789a;
                C0725b c0725b12 = AbstractC6308v.f27866a;
                return str6;
        }
    }
}
