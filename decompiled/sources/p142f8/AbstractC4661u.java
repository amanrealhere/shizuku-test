package p142f8;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import p009a8.C0169d;
import p009a8.C0170e;
import p009a8.C0174i;
import p048c8.C1595s;
import p087d8.C3963i;
import p087d8.EnumC3961g;
import p143f9.C4679l;
import p171g8.C5093c;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5364g;
import p498v7.C10703i;
import p498v7.C10719x;
import p600z.C12940g0;

/* JADX INFO: renamed from: f8.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4661u {

    /* JADX INFO: renamed from: a */
    public static final C4679l f22847a = C4679l.m12128I("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b */
    public static final C4679l f22848b = C4679l.m12128I("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c */
    public static final C4679l f22849c = C4679l.m12128I("list");

    /* JADX INFO: renamed from: d */
    public static final C4679l f22850d = C4679l.m12128I("cm", "tm", "dr");

    /* JADX INFO: renamed from: a */
    public static C10703i m12109a(C5093c c5093c) {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float fM12856c = AbstractC5364g.m12856c();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C12940g0 c12940g0 = new C12940g0(0);
        C10703i c10703i = new C10703i();
        c5093c.mo12556d();
        int iMo12563t = 0;
        int iMo12563t2 = 0;
        float fMo12562s = 0.0f;
        float fMo12562s2 = 0.0f;
        float fMo12562s3 = 0.0f;
        while (c5093c.mo12560l()) {
            fM12856c = fM12856c;
            switch (c5093c.mo12551F(f22847a)) {
                case 0:
                    iMo12563t = c5093c.mo12563t();
                    fM12856c = fM12856c;
                    break;
                case 1:
                    iMo12563t2 = c5093c.mo12563t();
                    fM12856c = fM12856c;
                    break;
                case 2:
                    fMo12562s2 = (float) c5093c.mo12562s();
                    fMo12562s3 = fMo12562s3;
                    break;
                case 3:
                    fMo12562s3 = ((float) c5093c.mo12562s()) - 0.01f;
                    fM12856c = fM12856c;
                    fMo12562s2 = fMo12562s2;
                    break;
                case 4:
                    fMo12562s = (float) c5093c.mo12562s();
                    fMo12562s2 = fMo12562s2;
                    fMo12562s3 = fMo12562s3;
                    break;
                case 5:
                    f11 = fMo12562s;
                    f12 = fMo12562s2;
                    f13 = fMo12562s3;
                    String[] strArrSplit = c5093c.mo12564x().split("\\.");
                    int i11 = Integer.parseInt(strArrSplit[0]);
                    int i12 = Integer.parseInt(strArrSplit[1]);
                    int i13 = Integer.parseInt(strArrSplit[2]);
                    if (i11 < 4 || (i11 <= 4 && (i12 < 4 || (i12 <= 4 && i13 < 0)))) {
                        c10703i.m20026a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fM12856c = fM12856c;
                    fMo12562s2 = f12;
                    fMo12562s3 = f13;
                    fMo12562s = f11;
                    break;
                case 6:
                    f11 = fMo12562s;
                    f12 = fMo12562s2;
                    f13 = fMo12562s3;
                    c5093c.mo12555a();
                    int i14 = 0;
                    while (c5093c.mo12560l()) {
                        C3963i c3963iM12108a = AbstractC4660t.m12108a(c5093c, c10703i);
                        if (c3963iM12108a.f20624e == EnumC3961g.IMAGE) {
                            i14++;
                        }
                        arrayList.add(c3963iM12108a);
                        longSparseArray.put(c3963iM12108a.f20623d, c3963iM12108a);
                        if (i14 > 4) {
                            AbstractC5359b.m12837b("You have " + i14 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    c5093c.mo12557e();
                    fM12856c = fM12856c;
                    fMo12562s2 = f12;
                    fMo12562s3 = f13;
                    fMo12562s = f11;
                    break;
                case 7:
                    f11 = fMo12562s;
                    f12 = fMo12562s2;
                    f13 = fMo12562s3;
                    c5093c.mo12555a();
                    while (c5093c.mo12560l()) {
                        ArrayList arrayList3 = new ArrayList();
                        LongSparseArray longSparseArray2 = new LongSparseArray();
                        c5093c.mo12556d();
                        String strMo12564x = null;
                        String strMo12564x2 = null;
                        String strMo12564x3 = null;
                        int iMo12563t3 = 0;
                        int iMo12563t4 = 0;
                        while (c5093c.mo12560l()) {
                            int iMo12551F = c5093c.mo12551F(f22848b);
                            if (iMo12551F == 0) {
                                strMo12564x = c5093c.mo12564x();
                            } else if (iMo12551F == 1) {
                                c5093c.mo12555a();
                                while (c5093c.mo12560l()) {
                                    C3963i c3963iM12108a2 = AbstractC4660t.m12108a(c5093c, c10703i);
                                    longSparseArray2.put(c3963iM12108a2.f20623d, c3963iM12108a2);
                                    arrayList3.add(c3963iM12108a2);
                                }
                                c5093c.mo12557e();
                            } else if (iMo12551F == 2) {
                                iMo12563t3 = c5093c.mo12563t();
                            } else if (iMo12551F == 3) {
                                iMo12563t4 = c5093c.mo12563t();
                            } else if (iMo12551F == 4) {
                                strMo12564x2 = c5093c.mo12564x();
                            } else if (iMo12551F != 5) {
                                c5093c.mo12552J();
                                c5093c.mo12553L();
                            } else {
                                strMo12564x3 = c5093c.mo12564x();
                            }
                        }
                        c5093c.mo12558h();
                        if (strMo12564x2 != null) {
                            map2.put(strMo12564x, new C10719x(strMo12564x, strMo12564x2, strMo12564x3, iMo12563t3, iMo12563t4));
                        } else {
                            map.put(strMo12564x, arrayList3);
                        }
                    }
                    c5093c.mo12557e();
                    fM12856c = fM12856c;
                    fMo12562s2 = f12;
                    fMo12562s3 = f13;
                    fMo12562s = f11;
                    break;
                case 8:
                    f11 = fMo12562s;
                    f12 = fMo12562s2;
                    float f16 = fMo12562s3;
                    c5093c.mo12556d();
                    while (c5093c.mo12560l()) {
                        if (c5093c.mo12551F(f22849c) != 0) {
                            c5093c.mo12552J();
                            c5093c.mo12553L();
                        } else {
                            c5093c.mo12555a();
                            while (c5093c.mo12560l()) {
                                C4679l c4679l = AbstractC4651k.f22829a;
                                c5093c.mo12556d();
                                String strMo12564x4 = null;
                                String strMo12564x5 = null;
                                String strMo12564x6 = null;
                                while (c5093c.mo12560l()) {
                                    int iMo12551F2 = c5093c.mo12551F(AbstractC4651k.f22829a);
                                    if (iMo12551F2 != 0) {
                                        float f17 = f16;
                                        if (iMo12551F2 == 1) {
                                            strMo12564x5 = c5093c.mo12564x();
                                        } else if (iMo12551F2 == 2) {
                                            strMo12564x6 = c5093c.mo12564x();
                                        } else if (iMo12551F2 != 3) {
                                            c5093c.mo12552J();
                                            c5093c.mo12553L();
                                        } else {
                                            c5093c.mo12562s();
                                        }
                                        f16 = f17;
                                    } else {
                                        strMo12564x4 = c5093c.mo12564x();
                                    }
                                }
                                c5093c.mo12558h();
                                map3.put(strMo12564x5, new C0169d(strMo12564x4, strMo12564x5, strMo12564x6));
                                f16 = f16;
                            }
                            c5093c.mo12557e();
                        }
                    }
                    f13 = f16;
                    c5093c.mo12558h();
                    fM12856c = fM12856c;
                    fMo12562s2 = f12;
                    fMo12562s3 = f13;
                    fMo12562s = f11;
                    break;
                case 9:
                    f11 = fMo12562s;
                    f12 = fMo12562s2;
                    f14 = fMo12562s3;
                    c5093c.mo12555a();
                    while (c5093c.mo12560l()) {
                        C4679l c4679l2 = AbstractC4650j.f22827a;
                        ArrayList arrayList4 = new ArrayList();
                        c5093c.mo12556d();
                        double dMo12562s = 0.0d;
                        String strMo12564x7 = null;
                        String strMo12564x8 = null;
                        char cCharAt = 0;
                        while (c5093c.mo12560l()) {
                            int iMo12551F3 = c5093c.mo12551F(AbstractC4650j.f22827a);
                            if (iMo12551F3 == 0) {
                                cCharAt = c5093c.mo12564x().charAt(0);
                            } else if (iMo12551F3 == 1) {
                                c5093c.mo12562s();
                            } else if (iMo12551F3 == 2) {
                                dMo12562s = c5093c.mo12562s();
                            } else if (iMo12551F3 == 3) {
                                strMo12564x7 = c5093c.mo12564x();
                            } else if (iMo12551F3 == 4) {
                                strMo12564x8 = c5093c.mo12564x();
                            } else if (iMo12551F3 != 5) {
                                c5093c.mo12552J();
                                c5093c.mo12553L();
                            } else {
                                c5093c.mo12556d();
                                while (c5093c.mo12560l()) {
                                    if (c5093c.mo12551F(AbstractC4650j.f22828b) != 0) {
                                        c5093c.mo12552J();
                                        c5093c.mo12553L();
                                    } else {
                                        c5093c.mo12555a();
                                        while (c5093c.mo12560l()) {
                                            arrayList4.add((C1595s) AbstractC4646g.m12095a(c5093c, c10703i));
                                        }
                                        c5093c.mo12557e();
                                    }
                                }
                                c5093c.mo12558h();
                            }
                        }
                        c5093c.mo12558h();
                        C0170e c0170e = new C0170e(arrayList4, cCharAt, dMo12562s, strMo12564x7, strMo12564x8);
                        c12940g0.m22439c(c0170e.hashCode(), c0170e);
                    }
                    c5093c.mo12557e();
                    f13 = f14;
                    fM12856c = fM12856c;
                    fMo12562s2 = f12;
                    fMo12562s3 = f13;
                    fMo12562s = f11;
                    break;
                case 10:
                    c5093c.mo12555a();
                    while (c5093c.mo12560l()) {
                        c5093c.mo12556d();
                        String strMo12564x9 = null;
                        float fMo12562s4 = 0.0f;
                        float fMo12562s5 = 0.0f;
                        while (c5093c.mo12560l()) {
                            int iMo12551F4 = c5093c.mo12551F(f22850d);
                            if (iMo12551F4 != 0) {
                                f15 = fMo12562s;
                                if (iMo12551F4 == 1) {
                                    fMo12562s3 = fMo12562s3;
                                    fMo12562s4 = (float) c5093c.mo12562s();
                                } else if (iMo12551F4 != 2) {
                                    c5093c.mo12552J();
                                    c5093c.mo12553L();
                                } else {
                                    fMo12562s3 = fMo12562s3;
                                    fMo12562s5 = (float) c5093c.mo12562s();
                                }
                                fMo12562s = f15;
                                fMo12562s2 = fMo12562s2;
                            } else {
                                f15 = fMo12562s;
                                strMo12564x9 = c5093c.mo12564x();
                            }
                            fMo12562s = f15;
                        }
                        c5093c.mo12558h();
                        arrayList2.add(new C0174i(strMo12564x9, fMo12562s4, fMo12562s5));
                        fMo12562s3 = fMo12562s3;
                        fMo12562s2 = fMo12562s2;
                        fMo12562s = fMo12562s;
                    }
                    f11 = fMo12562s;
                    f12 = fMo12562s2;
                    f14 = fMo12562s3;
                    c5093c.mo12557e();
                    f13 = f14;
                    fM12856c = fM12856c;
                    fMo12562s2 = f12;
                    fMo12562s3 = f13;
                    fMo12562s = f11;
                    break;
                default:
                    c5093c.mo12552J();
                    c5093c.mo12553L();
                    f11 = fMo12562s;
                    f12 = fMo12562s2;
                    f13 = fMo12562s3;
                    fM12856c = fM12856c;
                    fMo12562s2 = f12;
                    fMo12562s3 = f13;
                    fMo12562s = f11;
                    break;
            }
        }
        float f18 = fM12856c;
        Rect rect = new Rect(0, 0, (int) (iMo12563t * f18), (int) (iMo12563t2 * f18));
        float fM12856c2 = AbstractC5364g.m12856c();
        c10703i.f42707k = rect;
        c10703i.f42708l = fMo12562s2;
        c10703i.f42709m = fMo12562s3;
        c10703i.f42710n = fMo12562s;
        c10703i.f42706j = arrayList;
        c10703i.f42705i = longSparseArray;
        c10703i.f42699c = map;
        c10703i.f42700d = map2;
        c10703i.f42701e = fM12856c2;
        c10703i.f42704h = c12940g0;
        c10703i.f42702f = map3;
        c10703i.f42703g = arrayList2;
        return c10703i;
    }
}
