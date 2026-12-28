package p576y7;

import android.graphics.PointF;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import p048c8.C1579c;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p214i8.C5662a;
import p214i8.C5663b;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11140k1;

/* JADX INFO: renamed from: y7.j */
/* JADX INFO: loaded from: classes.dex */
public final class C12285j extends AbstractC12286k {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f46558i;

    /* JADX INFO: renamed from: j */
    public final Object f46559j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12285j(int i11, List list) {
        super(list);
        this.f46558i = i11;
        switch (i11) {
            case 1:
                super(list);
                this.f46559j = new PointF();
                break;
            case 2:
                super(list);
                this.f46559j = new C5663b();
                break;
            default:
                int iMax = 0;
                for (int i12 = 0; i12 < list.size(); i12++) {
                    C1579c c1579c = (C1579c) ((C5662a) list.get(i12)).f25770b;
                    if (c1579c != null) {
                        iMax = Math.max(iMax, c1579c.f6454b.length);
                    }
                }
                this.f46559j = new C1579c(new int[iMax], new float[iMax]);
                break;
        }
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: g */
    public final Object mo21815g(C5662a c5662a, float f11) {
        Object obj;
        float f12;
        switch (this.f46558i) {
            case 0:
                C1579c c1579c = (C1579c) this.f46559j;
                C1579c c1579c2 = (C1579c) c5662a.f25770b;
                C1579c c1579c3 = (C1579c) c5662a.f25771c;
                int[] iArr = c1579c.f6454b;
                float[] fArr = c1579c.f6453a;
                boolean zEquals = c1579c2.equals(c1579c3);
                int[] iArr2 = c1579c2.f6454b;
                if (zEquals || f11 <= 0.0f) {
                    c1579c.m3448a(c1579c2);
                } else if (f11 >= 1.0f) {
                    c1579c.m3448a(c1579c3);
                } else {
                    int length = iArr2.length;
                    int[] iArr3 = c1579c3.f6454b;
                    if (length != iArr3.length) {
                        StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb2.append(iArr2.length);
                        sb2.append(" vs ");
                        throw new IllegalArgumentException(AbstractC6317a.m14169m(sb2, iArr3.length, ")"));
                    }
                    for (int i11 = 0; i11 < iArr2.length; i11++) {
                        fArr[i11] = AbstractC5363f.m12852e(c1579c2.f6453a[i11], c1579c3.f6453a[i11], f11);
                        iArr[i11] = AbstractC11140k1.m20438c(f11, iArr2[i11], iArr3[i11]);
                    }
                    for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
                        fArr[length2] = fArr[iArr2.length - 1];
                        iArr[length2] = iArr[iArr2.length - 1];
                    }
                }
                return c1579c;
            case 1:
                return m21825l(c5662a, f11, f11, f11);
            default:
                C5663b c5663b = (C5663b) this.f46559j;
                Object obj2 = c5662a.f25770b;
                if (obj2 == null || (obj = c5662a.f25771c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                C5663b c5663b2 = (C5663b) obj2;
                C5663b c5663b3 = (C5663b) obj;
                C4679l c4679l = this.f46545e;
                if (c4679l != null) {
                    f12 = f11;
                    C5663b c5663b4 = (C5663b) c4679l.m12135G(c5662a.f25775g, c5662a.f25776h.floatValue(), c5663b2, c5663b3, f12, m21813e(), this.f46544d);
                    if (c5663b4 != null) {
                        return c5663b4;
                    }
                } else {
                    f12 = f11;
                }
                float fM12852e = AbstractC5363f.m12852e(c5663b2.f25785a, c5663b3.f25785a, f12);
                float fM12852e2 = AbstractC5363f.m12852e(c5663b2.f25786b, c5663b3.f25786b, f12);
                c5663b.f25785a = fM12852e;
                c5663b.f25786b = fM12852e2;
                return c5663b;
        }
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ Object mo21816h(C5662a c5662a, float f11, float f12, float f13) {
        switch (this.f46558i) {
            case 1:
                return m21825l(c5662a, f11, f12, f13);
            default:
                return super.mo21816h(c5662a, f11, f12, f13);
        }
    }

    /* JADX INFO: renamed from: l */
    public PointF m21825l(C5662a c5662a, float f11, float f12, float f13) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.f46559j;
        Object obj2 = c5662a.f25770b;
        if (obj2 == null || (obj = c5662a.f25771c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        C4679l c4679l = this.f46545e;
        if (c4679l != null && (pointF = (PointF) c4679l.m12135G(c5662a.f25775g, c5662a.f25776h.floatValue(), pointF3, pointF4, f11, m21813e(), this.f46544d)) != null) {
            return pointF;
        }
        float f14 = pointF3.x;
        float fM8484a = AbstractC2834b.m8484a(pointF4.x, f14, f12, f14);
        float f15 = pointF3.y;
        pointF2.set(fM8484a, AbstractC2834b.m8484a(pointF4.y, f15, f13, f15));
        return pointF2;
    }
}
