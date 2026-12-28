package p087d8;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p009a8.C0171f;
import p010a9.C0179d;
import p048c8.C1595s;
import p115e8.C4206c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11631d;

/* JADX INFO: renamed from: d8.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3965k extends AbstractC3957c {

    /* JADX INFO: renamed from: C */
    public final C11631d f20645C;

    /* JADX INFO: renamed from: D */
    public final C3959e f20646D;

    public C3965k(C10718w c10718w, C3963i c3963i, C3959e c3959e, C10703i c10703i) {
        super(c10718w, c3963i);
        this.f20646D = c3959e;
        C11631d c11631d = new C11631d(c10718w, this, new C1595s("__container", c3963i.f20620a, false), c10703i);
        this.f20645C = c11631d;
        List list = Collections.EMPTY_LIST;
        c11631d.mo11383b(list, list);
    }

    @Override // p087d8.AbstractC3957c, p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        super.mo11384c(rectF, matrix, z9);
        this.f20645C.mo11384c(rectF, this.f20593n, z9);
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: j */
    public final void mo11388j(Canvas canvas, Matrix matrix, int i11) {
        this.f20645C.mo11386e(canvas, matrix, i11);
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: k */
    public final C4206c mo11389k() {
        C4206c c4206c = this.f20595p.f20642w;
        return c4206c != null ? c4206c : this.f20646D.f20595p.f20642w;
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: l */
    public final C0179d mo11390l() {
        C0179d c0179d = this.f20595p.f20643x;
        return c0179d != null ? c0179d : this.f20646D.f20595p.f20643x;
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: p */
    public final void mo11394p(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        this.f20645C.mo405f(c0171f, i11, arrayList, c0171f2);
    }
}
