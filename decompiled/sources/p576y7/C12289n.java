package p576y7;

import android.graphics.Path;
import android.graphics.PointF;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import p009a8.C0166a;
import p048c8.C1593q;
import p143f9.C4679l;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5363f;
import p214i8.C5662a;
import p543x7.C11646s;

/* JADX INFO: renamed from: y7.n */
/* JADX INFO: loaded from: classes.dex */
public final class C12289n extends AbstractC12280e {

    /* JADX INFO: renamed from: i */
    public final C1593q f46567i;

    /* JADX INFO: renamed from: j */
    public final Path f46568j;

    /* JADX INFO: renamed from: k */
    public Path f46569k;

    /* JADX INFO: renamed from: l */
    public Path f46570l;

    /* JADX INFO: renamed from: m */
    public ArrayList f46571m;

    public C12289n(List list) {
        super(list);
        this.f46567i = new C1593q();
        this.f46568j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x016f  */
    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: g */
    public final Object mo21815g(C5662a c5662a, float f11) {
        C1593q c1593q;
        C1593q c1593q2;
        int i11;
        int i12;
        C1593q c1593q3;
        C1593q c1593q4 = (C1593q) c5662a.f25770b;
        C1593q c1593q5 = (C1593q) c5662a.f25771c;
        C1593q c1593q6 = c1593q5 == null ? c1593q4 : c1593q5;
        C1593q c1593q7 = this.f46567i;
        ArrayList arrayList = c1593q7.f6501a;
        if (c1593q7.f6502b == null) {
            c1593q7.f6502b = new PointF();
        }
        boolean z9 = c1593q4.f6503c;
        ArrayList arrayList2 = c1593q4.f6501a;
        boolean z11 = true;
        c1593q7.f6503c = z9 || c1593q6.f6503c;
        int size = arrayList2.size();
        ArrayList arrayList3 = c1593q6.f6501a;
        if (size != arrayList3.size()) {
            AbstractC5359b.m12837b("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new C0166a());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = c1593q4.f6502b;
        PointF pointF2 = c1593q6.f6502b;
        c1593q7.m3451a(AbstractC5363f.m12852e(pointF.x, pointF2.x, f11), AbstractC5363f.m12852e(pointF.y, pointF2.y, f11));
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            C0166a c0166a = (C0166a) arrayList2.get(size4);
            C0166a c0166a2 = (C0166a) arrayList3.get(size4);
            PointF pointF3 = c0166a.f471a;
            PointF pointF4 = c0166a.f472b;
            PointF pointF5 = c0166a.f473c;
            boolean z12 = z11;
            PointF pointF6 = c0166a2.f471a;
            PointF pointF7 = c0166a2.f472b;
            PointF pointF8 = c0166a2.f473c;
            ((C0166a) arrayList.get(size4)).f471a.set(AbstractC5363f.m12852e(pointF3.x, pointF6.x, f11), AbstractC5363f.m12852e(pointF3.y, pointF6.y, f11));
            ((C0166a) arrayList.get(size4)).f472b.set(AbstractC5363f.m12852e(pointF4.x, pointF7.x, f11), AbstractC5363f.m12852e(pointF4.y, pointF7.y, f11));
            ((C0166a) arrayList.get(size4)).f473c.set(AbstractC5363f.m12852e(pointF5.x, pointF8.x, f11), AbstractC5363f.m12852e(pointF5.y, pointF8.y, f11));
            size4--;
            z11 = z12;
            arrayList2 = arrayList2;
            c1593q7 = c1593q7;
            arrayList3 = arrayList3;
        }
        C1593q c1593q8 = c1593q7;
        boolean z13 = z11;
        ArrayList arrayList4 = this.f46571m;
        if (arrayList4 != null) {
            int size5 = arrayList4.size() - 1;
            c1593q = c1593q8;
            while (true) {
                ArrayList arrayList5 = c1593q.f6501a;
                if (size5 < 0) {
                    break;
                }
                C11646s c11646s = (C11646s) this.f46571m.get(size5);
                c11646s.getClass();
                if (arrayList5.size() <= 2) {
                    i11 = size5;
                } else {
                    float fFloatValue = ((Float) c11646s.f45144b.mo21814f()).floatValue();
                    if (fFloatValue == 0.0f) {
                        i11 = size5;
                    } else {
                        boolean z14 = c1593q.f6503c;
                        int size6 = arrayList5.size() - 1;
                        int i13 = 0;
                        while (size6 >= 0) {
                            C0166a c0166a3 = (C0166a) arrayList5.get(size6);
                            C0166a c0166a4 = (C0166a) arrayList5.get(C11646s.m20940d(size6 - 1, arrayList5.size()));
                            PointF pointF9 = (size6 != 0 || z14) ? c0166a4.f473c : c1593q.f6502b;
                            int i14 = size5;
                            i13 = (((size6 != 0 || z14) ? c0166a4.f472b : pointF9).equals(pointF9) && c0166a3.f471a.equals(pointF9) && !((c1593q.f6503c || (size6 != 0 && size6 != arrayList5.size() + (-1))) ? false : z13)) ? i13 + 2 : i13 + 1;
                            size6--;
                            size5 = i14;
                        }
                        i11 = size5;
                        C1593q c1593q9 = c11646s.f45145c;
                        if (c1593q9 == null || c1593q9.f6501a.size() != i13) {
                            ArrayList arrayList6 = new ArrayList(i13);
                            for (int i15 = 0; i15 < i13; i15++) {
                                arrayList6.add(new C0166a());
                            }
                            i12 = 0;
                            c11646s.f45145c = new C1593q(new PointF(0.0f, 0.0f), false, arrayList6);
                        } else {
                            i12 = 0;
                        }
                        C1593q c1593q10 = c11646s.f45145c;
                        c1593q10.f6503c = z14;
                        PointF pointF10 = c1593q.f6502b;
                        c1593q10.m3451a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = c1593q10.f6501a;
                        boolean z15 = c1593q.f6503c;
                        int i16 = i12;
                        int i17 = i16;
                        while (i16 < arrayList5.size()) {
                            C0166a c0166a5 = (C0166a) arrayList5.get(i16);
                            C0166a c0166a6 = (C0166a) arrayList5.get(C11646s.m20940d(i16 - 1, arrayList5.size()));
                            C0166a c0166a7 = (C0166a) arrayList5.get(C11646s.m20940d(i16 - 2, arrayList5.size()));
                            PointF pointF11 = (i16 != 0 || z15) ? c0166a6.f473c : c1593q.f6502b;
                            PointF pointF12 = (i16 != 0 || z15) ? c0166a6.f472b : pointF11;
                            float f12 = fFloatValue;
                            PointF pointF13 = c0166a5.f471a;
                            PointF pointF14 = c0166a7.f473c;
                            boolean z16 = z15;
                            PointF pointF15 = c0166a5.f473c;
                            boolean z17 = (c1593q.f6503c || !(i16 == 0 || i16 == arrayList5.size() + (-1))) ? false : z13;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z17) {
                                float f13 = pointF11.x;
                                float f14 = f13 - pointF14.x;
                                float f15 = pointF11.y;
                                float f16 = f15 - pointF14.y;
                                float f17 = pointF15.x - f13;
                                float f18 = pointF15.y - f15;
                                C1593q c1593q11 = c1593q;
                                float fHypot = (float) Math.hypot(f14, f16);
                                float fHypot2 = (float) Math.hypot(f17, f18);
                                float fMin = Math.min(f12 / fHypot, 0.5f);
                                float fMin2 = Math.min(f12 / fHypot2, 0.5f);
                                float f19 = pointF11.x;
                                float fM8484a = AbstractC2834b.m8484a(pointF14.x, f19, fMin, f19);
                                float f21 = pointF11.y;
                                float fM8484a2 = AbstractC2834b.m8484a(pointF14.y, f21, fMin, f21);
                                float fM8484a3 = AbstractC2834b.m8484a(pointF15.x, f19, fMin2, f19);
                                float fM8484a4 = AbstractC2834b.m8484a(pointF15.y, f21, fMin2, f21);
                                float f22 = fM8484a - ((fM8484a - f19) * 0.5519f);
                                float f23 = fM8484a2 - ((fM8484a2 - f21) * 0.5519f);
                                float f24 = fM8484a3 - ((fM8484a3 - f19) * 0.5519f);
                                float f25 = fM8484a4 - ((fM8484a4 - f21) * 0.5519f);
                                C0166a c0166a8 = (C0166a) arrayList7.get(C11646s.m20940d(i17 - 1, arrayList7.size()));
                                C0166a c0166a9 = (C0166a) arrayList7.get(i17);
                                c1593q3 = c1593q11;
                                c0166a8.f472b.set(fM8484a, fM8484a2);
                                c0166a8.f473c.set(fM8484a, fM8484a2);
                                if (i16 == 0) {
                                    c1593q10.m3451a(fM8484a, fM8484a2);
                                }
                                c0166a9.f471a.set(f22, f23);
                                C0166a c0166a10 = (C0166a) arrayList7.get(i17 + 1);
                                c0166a9.f472b.set(f24, f25);
                                c0166a9.f473c.set(fM8484a3, fM8484a4);
                                c0166a10.f471a.set(fM8484a3, fM8484a4);
                                i17 += 2;
                            } else {
                                c1593q3 = c1593q;
                                C0166a c0166a11 = (C0166a) arrayList7.get(C11646s.m20940d(i17 - 1, arrayList7.size()));
                                C0166a c0166a12 = (C0166a) arrayList7.get(i17);
                                PointF pointF16 = c0166a6.f472b;
                                c0166a11.f472b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = c0166a6.f473c;
                                c0166a11.f473c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = c0166a5.f471a;
                                c0166a12.f471a.set(pointF18.x, pointF18.y);
                                i17++;
                            }
                            i16++;
                            arrayList5 = arrayList5;
                            fFloatValue = f12;
                            z15 = z16;
                            c1593q4 = c1593q4;
                            c1593q5 = c1593q5;
                            c1593q = c1593q3;
                        }
                        c1593q = c1593q10;
                    }
                }
                size5 = i11 - 1;
                c1593q4 = c1593q4;
                c1593q5 = c1593q5;
            }
        } else {
            c1593q = c1593q8;
        }
        C1593q c1593q12 = c1593q4;
        C1593q c1593q13 = c1593q5;
        Path path = this.f46568j;
        AbstractC5363f.m12851d(c1593q, path);
        if (this.f46545e == null) {
            return path;
        }
        if (this.f46569k == null) {
            this.f46569k = new Path();
            this.f46570l = new Path();
        }
        AbstractC5363f.m12851d(c1593q12, this.f46569k);
        if (c1593q13 != null) {
            c1593q2 = c1593q13;
            AbstractC5363f.m12851d(c1593q2, this.f46570l);
        } else {
            c1593q2 = c1593q13;
        }
        C4679l c4679l = this.f46545e;
        float f26 = c5662a.f25775g;
        float fFloatValue2 = c5662a.f25776h.floatValue();
        C1593q c1593q14 = c1593q2;
        Path path2 = this.f46569k;
        return (Path) c4679l.m12135G(f26, fFloatValue2, path2, c1593q14 == null ? path2 : this.f46570l, f11, m21813e(), this.f46544d);
    }
}
