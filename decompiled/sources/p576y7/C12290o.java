package p576y7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import p143f9.C4679l;
import p214i8.C5662a;

/* JADX INFO: renamed from: y7.o */
/* JADX INFO: loaded from: classes.dex */
public final class C12290o extends AbstractC12280e {

    /* JADX INFO: renamed from: i */
    public final PointF f46572i;

    /* JADX INFO: renamed from: j */
    public final PointF f46573j;

    /* JADX INFO: renamed from: k */
    public final C12284i f46574k;

    /* JADX INFO: renamed from: l */
    public final C12284i f46575l;

    /* JADX INFO: renamed from: m */
    public C4679l f46576m;

    /* JADX INFO: renamed from: n */
    public C4679l f46577n;

    public C12290o(C12284i c12284i, C12284i c12284i2) {
        super(Collections.EMPTY_LIST);
        this.f46572i = new PointF();
        this.f46573j = new PointF();
        this.f46574k = c12284i;
        this.f46575l = c12284i2;
        mo21818j(this.f46544d);
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: f */
    public final Object mo21814f() {
        return m21827l(0.0f);
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ Object mo21815g(C5662a c5662a, float f11) {
        return m21827l(f11);
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: j */
    public final void mo21818j(float f11) {
        C12284i c12284i = this.f46574k;
        c12284i.mo21818j(f11);
        C12284i c12284i2 = this.f46575l;
        c12284i2.mo21818j(f11);
        this.f46572i.set(((Float) c12284i.mo21814f()).floatValue(), ((Float) c12284i2.mo21814f()).floatValue());
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f46541a;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((InterfaceC12276a) arrayList.get(i11)).mo11382a();
            i11++;
        }
    }

    /* JADX INFO: renamed from: l */
    public final PointF m21827l(float f11) {
        float f12;
        Float f13;
        C12284i c12284i;
        C5662a c5662aM21810b;
        C12284i c12284i2;
        C5662a c5662aM21810b2;
        Float f14 = null;
        if (this.f46576m == null || (c5662aM21810b2 = (c12284i2 = this.f46574k).m21810b()) == null) {
            f12 = f11;
            f13 = null;
        } else {
            float fM21812d = c12284i2.m21812d();
            Float f15 = c5662aM21810b2.f25776h;
            C4679l c4679l = this.f46576m;
            float f16 = c5662aM21810b2.f25775g;
            f12 = f11;
            f13 = (Float) c4679l.m12135G(f16, f15 == null ? f16 : f15.floatValue(), (Float) c5662aM21810b2.f25770b, (Float) c5662aM21810b2.f25771c, f11, f11, fM21812d);
        }
        if (this.f46577n != null && (c5662aM21810b = (c12284i = this.f46575l).m21810b()) != null) {
            float fM21812d2 = c12284i.m21812d();
            Float f17 = c5662aM21810b.f25776h;
            C4679l c4679l2 = this.f46577n;
            float f18 = c5662aM21810b.f25775g;
            f14 = (Float) c4679l2.m12135G(f18, f17 == null ? f18 : f17.floatValue(), (Float) c5662aM21810b.f25770b, (Float) c5662aM21810b.f25771c, f12, f12, fM21812d2);
        }
        PointF pointF = this.f46572i;
        PointF pointF2 = this.f46573j;
        if (f13 == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f13.floatValue(), 0.0f);
        }
        if (f14 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f14.floatValue());
        return pointF2;
    }
}
