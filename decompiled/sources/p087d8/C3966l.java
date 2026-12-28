package p087d8;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import p143f9.C4679l;
import p498v7.C10718w;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12293r;

/* JADX INFO: renamed from: d8.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3966l extends AbstractC3957c {

    /* JADX INFO: renamed from: C */
    public final RectF f20647C;

    /* JADX INFO: renamed from: D */
    public final C3967m f20648D;

    /* JADX INFO: renamed from: E */
    public final float[] f20649E;

    /* JADX INFO: renamed from: F */
    public final Path f20650F;

    /* JADX INFO: renamed from: G */
    public final C3963i f20651G;

    /* JADX INFO: renamed from: H */
    public C12293r f20652H;

    /* JADX INFO: renamed from: I */
    public C12293r f20653I;

    public C3966l(C10718w c10718w, C3963i c3963i) {
        super(c10718w, c3963i);
        this.f20647C = new RectF();
        C3967m c3967m = new C3967m();
        this.f20648D = c3967m;
        this.f20649E = new float[8];
        this.f20650F = new Path();
        this.f20651G = c3963i;
        c3967m.setAlpha(0);
        c3967m.setStyle(Paint.Style.FILL);
        c3967m.setColor(c3963i.f20631l);
    }

    @Override // p087d8.AbstractC3957c, p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        super.mo11384c(rectF, matrix, z9);
        C3963i c3963i = this.f20651G;
        float f11 = c3963i.f20629j;
        float f12 = c3963i.f20630k;
        RectF rectF2 = this.f20647C;
        rectF2.set(0.0f, 0.0f, f11, f12);
        this.f20593n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // p087d8.AbstractC3957c, p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        super.mo406h(c4679l, obj);
        if (obj == InterfaceC10721z.f42800F) {
            this.f20652H = new C12293r(c4679l, null);
        } else if (obj == 1) {
            this.f20653I = new C12293r(c4679l, null);
        }
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: j */
    public final void mo11388j(Canvas canvas, Matrix matrix, int i11) {
        C3963i c3963i = this.f20651G;
        int iAlpha = Color.alpha(c3963i.f20631l);
        if (iAlpha == 0) {
            return;
        }
        C12293r c12293r = this.f20653I;
        Integer num = c12293r == null ? null : (Integer) c12293r.mo21814f();
        C3967m c3967m = this.f20648D;
        if (num != null) {
            c3967m.setColor(num.intValue());
        } else {
            c3967m.setColor(c3963i.f20631l);
        }
        AbstractC12280e abstractC12280e = this.f20602w.f46590j;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (abstractC12280e == null ? 100 : ((Integer) abstractC12280e.mo21814f()).intValue())) / 100.0f) * (i11 / 255.0f) * 255.0f);
        c3967m.setAlpha(iIntValue);
        C12293r c12293r2 = this.f20652H;
        if (c12293r2 != null) {
            c3967m.setColorFilter((ColorFilter) c12293r2.mo21814f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f20649E;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f11 = c3963i.f20629j;
            fArr[2] = f11;
            fArr[3] = 0.0f;
            fArr[4] = f11;
            float f12 = c3963i.f20630k;
            fArr[5] = f12;
            fArr[6] = 0.0f;
            fArr[7] = f12;
            matrix.mapPoints(fArr);
            Path path = this.f20650F;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, c3967m);
        }
    }
}
