package p010a9;

import com.google.android.flexbox.FlexboxLayoutManager;
import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: a9.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0180e {

    /* JADX INFO: renamed from: a */
    public int f528a;

    /* JADX INFO: renamed from: b */
    public int f529b;

    /* JADX INFO: renamed from: c */
    public int f530c;

    /* JADX INFO: renamed from: d */
    public int f531d = 0;

    /* JADX INFO: renamed from: e */
    public boolean f532e;

    /* JADX INFO: renamed from: f */
    public boolean f533f;

    /* JADX INFO: renamed from: g */
    public boolean f534g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ FlexboxLayoutManager f535h;

    public C0180e(FlexboxLayoutManager flexboxLayoutManager) {
        this.f535h = flexboxLayoutManager;
    }

    /* JADX INFO: renamed from: a */
    public static void m454a(C0180e c0180e) {
        FlexboxLayoutManager flexboxLayoutManager = c0180e.f535h;
        if (flexboxLayoutManager.m3583e1() || !flexboxLayoutManager.f6798t) {
            c0180e.f530c = c0180e.f532e ? flexboxLayoutManager.f6782B.mo12695l() : flexboxLayoutManager.f6782B.mo12699p();
        } else {
            c0180e.f530c = c0180e.f532e ? flexboxLayoutManager.f6782B.mo12695l() : flexboxLayoutManager.f2942n - flexboxLayoutManager.f6782B.mo12699p();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m455b(C0180e c0180e) {
        c0180e.f528a = -1;
        c0180e.f529b = -1;
        c0180e.f530c = Integer.MIN_VALUE;
        c0180e.f533f = false;
        c0180e.f534g = false;
        FlexboxLayoutManager flexboxLayoutManager = c0180e.f535h;
        if (flexboxLayoutManager.m3583e1()) {
            int i11 = flexboxLayoutManager.f6795q;
            if (i11 == 0) {
                c0180e.f532e = flexboxLayoutManager.f6794p == 1;
                return;
            } else {
                c0180e.f532e = i11 == 2;
                return;
            }
        }
        int i12 = flexboxLayoutManager.f6795q;
        if (i12 == 0) {
            c0180e.f532e = flexboxLayoutManager.f6794p == 3;
        } else {
            c0180e.f532e = i12 == 2;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
        sb2.append(this.f528a);
        sb2.append(", mFlexLinePosition=");
        sb2.append(this.f529b);
        sb2.append(", mCoordinate=");
        sb2.append(this.f530c);
        sb2.append(", mPerpendicularCoordinate=");
        sb2.append(this.f531d);
        sb2.append(", mLayoutFromEnd=");
        sb2.append(this.f532e);
        sb2.append(", mValid=");
        sb2.append(this.f533f);
        sb2.append(", mAssignedFromSavedState=");
        return AbstractC2834b.m8497n(sb2, this.f534g, '}');
    }
}
