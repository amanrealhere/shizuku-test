package p543x7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p009a8.C0171f;
import p031b8.C1079b;
import p031b8.C1082e;
import p048c8.C1591o;
import p087d8.AbstractC3957c;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p498v7.C10718w;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12284i;
import p576y7.C12292q;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.r */
/* JADX INFO: loaded from: classes.dex */
public final class C11645r implements InterfaceC11632e, InterfaceC11641n, InterfaceC11637j, InterfaceC12276a, InterfaceC11638k {

    /* JADX INFO: renamed from: a */
    public final Matrix f45133a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Path f45134b = new Path();

    /* JADX INFO: renamed from: c */
    public final C10718w f45135c;

    /* JADX INFO: renamed from: d */
    public final AbstractC3957c f45136d;

    /* JADX INFO: renamed from: e */
    public final String f45137e;

    /* JADX INFO: renamed from: f */
    public final boolean f45138f;

    /* JADX INFO: renamed from: g */
    public final C12284i f45139g;

    /* JADX INFO: renamed from: h */
    public final C12284i f45140h;

    /* JADX INFO: renamed from: i */
    public final C12292q f45141i;

    /* JADX INFO: renamed from: j */
    public C11631d f45142j;

    public C11645r(C10718w c10718w, AbstractC3957c abstractC3957c, C1591o c1591o) {
        this.f45135c = c10718w;
        this.f45136d = abstractC3957c;
        this.f45137e = (String) c1591o.f6495b;
        this.f45138f = c1591o.f6497d;
        AbstractC12280e abstractC12280eMo2684u0 = c1591o.f6496c.mo2684u0();
        this.f45139g = (C12284i) abstractC12280eMo2684u0;
        abstractC3957c.m11385d(abstractC12280eMo2684u0);
        abstractC12280eMo2684u0.m21809a(this);
        AbstractC12280e abstractC12280eMo2684u1 = ((C1079b) c1591o.f6498e).mo2684u0();
        this.f45140h = (C12284i) abstractC12280eMo2684u1;
        abstractC3957c.m11385d(abstractC12280eMo2684u1);
        abstractC12280eMo2684u1.m21809a(this);
        C1082e c1082e = (C1082e) c1591o.f6499f;
        c1082e.getClass();
        C12292q c12292q = new C12292q(c1082e);
        this.f45141i = c12292q;
        c12292q.m21828a(abstractC3957c);
        c12292q.m21829b(this);
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f45135c.invalidateSelf();
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
        this.f45142j.mo11383b(list, list2);
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        this.f45142j.mo11384c(rectF, matrix, z9);
    }

    @Override // p543x7.InterfaceC11637j
    /* JADX INFO: renamed from: d */
    public final void mo20938d(ListIterator listIterator) {
        if (this.f45142j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((InterfaceC11630c) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f45142j = new C11631d(this.f45135c, this.f45136d, "Repeater", this.f45138f, arrayList, null);
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: e */
    public final void mo11386e(Canvas canvas, Matrix matrix, int i11) {
        float fFloatValue = ((Float) this.f45139g.mo21814f()).floatValue();
        float fFloatValue2 = ((Float) this.f45140h.mo21814f()).floatValue();
        C12292q c12292q = this.f45141i;
        float fFloatValue3 = ((Float) c12292q.f46593m.mo21814f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) c12292q.f46594n.mo21814f()).floatValue() / 100.0f;
        for (int i12 = ((int) fFloatValue) - 1; i12 >= 0; i12--) {
            Matrix matrix2 = this.f45133a;
            matrix2.set(matrix);
            float f11 = i12;
            matrix2.preConcat(c12292q.m21833f(f11 + fFloatValue2));
            this.f45142j.mo11386e(canvas, matrix2, (int) (AbstractC5363f.m12852e(fFloatValue3, fFloatValue4, f11 / fFloatValue) * i11));
        }
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: f */
    public final void mo405f(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        AbstractC5363f.m12853f(c0171f, i11, arrayList, c0171f2, this);
        for (int i12 = 0; i12 < this.f45142j.f45040h.size(); i12++) {
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) this.f45142j.f45040h.get(i12);
            if (interfaceC11630c instanceof InterfaceC11638k) {
                AbstractC5363f.m12853f(c0171f, i11, arrayList, c0171f2, (InterfaceC11638k) interfaceC11630c);
            }
        }
    }

    @Override // p543x7.InterfaceC11641n
    /* JADX INFO: renamed from: g */
    public final Path mo20933g() {
        Path pathMo20933g = this.f45142j.mo20933g();
        Path path = this.f45134b;
        path.reset();
        float fFloatValue = ((Float) this.f45139g.mo21814f()).floatValue();
        float fFloatValue2 = ((Float) this.f45140h.mo21814f()).floatValue();
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            Matrix matrixM21833f = this.f45141i.m21833f(i11 + fFloatValue2);
            Matrix matrix = this.f45133a;
            matrix.set(matrixM21833f);
            path.addPath(pathMo20933g, matrix);
        }
        return path;
    }

    @Override // p543x7.InterfaceC11630c
    public final String getName() {
        return this.f45137e;
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        if (this.f45141i.m21830c(c4679l, obj)) {
            return;
        }
        if (obj == InterfaceC10721z.f42821p) {
            this.f45139g.m21819k(c4679l);
        } else if (obj == InterfaceC10721z.f42822q) {
            this.f45140h.m21819k(c4679l);
        }
    }
}
