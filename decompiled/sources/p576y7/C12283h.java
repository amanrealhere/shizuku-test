package p576y7;

import android.graphics.Color;
import p010a9.C0179d;
import p031b8.C1078a;
import p031b8.C1079b;
import p087d8.AbstractC3957c;
import p087d8.C3967m;
import p143f9.C4679l;

/* JADX INFO: renamed from: y7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C12283h implements InterfaceC12276a {

    /* JADX INFO: renamed from: a */
    public final Object f46551a;

    /* JADX INFO: renamed from: b */
    public final C12281f f46552b;

    /* JADX INFO: renamed from: c */
    public final C12284i f46553c;

    /* JADX INFO: renamed from: d */
    public final C12284i f46554d;

    /* JADX INFO: renamed from: e */
    public final C12284i f46555e;

    /* JADX INFO: renamed from: f */
    public final C12284i f46556f;

    /* JADX INFO: renamed from: g */
    public boolean f46557g = true;

    public C12283h(InterfaceC12276a interfaceC12276a, AbstractC3957c abstractC3957c, C0179d c0179d) {
        this.f46551a = interfaceC12276a;
        AbstractC12280e abstractC12280eMo2684u0 = ((C1078a) c0179d.f523b).mo2684u0();
        this.f46552b = (C12281f) abstractC12280eMo2684u0;
        abstractC12280eMo2684u0.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u0);
        AbstractC12280e abstractC12280eMo2684u1 = ((C1079b) c0179d.f524c).mo2684u0();
        this.f46553c = (C12284i) abstractC12280eMo2684u1;
        abstractC12280eMo2684u1.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u1);
        AbstractC12280e abstractC12280eMo2684u2 = ((C1079b) c0179d.f525d).mo2684u0();
        this.f46554d = (C12284i) abstractC12280eMo2684u2;
        abstractC12280eMo2684u2.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u2);
        AbstractC12280e abstractC12280eMo2684u3 = ((C1079b) c0179d.f526e).mo2684u0();
        this.f46555e = (C12284i) abstractC12280eMo2684u3;
        abstractC12280eMo2684u3.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u3);
        AbstractC12280e abstractC12280eMo2684u4 = ((C1079b) c0179d.f527f).mo2684u0();
        this.f46556f = (C12284i) abstractC12280eMo2684u4;
        abstractC12280eMo2684u4.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u4);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, y7.a] */
    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f46557g = true;
        this.f46551a.mo11382a();
    }

    /* JADX INFO: renamed from: b */
    public final void m21821b(C3967m c3967m) {
        if (this.f46557g) {
            this.f46557g = false;
            double dFloatValue = ((double) ((Float) this.f46554d.mo21814f()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.f46555e.mo21814f()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.f46552b.mo21814f()).intValue();
            c3967m.setShadowLayer(((Float) this.f46556f.mo21814f()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.f46553c.mo21814f()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m21822c(C4679l c4679l) {
        this.f46553c.m21819k(new C12282g(c4679l));
    }
}
