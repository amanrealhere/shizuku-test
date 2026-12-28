package p576y7;

import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p214i8.C5662a;

/* JADX INFO: renamed from: y7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C12284i extends AbstractC12286k {
    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: g */
    public final Object mo21815g(C5662a c5662a, float f11) {
        return Float.valueOf(m21824m(c5662a, f11));
    }

    /* JADX INFO: renamed from: l */
    public final float m21823l() {
        return m21824m(m21810b(), m21812d());
    }

    /* JADX INFO: renamed from: m */
    public final float m21824m(C5662a c5662a, float f11) {
        float f12;
        Object obj = c5662a.f25770b;
        Object obj2 = c5662a.f25770b;
        if (obj == null || c5662a.f25771c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C4679l c4679l = this.f46545e;
        if (c4679l != null) {
            f12 = f11;
            Float f13 = (Float) c4679l.m12135G(c5662a.f25775g, c5662a.f25776h.floatValue(), (Float) obj2, (Float) c5662a.f25771c, f12, m21813e(), this.f46544d);
            if (f13 != null) {
                return f13.floatValue();
            }
        } else {
            f12 = f11;
        }
        if (c5662a.f25777i == -3987645.8f) {
            c5662a.f25777i = ((Float) obj2).floatValue();
        }
        float f14 = c5662a.f25777i;
        if (c5662a.f25778j == -3987645.8f) {
            c5662a.f25778j = ((Float) c5662a.f25771c).floatValue();
        }
        return AbstractC5363f.m12852e(f14, c5662a.f25778j, f12);
    }
}
