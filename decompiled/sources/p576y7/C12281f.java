package p576y7;

import android.graphics.PointF;
import java.util.List;
import p009a8.C0168c;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p214i8.C5662a;
import p522w9.AbstractC11140k1;

/* JADX INFO: renamed from: y7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C12281f extends AbstractC12286k {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f46549i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12281f(int i11, List list) {
        super(list);
        this.f46549i = i11;
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: g */
    public final Object mo21815g(C5662a c5662a, float f11) {
        Object obj;
        switch (this.f46549i) {
            case 0:
                return Integer.valueOf(m21820l(c5662a, f11));
            case 1:
                return Integer.valueOf(m21820l(c5662a, f11));
            default:
                Object obj2 = c5662a.f25770b;
                C4679l c4679l = this.f46545e;
                if (c4679l == null) {
                    return (f11 != 1.0f || (obj = c5662a.f25771c) == null) ? (C0168c) obj2 : (C0168c) obj;
                }
                float f12 = c5662a.f25775g;
                Float f13 = c5662a.f25776h;
                float fFloatValue = f13 == null ? Float.MAX_VALUE : f13.floatValue();
                C0168c c0168c = (C0168c) obj2;
                Object obj3 = c5662a.f25771c;
                return (C0168c) c4679l.m12135G(f12, fFloatValue, c0168c, obj3 == null ? c0168c : (C0168c) obj3, f11, m21812d(), this.f46544d);
        }
    }

    /* JADX INFO: renamed from: l */
    public int m21820l(C5662a c5662a, float f11) {
        Float f12;
        Integer num;
        float f13;
        switch (this.f46549i) {
            case 0:
                Object obj = c5662a.f25770b;
                Object obj2 = c5662a.f25770b;
                if (obj == null || c5662a.f25771c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                C4679l c4679l = this.f46545e;
                return (c4679l == null || (f12 = c5662a.f25776h) == null || (num = (Integer) c4679l.m12135G(c5662a.f25775g, f12.floatValue(), (Integer) obj2, (Integer) c5662a.f25771c, f11, m21813e(), this.f46544d)) == null) ? AbstractC11140k1.m20438c(AbstractC5363f.m12849b(f11, 0.0f, 1.0f), ((Integer) obj2).intValue(), ((Integer) c5662a.f25771c).intValue()) : num.intValue();
            default:
                Object obj3 = c5662a.f25770b;
                Object obj4 = c5662a.f25770b;
                if (obj3 == null || c5662a.f25771c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                C4679l c4679l2 = this.f46545e;
                if (c4679l2 != null) {
                    f13 = f11;
                    Integer num2 = (Integer) c4679l2.m12135G(c5662a.f25775g, c5662a.f25776h.floatValue(), (Integer) obj4, (Integer) c5662a.f25771c, f13, m21813e(), this.f46544d);
                    if (num2 != null) {
                        return num2.intValue();
                    }
                } else {
                    f13 = f11;
                }
                if (c5662a.f25779k == 784923401) {
                    c5662a.f25779k = ((Integer) obj4).intValue();
                }
                int i11 = c5662a.f25779k;
                if (c5662a.f25780l == 784923401) {
                    c5662a.f25780l = ((Integer) c5662a.f25771c).intValue();
                }
                int i12 = c5662a.f25780l;
                PointF pointF = AbstractC5363f.f24835a;
                return (int) (((i12 - i11) * f13) + i11);
        }
    }
}
