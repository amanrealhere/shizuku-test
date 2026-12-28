package p082d3;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p004a3.C0077e;
import p043c3.AbstractC1526l;
import p043c3.C1522h;
import p043c3.C1523i;
import p088d9.C3977g;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: d3.q */
/* JADX INFO: loaded from: classes.dex */
public final class C3842q {

    /* JADX INFO: renamed from: f */
    public static int f20358f;

    /* JADX INFO: renamed from: a */
    public ArrayList f20359a;

    /* JADX INFO: renamed from: b */
    public int f20360b;

    /* JADX INFO: renamed from: c */
    public int f20361c;

    /* JADX INFO: renamed from: d */
    public ArrayList f20362d;

    /* JADX INFO: renamed from: e */
    public int f20363e;

    /* JADX INFO: renamed from: a */
    public final void m11215a(ArrayList arrayList) {
        int size = this.f20359a.size();
        if (this.f20363e != -1 && size > 0) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                C3842q c3842q = (C3842q) arrayList.get(i11);
                if (this.f20363e == c3842q.f20360b) {
                    m11217c(this.f20361c, c3842q);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m11216b(C0077e c0077e, int i11) {
        int iM232n;
        int iM232n2;
        ArrayList arrayList = this.f20359a;
        if (arrayList.size() == 0) {
            return 0;
        }
        C1523i c1523i = (C1523i) ((C1522h) arrayList.get(0)).f6145T;
        c0077e.m251t();
        c1523i.mo3352b(c0077e, false);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ((C1522h) arrayList.get(i12)).mo3352b(c0077e, false);
        }
        if (i11 == 0 && c1523i.f6213y0 > 0) {
            AbstractC1526l.m3408a(c1523i, c0077e, arrayList, 0);
        }
        if (i11 == 1 && c1523i.f6214z0 > 0) {
            AbstractC1526l.m3408a(c1523i, c0077e, arrayList, 1);
        }
        try {
            c0077e.m247p();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f20362d = new ArrayList();
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            C1522h c1522h = (C1522h) arrayList.get(i13);
            C3977g c3977g = new C3977g(4);
            new WeakReference(c1522h);
            C0077e.m232n(c1522h.f6133H);
            C0077e.m232n(c1522h.f6134I);
            C0077e.m232n(c1522h.f6135J);
            C0077e.m232n(c1522h.f6136K);
            C0077e.m232n(c1522h.f6137L);
            this.f20362d.add(c3977g);
        }
        if (i11 == 0) {
            iM232n = C0077e.m232n(c1523i.f6133H);
            iM232n2 = C0077e.m232n(c1523i.f6135J);
            c0077e.m251t();
        } else {
            iM232n = C0077e.m232n(c1523i.f6134I);
            iM232n2 = C0077e.m232n(c1523i.f6136K);
            c0077e.m251t();
        }
        return iM232n2 - iM232n;
    }

    /* JADX INFO: renamed from: c */
    public final void m11217c(int i11, C3842q c3842q) {
        int i12 = c3842q.f20360b;
        for (C1522h c1522h : this.f20359a) {
            ArrayList arrayList = c3842q.f20359a;
            if (!arrayList.contains(c1522h)) {
                arrayList.add(c1522h);
            }
            if (i11 == 0) {
                c1522h.f6179n0 = i12;
            } else {
                c1522h.f6181o0 = i12;
            }
        }
        this.f20363e = i12;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f20361c;
        if (i11 == 0) {
            str = "Horizontal";
        } else if (i11 == 1) {
            str = "Vertical";
        } else {
            str = i11 == 2 ? "Both" : C2paManifestList.UNKNOWN_VALUE;
        }
        sb2.append(str);
        sb2.append(" [");
        String strM14169m = AbstractC6317a.m14169m(sb2, this.f20360b, "] <");
        for (C1522h c1522h : this.f20359a) {
            StringBuilder sbM8500q = AbstractC2834b.m8500q(strM14169m, " ");
            sbM8500q.append(c1522h.f6167h0);
            strM14169m = sbM8500q.toString();
        }
        return AbstractC10177l0.m19441g(strM14169m, " >");
    }
}
