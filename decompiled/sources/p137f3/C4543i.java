package p137f3;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import f30.C4561e;
import l00.C6489h0;
import p043c3.AbstractC1526l;
import p043c3.C1519e;
import p043c3.C1522h;
import p043c3.C1523i;
import p043c3.EnumC1521g;
import p082d3.C3827b;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C4543i {

    /* JADX INFO: renamed from: a */
    public int f22289a;

    /* JADX INFO: renamed from: b */
    public int f22290b;

    /* JADX INFO: renamed from: c */
    public int f22291c;

    /* JADX INFO: renamed from: d */
    public int f22292d;

    /* JADX INFO: renamed from: e */
    public int f22293e;

    /* JADX INFO: renamed from: f */
    public int f22294f;

    /* JADX INFO: renamed from: g */
    public final Object f22295g;

    /* JADX INFO: renamed from: h */
    public final Object f22296h;

    public C4543i(int i11) {
        int i12;
        this.f22295g = new C6489h0(256);
        if (i11 != 2) {
            if (i11 == 3) {
                this.f22290b = 6;
                this.f22291c = 5;
                this.f22292d = 4;
                this.f22293e = SpenSettingSelectionInfo.FIND_TYPE_PLOT;
                this.f22289a = 128;
            } else {
                if (i11 != 5) {
                    throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "The mode ", "is not supported by Crystals Dilithium!"));
                }
                this.f22290b = 8;
                this.f22291c = 7;
                this.f22292d = 2;
                this.f22293e = SpenSettingSelectionInfo.FIND_TYPE_PLOT;
            }
            this.f22296h = new C4561e(0);
            this.f22294f = (this.f22290b * 320) + 32;
            i12 = this.f22293e;
            if (i12 != 131072 && i12 != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            return;
        }
        this.f22290b = 4;
        this.f22291c = 4;
        this.f22292d = 2;
        this.f22293e = SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
        this.f22289a = 96;
        this.f22296h = new C4561e(0);
        this.f22294f = (this.f22290b * 320) + 32;
        i12 = this.f22293e;
        if (i12 != 131072) {
            throw new RuntimeException("Wrong Dilithium Gamma1!");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m11971a(int i11, int i12, int i13) {
        if (i11 == i12) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i13 == size;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m11972b(C1522h c1522h, C3827b c3827b) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        boolean z9;
        int measuredWidth;
        int baseline;
        int i11;
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f22296h;
        C1519e c1519e = c1522h.f6135J;
        C1519e c1519e2 = c1522h.f6133H;
        if (c1522h.f6165g0 == 8) {
            c3827b.f20321e = 0;
            c3827b.f20322f = 0;
            c3827b.f20323g = 0;
            return;
        }
        if (c1522h.f6145T == null) {
            return;
        }
        EnumC1521g enumC1521g = c3827b.f20317a;
        EnumC1521g enumC1521g2 = c3827b.f20318b;
        int i12 = c3827b.f20319c;
        int i13 = c3827b.f20320d;
        int i14 = this.f22289a + this.f22290b;
        int i15 = this.f22291c;
        View view = c1522h.f6163f0;
        int[] iArr = AbstractC4540f.f22219a;
        int i16 = iArr[enumC1521g.ordinal()];
        if (i16 == 1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        } else if (i16 == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f22293e, i15, -2);
        } else if (i16 == 3) {
            int i17 = this.f22293e;
            int i18 = c1519e2 != null ? c1519e2.f6121g : 0;
            if (c1519e != null) {
                i18 += c1519e.f6121g;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i17, i15 + i18, -1);
        } else if (i16 != 4) {
            iMakeMeasureSpec = 0;
        } else {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f22293e, i15, -2);
            boolean z11 = c1522h.f6184r == 1;
            int i19 = c3827b.f20326j;
            if (i19 == 1 || i19 == 2) {
                boolean z12 = view.getMeasuredHeight() == c1522h.m3386i();
                if (c3827b.f20326j == 2 || !z11 || ((z11 && z12) || c1522h.mo3354y())) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c1522h.m3390o(), 1073741824);
                }
            }
        }
        int i21 = iArr[enumC1521g2.ordinal()];
        if (i21 == 1) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        } else if (i21 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22294f, i14, -2);
        } else if (i21 == 3) {
            int i22 = this.f22294f;
            int i23 = c1519e2 != null ? c1522h.f6134I.f6121g : 0;
            if (c1519e != null) {
                i23 += c1522h.f6136K.f6121g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i22, i14 + i23, -1);
        } else if (i21 != 4) {
            iMakeMeasureSpec2 = 0;
        } else {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22294f, i14, -2);
            boolean z13 = c1522h.f6185s == 1;
            int i24 = c3827b.f20326j;
            if (i24 == 1 || i24 == 2) {
                boolean z14 = view.getMeasuredWidth() == c1522h.m3390o();
                if (c3827b.f20326j == 2 || !z13 || ((z13 && z14) || c1522h.mo3355z())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c1522h.m3386i(), 1073741824);
                }
            }
        }
        C1523i c1523i = (C1523i) c1522h.f6145T;
        if (c1523i != null && AbstractC1526l.m3410c(constraintLayout.f1428L, 256) && view.getMeasuredWidth() == c1522h.m3390o() && view.getMeasuredWidth() < c1523i.m3390o() && view.getMeasuredHeight() == c1522h.m3386i() && view.getMeasuredHeight() < c1523i.m3386i() && view.getBaseline() == c1522h.f6153a0 && !c1522h.m3399x() && m11971a(c1522h.f6131F, iMakeMeasureSpec, c1522h.m3390o()) && m11971a(c1522h.f6132G, iMakeMeasureSpec2, c1522h.m3386i())) {
            c3827b.f20321e = c1522h.m3390o();
            c3827b.f20322f = c1522h.m3386i();
            c3827b.f20323g = c1522h.f6153a0;
            return;
        }
        EnumC1521g enumC1521g3 = EnumC1521g.MATCH_CONSTRAINT;
        boolean z15 = enumC1521g == enumC1521g3;
        boolean z16 = enumC1521g2 == enumC1521g3;
        EnumC1521g enumC1521g4 = EnumC1521g.MATCH_PARENT;
        boolean z17 = enumC1521g2 == enumC1521g4 || enumC1521g2 == EnumC1521g.FIXED;
        boolean z18 = enumC1521g == enumC1521g4 || enumC1521g == EnumC1521g.FIXED;
        boolean z19 = z15 && c1522h.f6148W > 0.0f;
        boolean z21 = z16 && c1522h.f6148W > 0.0f;
        if (view == null) {
            return;
        }
        C4542h c4542h = (C4542h) view.getLayoutParams();
        int i25 = c3827b.f20326j;
        if (i25 != 1 && i25 != 2 && z15 && c1522h.f6184r == 0 && z16 && c1522h.f6185s == 0) {
            measuredWidth = 0;
            z9 = false;
            baseline = 0;
            i11 = -1;
            iMax = 0;
        } else {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            c1522h.f6131F = iMakeMeasureSpec;
            c1522h.f6132G = iMakeMeasureSpec2;
            c1522h.f6164g = false;
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i26 = c1522h.f6187u;
            int iMax2 = i26 > 0 ? Math.max(i26, measuredWidth2) : measuredWidth2;
            int i27 = c1522h.f6188v;
            if (i27 > 0) {
                iMax2 = Math.min(i27, iMax2);
            }
            int i28 = c1522h.f6190x;
            iMax = i28 > 0 ? Math.max(i28, measuredHeight) : measuredHeight;
            int i29 = iMakeMeasureSpec2;
            int i31 = c1522h.f6191y;
            if (i31 > 0) {
                iMax = Math.min(i31, iMax);
            }
            if (!AbstractC1526l.m3410c(constraintLayout.f1428L, 1)) {
                if (z19 && z17) {
                    iMax2 = (int) ((iMax * c1522h.f6148W) + 0.5f);
                } else if (z21 && z18) {
                    iMax = (int) ((iMax2 / c1522h.f6148W) + 0.5f);
                }
            }
            if (measuredWidth2 == iMax2 && measuredHeight == iMax) {
                baseline = baseline2;
                measuredWidth = iMax2;
                z9 = false;
            } else {
                if (measuredWidth2 != iMax2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax ? View.MeasureSpec.makeMeasureSpec(iMax, 1073741824) : i29;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                c1522h.f6131F = iMakeMeasureSpec;
                c1522h.f6132G = iMakeMeasureSpec3;
                z9 = false;
                c1522h.f6164g = false;
                measuredWidth = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredHeight2;
            }
            i11 = -1;
        }
        boolean z22 = baseline != i11 ? true : z9;
        c3827b.f20325i = (measuredWidth == c3827b.f20319c && iMax == c3827b.f20320d) ? z9 : true;
        if (c4542h.f22252c0) {
            z22 = true;
        }
        if (z22 && baseline != -1 && c1522h.f6153a0 != baseline) {
            c3827b.f20325i = true;
        }
        c3827b.f20321e = measuredWidth;
        c3827b.f20322f = iMax;
        c3827b.f20324h = z22;
        c3827b.f20323g = baseline;
    }

    public C4543i(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f22296h = constraintLayout;
        this.f22295g = constraintLayout2;
    }
}
