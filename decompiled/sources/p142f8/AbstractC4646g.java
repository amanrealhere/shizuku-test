package p142f8;

import android.graphics.Path;
import androidx.datastore.preferences.protobuf.C0374l;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import p031b8.C1078a;
import p031b8.C1079b;
import p031b8.C1082e;
import p031b8.InterfaceC1083f;
import p048c8.C1577a;
import p048c8.C1580d;
import p048c8.C1581e;
import p048c8.C1588l;
import p048c8.C1590n;
import p048c8.C1591o;
import p048c8.C1592p;
import p048c8.C1594r;
import p048c8.C1595s;
import p048c8.C1596t;
import p048c8.C1600x;
import p048c8.EnumC1582f;
import p048c8.EnumC1587k;
import p048c8.EnumC1589m;
import p048c8.EnumC1598v;
import p048c8.EnumC1599w;
import p048c8.EnumC1601y;
import p048c8.InterfaceC1578b;
import p143f9.C4679l;
import p171g8.C5093c;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5364g;
import p214i8.C5662a;
import p474u9.AbstractC10218o8;
import p498v7.C10703i;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f8.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4646g {

    /* JADX INFO: renamed from: a */
    public static final C4679l f22817a = C4679l.m12128I("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:429:0x072a A[LOOP:1: B:427:0x0724->B:429:0x072a, LOOP_END] */
    /* JADX INFO: renamed from: a */
    public static InterfaceC1578b m12095a(C5093c c5093c, C10703i c10703i) throws C0374l, EOFException {
        String strMo12564x;
        InterfaceC1578b c1577a;
        InterfaceC1578b c1594r;
        InterfaceC1578b c1580d;
        InterfaceC1578b c1595s;
        EnumC1601y enumC1601y;
        c5093c.mo12556d();
        int iMo12563t = 2;
        while (true) {
            if (!c5093c.mo12560l()) {
                strMo12564x = null;
                break;
            }
            int iMo12551F = c5093c.mo12551F(f22817a);
            if (iMo12551F == 0) {
                strMo12564x = c5093c.mo12564x();
                break;
            }
            if (iMo12551F != 1) {
                c5093c.mo12552J();
                c5093c.mo12553L();
            } else {
                iMo12563t = c5093c.mo12563t();
            }
        }
        if (strMo12564x == null) {
            return null;
        }
        boolean zMo12561r = false;
        switch (strMo12564x) {
            case "el":
                C4679l c4679l = AbstractC4642e.f22806a;
                boolean z9 = iMo12563t == 3;
                boolean zMo12561r2 = false;
                String strMo12564x2 = null;
                InterfaceC1083f interfaceC1083fM12092b = null;
                C1078a c1078aM19487e = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F2 = c5093c.mo12551F(AbstractC4642e.f22806a);
                    if (iMo12551F2 == 0) {
                        strMo12564x2 = c5093c.mo12564x();
                    } else if (iMo12551F2 == 1) {
                        interfaceC1083fM12092b = AbstractC4634a.m12092b(c5093c, c10703i);
                    } else if (iMo12551F2 == 2) {
                        c1078aM19487e = AbstractC10218o8.m19487e(c5093c, c10703i);
                    } else if (iMo12551F2 == 3) {
                        zMo12561r2 = c5093c.mo12561r();
                    } else if (iMo12551F2 != 4) {
                        c5093c.mo12552J();
                        c5093c.mo12553L();
                    } else {
                        z9 = c5093c.mo12563t() == 3;
                    }
                }
                c1577a = new C1577a(strMo12564x2, interfaceC1083fM12092b, c1078aM19487e, z9, zMo12561r2);
                c1594r = c1577a;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "fl":
                C4679l c4679l2 = AbstractC4637b0.f22799a;
                int iMo12563t2 = 1;
                boolean zMo12561r3 = false;
                boolean zMo12561r4 = false;
                C1078a c1078a = null;
                String strMo12564x3 = null;
                C1078a c1078aM19483a = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F3 = c5093c.mo12551F(AbstractC4637b0.f22799a);
                    if (iMo12551F3 == 0) {
                        strMo12564x3 = c5093c.mo12564x();
                    } else if (iMo12551F3 == 1) {
                        c1078aM19483a = AbstractC10218o8.m19483a(c5093c, c10703i);
                    } else if (iMo12551F3 == 2) {
                        c1078a = AbstractC10218o8.m19486d(c5093c, c10703i);
                    } else if (iMo12551F3 == 3) {
                        zMo12561r3 = c5093c.mo12561r();
                    } else if (iMo12551F3 == 4) {
                        iMo12563t2 = c5093c.mo12563t();
                    } else if (iMo12551F3 != 5) {
                        c5093c.mo12552J();
                        c5093c.mo12553L();
                    } else {
                        zMo12561r4 = c5093c.mo12561r();
                    }
                }
                if (c1078a == null) {
                    c1078a = new C1078a(2, Collections.singletonList(new C5662a(100)));
                }
                c1594r = new C1594r(strMo12564x3, zMo12561r3, iMo12563t2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c1078aM19483a, c1078a, zMo12561r4);
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "gf":
                C4679l c4679l3 = AbstractC4653m.f22832a;
                Path.FillType fillType = Path.FillType.WINDING;
                boolean zMo12561r5 = false;
                C1078a c1078a2 = null;
                String strMo12564x4 = null;
                EnumC1582f enumC1582f = null;
                C1078a c1078aM19485c = null;
                C1078a c1078aM19487e2 = null;
                C1078a c1078aM19487e3 = null;
                while (c5093c.mo12560l()) {
                    switch (c5093c.mo12551F(AbstractC4653m.f22832a)) {
                        case 0:
                            strMo12564x4 = c5093c.mo12564x();
                            break;
                        case 1:
                            c5093c.mo12556d();
                            int iMo12563t3 = -1;
                            while (c5093c.mo12560l()) {
                                int iMo12551F4 = c5093c.mo12551F(AbstractC4653m.f22833b);
                                if (iMo12551F4 == 0) {
                                    iMo12563t3 = c5093c.mo12563t();
                                } else if (iMo12551F4 != 1) {
                                    c5093c.mo12552J();
                                    c5093c.mo12553L();
                                } else {
                                    c1078aM19485c = AbstractC10218o8.m19485c(c5093c, c10703i, iMo12563t3);
                                }
                            }
                            c5093c.mo12558h();
                            break;
                        case 2:
                            c1078a2 = AbstractC10218o8.m19486d(c5093c, c10703i);
                            break;
                        case 3:
                            enumC1582f = c5093c.mo12563t() == 1 ? EnumC1582f.LINEAR : EnumC1582f.RADIAL;
                            break;
                        case 4:
                            c1078aM19487e2 = AbstractC10218o8.m19487e(c5093c, c10703i);
                            break;
                        case 5:
                            c1078aM19487e3 = AbstractC10218o8.m19487e(c5093c, c10703i);
                            break;
                        case 6:
                            fillType = c5093c.mo12563t() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zMo12561r5 = c5093c.mo12561r();
                            break;
                        default:
                            c5093c.mo12552J();
                            c5093c.mo12553L();
                            break;
                    }
                }
                if (c1078a2 == null) {
                    c1078a2 = new C1078a(2, Collections.singletonList(new C5662a(100)));
                }
                c1580d = new C1580d(strMo12564x4, enumC1582f, fillType, c1078aM19485c, c1078a2, c1078aM19487e2, c1078aM19487e3, zMo12561r5);
                c1594r = c1580d;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "gr":
                C4679l c4679l4 = AbstractC4639c0.f22802a;
                ArrayList arrayList = new ArrayList();
                String strMo12564x5 = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F5 = c5093c.mo12551F(AbstractC4639c0.f22802a);
                    if (iMo12551F5 == 0) {
                        strMo12564x5 = c5093c.mo12564x();
                    } else if (iMo12551F5 == 1) {
                        zMo12561r = c5093c.mo12561r();
                    } else if (iMo12551F5 != 2) {
                        c5093c.mo12553L();
                    } else {
                        c5093c.mo12555a();
                        while (c5093c.mo12560l()) {
                            InterfaceC1578b interfaceC1578bM12095a = m12095a(c5093c, c10703i);
                            if (interfaceC1578bM12095a != null) {
                                arrayList.add(interfaceC1578bM12095a);
                            }
                        }
                        c5093c.mo12557e();
                    }
                }
                c1595s = new C1595s(strMo12564x5, arrayList, zMo12561r);
                c1594r = c1595s;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "gs":
                C4679l c4679l5 = AbstractC4654n.f22834a;
                ArrayList arrayList2 = new ArrayList();
                boolean zMo12561r6 = false;
                float fMo12562s = 0.0f;
                C1078a c1078a3 = null;
                String strMo12564x6 = null;
                EnumC1582f enumC1582f2 = null;
                C1078a c1078aM19485c2 = null;
                C1078a c1078aM19487e4 = null;
                C1078a c1078aM19487e5 = null;
                C1079b c1079bM19484b = null;
                EnumC1598v enumC1598v = null;
                EnumC1599w enumC1599w = null;
                C1079b c1079b = null;
                while (c5093c.mo12560l()) {
                    switch (c5093c.mo12551F(AbstractC4654n.f22834a)) {
                        case 0:
                            strMo12564x6 = c5093c.mo12564x();
                            break;
                        case 1:
                            c5093c.mo12556d();
                            int iMo12563t4 = -1;
                            while (c5093c.mo12560l()) {
                                int iMo12551F6 = c5093c.mo12551F(AbstractC4654n.f22835b);
                                if (iMo12551F6 == 0) {
                                    iMo12563t4 = c5093c.mo12563t();
                                } else if (iMo12551F6 != 1) {
                                    c5093c.mo12552J();
                                    c5093c.mo12553L();
                                } else {
                                    c1078aM19485c2 = AbstractC10218o8.m19485c(c5093c, c10703i, iMo12563t4);
                                }
                            }
                            c5093c.mo12558h();
                            break;
                        case 2:
                            c1078a3 = AbstractC10218o8.m19486d(c5093c, c10703i);
                            break;
                        case 3:
                            enumC1582f2 = c5093c.mo12563t() == 1 ? EnumC1582f.LINEAR : EnumC1582f.RADIAL;
                            break;
                        case 4:
                            c1078aM19487e4 = AbstractC10218o8.m19487e(c5093c, c10703i);
                            break;
                        case 5:
                            c1078aM19487e5 = AbstractC10218o8.m19487e(c5093c, c10703i);
                            break;
                        case 6:
                            c1079bM19484b = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                            break;
                        case 7:
                            enumC1598v = EnumC1598v.values()[c5093c.mo12563t() - 1];
                            break;
                        case 8:
                            enumC1599w = EnumC1599w.values()[c5093c.mo12563t() - 1];
                            break;
                        case 9:
                            fMo12562s = (float) c5093c.mo12562s();
                            break;
                        case 10:
                            zMo12561r6 = c5093c.mo12561r();
                            break;
                        case 11:
                            c5093c.mo12555a();
                            while (c5093c.mo12560l()) {
                                c5093c.mo12556d();
                                String strMo12564x7 = null;
                                C1079b c1079bM19484b2 = null;
                                while (c5093c.mo12560l()) {
                                    int iMo12551F7 = c5093c.mo12551F(AbstractC4654n.f22836c);
                                    if (iMo12551F7 == 0) {
                                        strMo12564x7 = c5093c.mo12564x();
                                    } else if (iMo12551F7 != 1) {
                                        c5093c.mo12552J();
                                        c5093c.mo12553L();
                                    } else {
                                        c1079bM19484b2 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                                    }
                                }
                                c5093c.mo12558h();
                                if (strMo12564x7.equals("o")) {
                                    c1079b = c1079bM19484b2;
                                } else if (strMo12564x7.equals("d") || strMo12564x7.equals("g")) {
                                    arrayList2.add(c1079bM19484b2);
                                }
                            }
                            c5093c.mo12557e();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((C1079b) arrayList2.get(0));
                            }
                            break;
                        default:
                            c5093c.mo12552J();
                            c5093c.mo12553L();
                            break;
                    }
                }
                if (c1078a3 == null) {
                    c1078a3 = new C1078a(2, Collections.singletonList(new C5662a(100)));
                }
                c1580d = new C1581e(strMo12564x6, enumC1582f2, c1078aM19485c2, c1078a3, c1078aM19487e4, c1078aM19487e5, c1079bM19484b, enumC1598v, enumC1599w, fMo12562s, arrayList2, c1079b, zMo12561r6);
                c1594r = c1580d;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "mm":
                C4679l c4679l6 = AbstractC4662v.f22851a;
                EnumC1587k enumC1587k = null;
                String strMo12564x8 = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F8 = c5093c.mo12551F(AbstractC4662v.f22851a);
                    if (iMo12551F8 == 0) {
                        strMo12564x8 = c5093c.mo12564x();
                    } else if (iMo12551F8 == 1) {
                        int iMo12563t5 = c5093c.mo12563t();
                        if (iMo12563t5 == 1) {
                            enumC1587k = EnumC1587k.MERGE;
                        } else if (iMo12563t5 == 2) {
                            enumC1587k = EnumC1587k.ADD;
                        } else if (iMo12563t5 == 3) {
                            enumC1587k = EnumC1587k.SUBTRACT;
                        } else if (iMo12563t5 != 4) {
                            enumC1587k = iMo12563t5 != 5 ? EnumC1587k.MERGE : EnumC1587k.EXCLUDE_INTERSECTIONS;
                        } else {
                            enumC1587k = EnumC1587k.INTERSECT;
                        }
                    } else if (iMo12551F8 != 2) {
                        c5093c.mo12552J();
                        c5093c.mo12553L();
                    } else {
                        zMo12561r = c5093c.mo12561r();
                    }
                }
                C1588l c1588l = new C1588l(strMo12564x8, enumC1587k, zMo12561r);
                c10703i.m20026a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                c1594r = c1588l;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "rc":
                C4679l c4679l7 = AbstractC4664x.f22853a;
                boolean zMo12561r7 = false;
                String strMo12564x9 = null;
                InterfaceC1083f interfaceC1083fM12092b2 = null;
                C1078a c1078aM19487e6 = null;
                C1079b c1079bM19484b3 = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F9 = c5093c.mo12551F(AbstractC4664x.f22853a);
                    if (iMo12551F9 == 0) {
                        strMo12564x9 = c5093c.mo12564x();
                    } else if (iMo12551F9 == 1) {
                        interfaceC1083fM12092b2 = AbstractC4634a.m12092b(c5093c, c10703i);
                    } else if (iMo12551F9 == 2) {
                        c1078aM19487e6 = AbstractC10218o8.m19487e(c5093c, c10703i);
                    } else if (iMo12551F9 == 3) {
                        c1079bM19484b3 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                    } else if (iMo12551F9 != 4) {
                        c5093c.mo12553L();
                    } else {
                        zMo12561r7 = c5093c.mo12561r();
                    }
                }
                c1577a = new C1591o(strMo12564x9, interfaceC1083fM12092b2, c1078aM19487e6, c1079bM19484b3, zMo12561r7);
                c1594r = c1577a;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "rd":
                C4679l c4679l8 = AbstractC4666z.f22855a;
                String strMo12564x10 = null;
                C1079b c1079bM19484b4 = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F10 = c5093c.mo12551F(AbstractC4666z.f22855a);
                    if (iMo12551F10 == 0) {
                        strMo12564x10 = c5093c.mo12564x();
                    } else if (iMo12551F10 == 1) {
                        c1079bM19484b4 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                    } else if (iMo12551F10 != 2) {
                        c5093c.mo12553L();
                    } else {
                        zMo12561r = c5093c.mo12561r();
                    }
                }
                c1594r = zMo12561r ? null : new C1592p(strMo12564x10, c1079bM19484b4);
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "rp":
                C4679l c4679l9 = AbstractC4665y.f22854a;
                boolean zMo12561r8 = false;
                String strMo12564x11 = null;
                C1079b c1079bM19484b5 = null;
                C1079b c1079bM19484b6 = null;
                C1082e c1082eM12094a = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F11 = c5093c.mo12551F(AbstractC4665y.f22854a);
                    if (iMo12551F11 == 0) {
                        strMo12564x11 = c5093c.mo12564x();
                    } else if (iMo12551F11 == 1) {
                        c1079bM19484b5 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    } else if (iMo12551F11 == 2) {
                        c1079bM19484b6 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    } else if (iMo12551F11 == 3) {
                        c1082eM12094a = AbstractC4638c.m12094a(c5093c, c10703i);
                    } else if (iMo12551F11 != 4) {
                        c5093c.mo12553L();
                    } else {
                        zMo12561r8 = c5093c.mo12561r();
                    }
                }
                c1577a = new C1591o(strMo12564x11, c1079bM19484b5, c1079bM19484b6, c1082eM12094a, zMo12561r8);
                c1594r = c1577a;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "sh":
                C4679l c4679l10 = AbstractC4641d0.f22805a;
                int iMo12563t6 = 0;
                boolean zMo12561r9 = false;
                C1078a c1078a4 = null;
                String strMo12564x12 = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F12 = c5093c.mo12551F(AbstractC4641d0.f22805a);
                    if (iMo12551F12 == 0) {
                        strMo12564x12 = c5093c.mo12564x();
                    } else if (iMo12551F12 == 1) {
                        iMo12563t6 = c5093c.mo12563t();
                    } else if (iMo12551F12 == 2) {
                        c1078a4 = new C1078a(5, AbstractC4658r.m12106a(c5093c, c10703i, AbstractC5364g.m12856c(), C4635a0.f22795a, false));
                    } else if (iMo12551F12 != 3) {
                        c5093c.mo12553L();
                    } else {
                        zMo12561r9 = c5093c.mo12561r();
                    }
                }
                c1595s = new C1596t(strMo12564x12, iMo12563t6, c1078a4, zMo12561r9);
                c1594r = c1595s;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "sr":
                C4679l c4679l11 = AbstractC4663w.f22852a;
                boolean z11 = iMo12563t == 3;
                boolean zMo12561r10 = false;
                String strMo12564x13 = null;
                EnumC1589m enumC1589mM3450a = null;
                C1079b c1079bM19484b7 = null;
                InterfaceC1083f interfaceC1083fM12092b3 = null;
                C1079b c1079bM19484b8 = null;
                C1079b c1079bM19484b9 = null;
                C1079b c1079bM19484b10 = null;
                C1079b c1079bM19484b11 = null;
                C1079b c1079bM19484b12 = null;
                while (c5093c.mo12560l()) {
                    switch (c5093c.mo12551F(AbstractC4663w.f22852a)) {
                        case 0:
                            strMo12564x13 = c5093c.mo12564x();
                            break;
                        case 1:
                            enumC1589mM3450a = EnumC1589m.m3450a(c5093c.mo12563t());
                            break;
                        case 2:
                            c1079bM19484b7 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                            break;
                        case 3:
                            interfaceC1083fM12092b3 = AbstractC4634a.m12092b(c5093c, c10703i);
                            break;
                        case 4:
                            c1079bM19484b8 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                            break;
                        case 5:
                            c1079bM19484b10 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                            break;
                        case 6:
                            c1079bM19484b12 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                            break;
                        case 7:
                            c1079bM19484b9 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                            break;
                        case 8:
                            c1079bM19484b11 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                            break;
                        case 9:
                            zMo12561r10 = c5093c.mo12561r();
                            break;
                        case 10:
                            z11 = c5093c.mo12563t() == 3;
                            break;
                        default:
                            c5093c.mo12552J();
                            c5093c.mo12553L();
                            break;
                    }
                }
                c1577a = new C1590n(strMo12564x13, enumC1589mM3450a, c1079bM19484b7, interfaceC1083fM12092b3, c1079bM19484b8, c1079bM19484b9, c1079bM19484b10, c1079bM19484b11, c1079bM19484b12, zMo12561r10, z11);
                c1594r = c1577a;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "st":
                C4679l c4679l12 = AbstractC4643e0.f22807a;
                ArrayList arrayList3 = new ArrayList();
                boolean zMo12561r11 = false;
                float fMo12562s2 = 0.0f;
                C1078a c1078a5 = null;
                EnumC1598v enumC1598v2 = null;
                EnumC1599w enumC1599w2 = null;
                String strMo12564x14 = null;
                C1079b c1079b2 = null;
                C1078a c1078aM19483a2 = null;
                C1079b c1079bM19484b13 = null;
                while (c5093c.mo12560l()) {
                    switch (c5093c.mo12551F(AbstractC4643e0.f22807a)) {
                        case 0:
                            strMo12564x14 = c5093c.mo12564x();
                            break;
                        case 1:
                            c1078aM19483a2 = AbstractC10218o8.m19483a(c5093c, c10703i);
                            break;
                        case 2:
                            c1079bM19484b13 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                            break;
                        case 3:
                            c1078a5 = AbstractC10218o8.m19486d(c5093c, c10703i);
                            break;
                        case 4:
                            enumC1598v2 = EnumC1598v.values()[c5093c.mo12563t() - 1];
                            break;
                        case 5:
                            enumC1599w2 = EnumC1599w.values()[c5093c.mo12563t() - 1];
                            break;
                        case 6:
                            fMo12562s2 = (float) c5093c.mo12562s();
                            break;
                        case 7:
                            zMo12561r11 = c5093c.mo12561r();
                            break;
                        case 8:
                            c5093c.mo12555a();
                            while (c5093c.mo12560l()) {
                                c5093c.mo12556d();
                                String strMo12564x15 = null;
                                C1079b c1079bM19484b14 = null;
                                while (c5093c.mo12560l()) {
                                    int iMo12551F13 = c5093c.mo12551F(AbstractC4643e0.f22808b);
                                    if (iMo12551F13 == 0) {
                                        strMo12564x15 = c5093c.mo12564x();
                                    } else if (iMo12551F13 != 1) {
                                        c5093c.mo12552J();
                                        c5093c.mo12553L();
                                    } else {
                                        c1079bM19484b14 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                                    }
                                }
                                c5093c.mo12558h();
                                strMo12564x15.getClass();
                                switch (strMo12564x15) {
                                    case "d":
                                    case "g":
                                        arrayList3.add(c1079bM19484b14);
                                        break;
                                    case "o":
                                        c1079b2 = c1079bM19484b14;
                                        break;
                                }
                            }
                            c5093c.mo12557e();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((C1079b) arrayList3.get(0));
                            }
                            break;
                        default:
                            c5093c.mo12553L();
                            break;
                    }
                }
                if (c1078a5 == null) {
                    c1078a5 = new C1078a(2, Collections.singletonList(new C5662a(100)));
                }
                C1078a c1078a6 = c1078a5;
                if (enumC1598v2 == null) {
                    enumC1598v2 = EnumC1598v.BUTT;
                }
                EnumC1598v enumC1598v3 = enumC1598v2;
                if (enumC1599w2 == null) {
                    enumC1599w2 = EnumC1599w.MITER;
                }
                c1594r = new C1600x(strMo12564x14, c1079b2, arrayList3, c1078aM19483a2, c1078a6, c1079bM19484b13, enumC1598v3, enumC1599w2, fMo12562s2, zMo12561r11);
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "tm":
                C4679l c4679l13 = AbstractC4645f0.f22816a;
                boolean zMo12561r12 = false;
                String strMo12564x16 = null;
                EnumC1601y enumC1601y2 = null;
                C1079b c1079bM19484b15 = null;
                C1079b c1079bM19484b16 = null;
                C1079b c1079bM19484b17 = null;
                while (c5093c.mo12560l()) {
                    int iMo12551F14 = c5093c.mo12551F(AbstractC4645f0.f22816a);
                    if (iMo12551F14 == 0) {
                        c1079bM19484b15 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    } else if (iMo12551F14 == 1) {
                        c1079bM19484b16 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    } else if (iMo12551F14 == 2) {
                        c1079bM19484b17 = AbstractC10218o8.m19484b(c5093c, c10703i, false);
                    } else if (iMo12551F14 == 3) {
                        strMo12564x16 = c5093c.mo12564x();
                    } else if (iMo12551F14 == 4) {
                        int iMo12563t7 = c5093c.mo12563t();
                        if (iMo12563t7 == 1) {
                            enumC1601y = EnumC1601y.SIMULTANEOUSLY;
                        } else {
                            if (iMo12563t7 != 2) {
                                throw new IllegalArgumentException(AbstractC8471a.m17545f(iMo12563t7, "Unknown trim path type "));
                            }
                            enumC1601y = EnumC1601y.INDIVIDUALLY;
                        }
                        enumC1601y2 = enumC1601y;
                    } else if (iMo12551F14 != 5) {
                        c5093c.mo12553L();
                    } else {
                        zMo12561r12 = c5093c.mo12561r();
                    }
                }
                c1577a = new C1591o(strMo12564x16, enumC1601y2, c1079bM19484b15, c1079bM19484b16, c1079bM19484b17, zMo12561r12);
                c1594r = c1577a;
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            case "tr":
                c1594r = AbstractC4638c.m12094a(c5093c, c10703i);
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
            default:
                AbstractC5359b.m12837b("Unknown shape type ".concat(strMo12564x));
                while (c5093c.mo12560l()) {
                    c5093c.mo12553L();
                }
                c5093c.mo12558h();
                return c1594r;
        }
    }
}
