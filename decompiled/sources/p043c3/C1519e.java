package p043c3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p004a3.C0083k;
import p004a3.EnumC0082j;
import p082d3.AbstractC3834i;
import p082d3.C3842q;

/* JADX INFO: renamed from: c3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1519e {

    /* JADX INFO: renamed from: b */
    public int f6116b;

    /* JADX INFO: renamed from: c */
    public boolean f6117c;

    /* JADX INFO: renamed from: d */
    public final C1522h f6118d;

    /* JADX INFO: renamed from: e */
    public final EnumC1518d f6119e;

    /* JADX INFO: renamed from: f */
    public C1519e f6120f;

    /* JADX INFO: renamed from: i */
    public C0083k f6123i;

    /* JADX INFO: renamed from: a */
    public HashSet f6115a = null;

    /* JADX INFO: renamed from: g */
    public int f6121g = 0;

    /* JADX INFO: renamed from: h */
    public int f6122h = Integer.MIN_VALUE;

    public C1519e(C1522h c1522h, EnumC1518d enumC1518d) {
        this.f6118d = c1522h;
        this.f6119e = enumC1518d;
    }

    /* JADX INFO: renamed from: a */
    public final void m3356a(C1519e c1519e, int i11, int i12) {
        if (c1519e == null) {
            m3362g();
            return;
        }
        this.f6120f = c1519e;
        if (c1519e.f6115a == null) {
            c1519e.f6115a = new HashSet();
        }
        HashSet hashSet = this.f6120f.f6115a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f6121g = i11;
        this.f6122h = i12;
    }

    /* JADX INFO: renamed from: b */
    public final void m3357b(int i11, C3842q c3842q, ArrayList arrayList) {
        HashSet hashSet = this.f6115a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AbstractC3834i.m11200b(((C1519e) it.next()).f6118d, i11, arrayList, c3842q);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m3358c() {
        if (this.f6117c) {
            return this.f6116b;
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m3359d() {
        C1519e c1519e;
        if (this.f6118d.f6165g0 == 8) {
            return 0;
        }
        int i11 = this.f6122h;
        return (i11 == Integer.MIN_VALUE || (c1519e = this.f6120f) == null || c1519e.f6118d.f6165g0 != 8) ? this.f6121g : i11;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3360e() {
        C1519e c1519e;
        HashSet<C1519e> hashSet = this.f6115a;
        if (hashSet == null) {
            return false;
        }
        for (C1519e c1519e2 : hashSet) {
            C1522h c1522h = c1519e2.f6118d;
            int[] iArr = AbstractC1517c.f6114a;
            EnumC1518d enumC1518d = c1519e2.f6119e;
            switch (iArr[enumC1518d.ordinal()]) {
                case 1:
                case 6:
                case 7:
                case 8:
                case 9:
                    c1519e = null;
                    break;
                case 2:
                    c1519e = c1522h.f6135J;
                    break;
                case 3:
                    c1519e = c1522h.f6133H;
                    break;
                case 4:
                    c1519e = c1522h.f6136K;
                    break;
                case 5:
                    c1519e = c1522h.f6134I;
                    break;
                default:
                    throw new AssertionError(enumC1518d.name());
            }
            if (c1519e.m3361f()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3361f() {
        return this.f6120f != null;
    }

    /* JADX INFO: renamed from: g */
    public final void m3362g() {
        HashSet hashSet;
        C1519e c1519e = this.f6120f;
        if (c1519e != null && (hashSet = c1519e.f6115a) != null) {
            hashSet.remove(this);
            if (this.f6120f.f6115a.size() == 0) {
                this.f6120f.f6115a = null;
            }
        }
        this.f6115a = null;
        this.f6120f = null;
        this.f6121g = 0;
        this.f6122h = Integer.MIN_VALUE;
        this.f6117c = false;
        this.f6116b = 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m3363h() {
        C0083k c0083k = this.f6123i;
        if (c0083k == null) {
            this.f6123i = new C0083k(EnumC0082j.UNRESTRICTED);
        } else {
            c0083k.m294c();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3364i(int i11) {
        this.f6116b = i11;
        this.f6117c = true;
    }

    public final String toString() {
        return this.f6118d.f6167h0 + ":" + this.f6119e.toString();
    }
}
