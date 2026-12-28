package p142f8;

import android.graphics.Color;
import android.view.animation.BaseInterpolator;
import aq.C0726b0;
import java.util.ArrayList;
import p010a9.C0179d;
import p031b8.C1078a;
import p031b8.C1079b;
import p031b8.C1082e;
import p048c8.C1586j;
import p048c8.EnumC1584h;
import p048c8.EnumC1585i;
import p048c8.InterfaceC1578b;
import p087d8.C3963i;
import p087d8.EnumC3961g;
import p087d8.EnumC3962h;
import p115e8.C4206c;
import p143f9.C4679l;
import p171g8.C5093c;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5364g;
import p214i8.C5662a;
import p474u9.AbstractC10218o8;
import p498v7.C10703i;

/* JADX INFO: renamed from: f8.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4660t {

    /* JADX INFO: renamed from: a */
    public static final C4679l f22844a = C4679l.m12128I("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b */
    public static final C4679l f22845b = C4679l.m12128I("d", "a");

    /* JADX INFO: renamed from: c */
    public static final C4679l f22846c = C4679l.m12128I("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:195:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:217:0x0442  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v53 */
    /* JADX WARN: Type inference failed for: r15v56 */
    /* JADX WARN: Type inference failed for: r15v59 */
    /* JADX WARN: Type inference failed for: r15v62 */
    /* JADX WARN: Type inference failed for: r15v63 */
    /* JADX WARN: Type inference failed for: r15v69 */
    /* JADX INFO: renamed from: a */
    public static C3963i m12108a(C5093c c5093c, C10703i c10703i) {
        boolean z9;
        Float f11;
        boolean z11;
        boolean z12;
        C0726b0 c0726b0;
        C1079b c1079b;
        C1079b c1079b2;
        C1079b c1079b3;
        C1079b c1079b4;
        ?? r15;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        EnumC3962h enumC3962h = EnumC3962h.NONE;
        EnumC1584h enumC1584h = EnumC1584h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c5093c.mo12556d();
        boolean z13 = false;
        float fMo12562s = 1.0f;
        EnumC3962h enumC3962h2 = enumC3962h;
        EnumC1584h enumC1584h2 = enumC1584h;
        String strMo12564x = "UNSET";
        float fMo12562s2 = 0.0f;
        float fMo12562s3 = 0.0f;
        float fMo12562s4 = 0.0f;
        float fMo12562s5 = 0.0f;
        float fMo12562s6 = 0.0f;
        boolean z14 = false;
        int iM12856c = 0;
        int iM12856c2 = 0;
        int color = 0;
        boolean zMo12561r = false;
        long jMo12563t = 0;
        long jMo12563t2 = -1;
        String strMo12564x2 = null;
        C1078a c1078a = null;
        C0726b0 c0726b1 = null;
        C1082e c1082e = null;
        EnumC3961g enumC3961g = null;
        String strMo12564x3 = null;
        C4206c c4206c = null;
        C0179d c0179d = null;
        C1079b c1079bM19484b = null;
        while (c5093c.mo12560l()) {
            C0726b0 c0726b2 = null;
            c1078a = c1078a;
            int i11 = 2;
            c0726b1 = c0726b1;
            boolean z15 = true;
            switch (c5093c.mo12551F(f22844a)) {
                case 0:
                    f11 = fValueOf;
                    strMo12564x = c5093c.mo12564x();
                    fValueOf = f11;
                    break;
                case 1:
                    f11 = fValueOf;
                    jMo12563t = c5093c.mo12563t();
                    z13 = z13;
                    fValueOf = f11;
                    break;
                case 2:
                    f11 = fValueOf;
                    strMo12564x3 = c5093c.mo12564x();
                    fValueOf = f11;
                    break;
                case 3:
                    f11 = fValueOf;
                    z11 = z13;
                    int iMo12563t = c5093c.mo12563t();
                    enumC3961g = EnumC3961g.UNKNOWN;
                    if (iMo12563t < enumC3961g.ordinal()) {
                        enumC3961g = EnumC3961g.values()[iMo12563t];
                    }
                    z13 = z11;
                    fValueOf = f11;
                    break;
                case 4:
                    f11 = fValueOf;
                    jMo12563t2 = c5093c.mo12563t();
                    fValueOf = f11;
                    break;
                case 5:
                    f11 = fValueOf;
                    z13 = z13;
                    iM12856c = (int) (AbstractC5364g.m12856c() * c5093c.mo12563t());
                    fValueOf = f11;
                    break;
                case 6:
                    f11 = fValueOf;
                    z13 = z13;
                    iM12856c2 = (int) (AbstractC5364g.m12856c() * c5093c.mo12563t());
                    fValueOf = f11;
                    break;
                case 7:
                    f11 = fValueOf;
                    color = Color.parseColor(c5093c.mo12564x());
                    fValueOf = f11;
                    break;
                case 8:
                    f11 = fValueOf;
                    c1082e = AbstractC4638c.m12094a(c5093c, c10703i);
                    fValueOf = f11;
                    break;
                case 9:
                    f11 = fValueOf;
                    z11 = z13;
                    int iMo12563t2 = c5093c.mo12563t();
                    if (iMo12563t2 >= EnumC3962h.values().length) {
                        c10703i.m20026a("Unsupported matte type: " + iMo12563t2);
                    } else {
                        enumC3962h2 = EnumC3962h.values()[iMo12563t2];
                        int i12 = AbstractC4659s.f22843a[enumC3962h2.ordinal()];
                        if (i12 == 1) {
                            c10703i.m20026a("Unsupported matte type: Luma");
                        } else if (i12 == 2) {
                            c10703i.m20026a("Unsupported matte type: Luma Inverted");
                        }
                        c10703i.f42711o++;
                    }
                    z13 = z11;
                    fValueOf = f11;
                    break;
                case 10:
                    boolean z16 = z13;
                    c5093c.mo12555a();
                    while (c5093c.mo12560l()) {
                        c5093c.mo12556d();
                        boolean zMo12561r2 = z16;
                        C1078a c1078a2 = null;
                        EnumC1585i enumC1585i = null;
                        C1078a c1078aM19486d = null;
                        while (c5093c.mo12560l()) {
                            String strM12570X = c5093c.m12570X();
                            strM12570X.getClass();
                            switch (strM12570X) {
                                case "o":
                                    z12 = false;
                                    c1078aM19486d = AbstractC10218o8.m19486d(c5093c, c10703i);
                                    break;
                                case "pt":
                                    z12 = false;
                                    c1078a2 = new C1078a(5, AbstractC4658r.m12106a(c5093c, c10703i, AbstractC5364g.m12856c(), C4635a0.f22795a, false));
                                    break;
                                case "inv":
                                    zMo12561r2 = c5093c.mo12561r();
                                    z12 = false;
                                    break;
                                case "mode":
                                    String strMo12564x4 = c5093c.mo12564x();
                                    strMo12564x4.getClass();
                                    switch (strMo12564x4) {
                                        case "a":
                                            enumC1585i = EnumC1585i.MASK_MODE_ADD;
                                            break;
                                        case "i":
                                            c10703i.m20026a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            enumC1585i = EnumC1585i.MASK_MODE_INTERSECT;
                                            break;
                                        case "n":
                                            enumC1585i = EnumC1585i.MASK_MODE_NONE;
                                            break;
                                        case "s":
                                            enumC1585i = EnumC1585i.MASK_MODE_SUBTRACT;
                                            break;
                                        default:
                                            AbstractC5359b.m12837b("Unknown mask mode " + strM12570X + ". Defaulting to Add.");
                                            enumC1585i = EnumC1585i.MASK_MODE_ADD;
                                            break;
                                    }
                                    z12 = false;
                                    break;
                                default:
                                    c5093c.mo12553L();
                                    z12 = false;
                                    break;
                            }
                            z16 = z12;
                            fValueOf = fValueOf;
                        }
                        c5093c.mo12558h();
                        arrayList.add(new C1586j(enumC1585i, c1078a2, c1078aM19486d, zMo12561r2));
                        fValueOf = fValueOf;
                    }
                    f11 = fValueOf;
                    z11 = z16;
                    c10703i.f42711o += arrayList.size();
                    c5093c.mo12557e();
                    z13 = z11;
                    fValueOf = f11;
                    break;
                case 11:
                    boolean z17 = z13;
                    c5093c.mo12555a();
                    while (c5093c.mo12560l()) {
                        InterfaceC1578b interfaceC1578bM12095a = AbstractC4646g.m12095a(c5093c, c10703i);
                        if (interfaceC1578bM12095a != null) {
                            arrayList2.add(interfaceC1578bM12095a);
                        }
                    }
                    c5093c.mo12557e();
                    f11 = fValueOf;
                    z11 = z17;
                    z13 = z11;
                    fValueOf = f11;
                    break;
                case 12:
                    c5093c.mo12556d();
                    c0726b1 = c0726b1;
                    while (c5093c.mo12560l()) {
                        int iMo12551F = c5093c.mo12551F(f22845b);
                        if (iMo12551F == 0) {
                            c1078a = new C1078a(6, AbstractC4658r.m12106a(c5093c, c10703i, AbstractC5364g.m12856c(), C4648h.f22818a, false));
                            c0726b2 = null;
                        } else if (iMo12551F != 1) {
                            c5093c.mo12552J();
                            c5093c.mo12553L();
                        } else {
                            c5093c.mo12555a();
                            if (c5093c.mo12560l()) {
                                C4679l c4679l = AbstractC4636b.f22797a;
                                c5093c.mo12556d();
                                C0726b0 c0726b3 = c0726b2;
                                while (c5093c.mo12560l()) {
                                    if (c5093c.mo12551F(AbstractC4636b.f22797a) != 0) {
                                        c5093c.mo12552J();
                                        c5093c.mo12553L();
                                    } else {
                                        c5093c.mo12556d();
                                        Object objM19483a = c0726b2;
                                        Object objM19483a2 = objM19483a;
                                        Object objM19484b = objM19483a2;
                                        Object objM19484b2 = objM19484b;
                                        while (c5093c.mo12560l()) {
                                            int iMo12551F2 = c5093c.mo12551F(AbstractC4636b.f22798b);
                                            if (iMo12551F2 == 0) {
                                                objM19483a = AbstractC10218o8.m19483a(c5093c, c10703i);
                                            } else if (iMo12551F2 == 1) {
                                                objM19483a2 = AbstractC10218o8.m19483a(c5093c, c10703i);
                                            } else if (iMo12551F2 == 2) {
                                                objM19484b = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                                            } else if (iMo12551F2 != 3) {
                                                c5093c.mo12552J();
                                                c5093c.mo12553L();
                                            } else {
                                                objM19484b2 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                                            }
                                        }
                                        c5093c.mo12558h();
                                        c0726b3 = new C0726b0(objM19483a, objM19483a2, objM19484b, objM19484b2, 1);
                                    }
                                }
                                c5093c.mo12558h();
                                if (c0726b3 == null) {
                                    c0726b0 = c0726b2;
                                    c0726b1 = new C0726b0(c0726b0, c0726b0, c0726b0, c0726b0, 1);
                                } else {
                                    c0726b0 = c0726b2;
                                    c0726b1 = c0726b3;
                                }
                            } else {
                                c0726b0 = c0726b2;
                            }
                            while (c5093c.mo12560l()) {
                                c5093c.mo12553L();
                            }
                            c5093c.mo12557e();
                            c0726b2 = c0726b0;
                        }
                    }
                    c5093c.mo12558h();
                    z13 = false;
                    c1078a = c1078a;
                    break;
                case 13:
                    c5093c.mo12555a();
                    ArrayList arrayList3 = new ArrayList();
                    while (c5093c.mo12560l()) {
                        c5093c.mo12556d();
                        while (c5093c.mo12560l()) {
                            int iMo12551F3 = c5093c.mo12551F(f22846c);
                            if (iMo12551F3 == 0) {
                                int iMo12563t3 = c5093c.mo12563t();
                                if (iMo12563t3 == 29) {
                                    C4679l c4679l2 = AbstractC4640d.f22803a;
                                    c4206c = null;
                                    while (c5093c.mo12560l()) {
                                        if (c5093c.mo12551F(AbstractC4640d.f22803a) != 0) {
                                            c5093c.mo12552J();
                                            c5093c.mo12553L();
                                        } else {
                                            c5093c.mo12555a();
                                            while (c5093c.mo12560l()) {
                                                c5093c.mo12556d();
                                                boolean z18 = z13;
                                                C4206c c4206c2 = null;
                                                while (c5093c.mo12560l()) {
                                                    int iMo12551F4 = c5093c.mo12551F(AbstractC4640d.f22804b);
                                                    if (iMo12551F4 == 0) {
                                                        z18 = c5093c.mo12563t() == 0 ? z15 : false;
                                                    } else if (iMo12551F4 != z15) {
                                                        c5093c.mo12552J();
                                                        c5093c.mo12553L();
                                                    } else if (z18) {
                                                        c4206c2 = new C4206c(i11, AbstractC10218o8.m19484b(c5093c, c10703i, z15));
                                                    } else {
                                                        c5093c.mo12553L();
                                                    }
                                                }
                                                c5093c.mo12558h();
                                                if (c4206c2 != null) {
                                                    c4206c = c4206c2;
                                                }
                                                z13 = false;
                                            }
                                            c5093c.mo12557e();
                                            z13 = false;
                                        }
                                    }
                                } else if (iMo12563t3 == 25) {
                                    C4649i c4649i = new C4649i();
                                    while (c5093c.mo12560l()) {
                                        if (c5093c.mo12551F(C4649i.f22820f) != 0) {
                                            c5093c.mo12552J();
                                            c5093c.mo12553L();
                                        } else {
                                            c5093c.mo12555a();
                                            while (c5093c.mo12560l()) {
                                                c5093c.mo12556d();
                                                String strMo12564x5 = "";
                                                while (c5093c.mo12560l()) {
                                                    int iMo12551F5 = c5093c.mo12551F(C4649i.f22821g);
                                                    if (iMo12551F5 == 0) {
                                                        strMo12564x5 = c5093c.mo12564x();
                                                    } else if (iMo12551F5 == z15) {
                                                        strMo12564x5.getClass();
                                                        switch (strMo12564x5.hashCode()) {
                                                            case 353103893:
                                                                if (!strMo12564x5.equals("Distance")) {
                                                                    r15 = -1;
                                                                } else {
                                                                    r15 = 0;
                                                                }
                                                                break;
                                                            case 397447147:
                                                                if (!strMo12564x5.equals("Opacity")) {
                                                                    r15 = -1;
                                                                } else {
                                                                    r15 = z15;
                                                                }
                                                                break;
                                                            case 1041377119:
                                                                if (!strMo12564x5.equals("Direction")) {
                                                                    r15 = -1;
                                                                } else {
                                                                    r15 = i11;
                                                                }
                                                                break;
                                                            case 1379387491:
                                                                if (!strMo12564x5.equals("Shadow Color")) {
                                                                    r15 = -1;
                                                                } else {
                                                                    r15 = 3;
                                                                }
                                                                break;
                                                            case 1383710113:
                                                                if (!strMo12564x5.equals("Softness")) {
                                                                    r15 = -1;
                                                                } else {
                                                                    r15 = 4;
                                                                }
                                                                break;
                                                            default:
                                                                r15 = -1;
                                                                break;
                                                        }
                                                        switch (r15) {
                                                            case 0:
                                                                c4649i.f22825d = AbstractC10218o8.m19484b(c5093c, c10703i, z15);
                                                                break;
                                                            case 1:
                                                                c4649i.f22823b = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                                                                break;
                                                            case 2:
                                                                c4649i.f22824c = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                                                                break;
                                                            case 3:
                                                                c4649i.f22822a = AbstractC10218o8.m19483a(c5093c, c10703i);
                                                                break;
                                                            case 4:
                                                                c4649i.f22826e = AbstractC10218o8.m19484b(c5093c, c10703i, z15);
                                                                break;
                                                            default:
                                                                c5093c.mo12553L();
                                                                break;
                                                        }
                                                    } else {
                                                        c5093c.mo12552J();
                                                        c5093c.mo12553L();
                                                    }
                                                    i11 = 2;
                                                }
                                                c5093c.mo12558h();
                                                i11 = 2;
                                            }
                                            c5093c.mo12557e();
                                            i11 = 2;
                                        }
                                    }
                                    C1078a c1078a3 = c4649i.f22822a;
                                    c0179d = (c1078a3 == null || (c1079b = c4649i.f22823b) == null || (c1079b2 = c4649i.f22824c) == null || (c1079b3 = c4649i.f22825d) == null || (c1079b4 = c4649i.f22826e) == null) ? null : new C0179d(c1078a3, c1079b, c1079b2, c1079b3, c1079b4, 5);
                                }
                            } else if (iMo12551F3 != z15) {
                                c5093c.mo12552J();
                                c5093c.mo12553L();
                            } else {
                                arrayList3.add(c5093c.mo12564x());
                            }
                            z13 = false;
                            i11 = 2;
                            z15 = true;
                        }
                        c5093c.mo12558h();
                        z13 = false;
                        i11 = 2;
                        z15 = true;
                    }
                    c5093c.mo12557e();
                    c10703i.m20026a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    z13 = false;
                    break;
                case 14:
                    fMo12562s = (float) c5093c.mo12562s();
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 15:
                    fMo12562s6 = (float) c5093c.mo12562s();
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 16:
                    fMo12562s4 = (float) (c5093c.mo12562s() * ((double) AbstractC5364g.m12856c()));
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 17:
                    fMo12562s5 = (float) (c5093c.mo12562s() * ((double) AbstractC5364g.m12856c()));
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 18:
                    fMo12562s2 = (float) c5093c.mo12562s();
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 19:
                    fMo12562s3 = (float) c5093c.mo12562s();
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 20:
                    c1079bM19484b = AbstractC10218o8.m19484b(c5093c, c10703i, z13);
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 21:
                    strMo12564x2 = c5093c.mo12564x();
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 22:
                    zMo12561r = c5093c.mo12561r();
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 23:
                    z14 = c5093c.mo12563t() == 1 ? true : z13;
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                case 24:
                    int iMo12563t4 = c5093c.mo12563t();
                    if (iMo12563t4 >= EnumC1584h.values().length) {
                        c10703i.m20026a("Unsupported Blend Mode: " + iMo12563t4);
                        enumC1584h2 = EnumC1584h.NORMAL;
                    } else {
                        enumC1584h2 = EnumC1584h.values()[iMo12563t4];
                    }
                    c1078a = c1078a;
                    c0726b1 = c0726b1;
                    break;
                default:
                    c5093c.mo12552J();
                    c5093c.mo12553L();
                    f11 = fValueOf;
                    z11 = z13;
                    z13 = z11;
                    fValueOf = f11;
                    break;
            }
        }
        Float f12 = fValueOf;
        C1078a c1078a4 = c1078a;
        C0726b0 c0726b4 = c0726b1;
        c5093c.mo12558h();
        ArrayList arrayList4 = new ArrayList();
        if (fMo12562s2 > 0.0f) {
            z9 = z14;
            arrayList4.add(new C5662a(c10703i, f12, f12, (BaseInterpolator) null, 0.0f, Float.valueOf(fMo12562s2)));
        } else {
            z9 = z14;
        }
        if (fMo12562s3 <= 0.0f) {
            fMo12562s3 = c10703i.f42709m;
        }
        arrayList4.add(new C5662a(c10703i, fValueOf2, fValueOf2, (BaseInterpolator) null, fMo12562s2, Float.valueOf(fMo12562s3)));
        arrayList4.add(new C5662a(c10703i, f12, f12, (BaseInterpolator) null, fMo12562s3, Float.valueOf(Float.MAX_VALUE)));
        if (strMo12564x.endsWith(".ai") || "ai".equals(strMo12564x2)) {
            c10703i.m20026a("Convert your Illustrator layers to shape layers.");
        }
        if (z9) {
            if (c1082e == null) {
                c1082e = new C1082e();
            }
            C1082e c1082e2 = c1082e;
            c1082e2.f4849j = z9;
            c1082e = c1082e2;
        }
        return new C3963i(arrayList2, c10703i, strMo12564x, jMo12563t, enumC3961g, jMo12563t2, strMo12564x3, arrayList, c1082e, iM12856c, iM12856c2, color, fMo12562s, fMo12562s6, fMo12562s4, fMo12562s5, c1078a4, c0726b4, arrayList4, enumC3962h2, c1079bM19484b, zMo12561r, c4206c, c0179d, enumC1584h2);
    }
}
