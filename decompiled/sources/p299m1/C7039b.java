package p299m1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;
import p274l1.C6518c;
import p274l1.C6519d;
import p403qr.C8626f1;

/* JADX INFO: renamed from: m1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7039b implements InterfaceC7062n {

    /* JADX INFO: renamed from: a */
    public Canvas f30150a = AbstractC7041c.f30153a;

    /* JADX INFO: renamed from: b */
    public Rect f30151b;

    /* JADX INFO: renamed from: c */
    public Rect f30152c;

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: a */
    public final void mo15243a(C7047f c7047f, long j11, long j12, long j13, C8626f1 c8626f1) {
        if (this.f30151b == null) {
            this.f30151b = new Rect();
            this.f30152c = new Rect();
        }
        Canvas canvas = this.f30150a;
        if (c7047f == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
        }
        Bitmap bitmap = c7047f.f30157a;
        Rect rect = this.f30151b;
        AbstractC6405j.m14275c(rect);
        int i11 = (int) (j11 >> 32);
        rect.left = i11;
        int i12 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
        rect.top = i12;
        rect.right = i11 + ((int) (j12 >> 32));
        rect.bottom = i12 + ((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white));
        Rect rect2 = this.f30152c;
        AbstractC6405j.m14275c(rect2);
        int i13 = (int) 0;
        rect2.left = i13;
        int i14 = (int) 0;
        rect2.top = i14;
        rect2.right = i13 + ((int) (j13 >> 32));
        rect2.bottom = i14 + ((int) (j13 & SeslTokenColorPrimitives.basic_token_gray_white));
        canvas.drawBitmap(bitmap, rect, rect2, (Paint) c8626f1.f36354b);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: b */
    public final void mo15244b(float f11, float f12) {
        this.f30150a.scale(f11, f12);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: c */
    public final void mo15245c(InterfaceC7042c0 interfaceC7042c0) {
        Canvas canvas = this.f30150a;
        if (!(interfaceC7042c0 instanceof C7051h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C7051h) interfaceC7042c0).f30180a, Region.Op.INTERSECT);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: d */
    public final void mo15246d(C6519d c6519d, C8626f1 c8626f1) {
        this.f30150a.saveLayer(c6519d.f28598a, c6519d.f28599b, c6519d.f28600c, c6519d.f28601d, (Paint) c8626f1.f36354b, 31);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: e */
    public final void mo15247e(InterfaceC7042c0 interfaceC7042c0, C8626f1 c8626f1) {
        Canvas canvas = this.f30150a;
        if (!(interfaceC7042c0 instanceof C7051h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C7051h) interfaceC7042c0).f30180a, (Paint) c8626f1.f36354b);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: f */
    public final void mo15248f() {
        C7063o.f30204a.m15304a(this.f30150a, false);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: g */
    public final void mo15249g(float f11, long j11, C8626f1 c8626f1) {
        this.f30150a.drawCircle(C6518c.m14522d(j11), C6518c.m14523e(j11), f11, (Paint) c8626f1.f36354b);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: h */
    public final void mo15250h(float[] fArr) {
        int i11 = 0;
        while (i11 < 4) {
            int i12 = 0;
            while (i12 < 4) {
                if (fArr[(i11 * 4) + i12] != (i11 == i12 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    float f11 = fArr[0];
                    float f12 = fArr[1];
                    float f13 = fArr[2];
                    float f14 = fArr[3];
                    float f15 = fArr[4];
                    float f16 = fArr[5];
                    float f17 = fArr[6];
                    float f18 = fArr[7];
                    float f19 = fArr[8];
                    float f21 = fArr[12];
                    float f22 = fArr[13];
                    float f23 = fArr[15];
                    fArr[0] = f11;
                    fArr[1] = f15;
                    fArr[2] = f21;
                    fArr[3] = f12;
                    fArr[4] = f16;
                    fArr[5] = f22;
                    fArr[6] = f14;
                    fArr[7] = f18;
                    fArr[8] = f23;
                    matrix.setValues(fArr);
                    fArr[0] = f11;
                    fArr[1] = f12;
                    fArr[2] = f13;
                    fArr[3] = f14;
                    fArr[4] = f15;
                    fArr[5] = f16;
                    fArr[6] = f17;
                    fArr[7] = f18;
                    fArr[8] = f19;
                    this.f30150a.concat(matrix);
                    return;
                }
                i12++;
            }
            i11++;
        }
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: i */
    public final void mo15251i(float f11, float f12, float f13, float f14, C8626f1 c8626f1) {
        this.f30150a.drawRect(f11, f12, f13, f14, (Paint) c8626f1.f36354b);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: j */
    public final void mo15252j(long j11, long j12, C8626f1 c8626f1) {
        this.f30150a.drawLine(C6518c.m14522d(j11), C6518c.m14523e(j11), C6518c.m14522d(j12), C6518c.m14523e(j12), (Paint) c8626f1.f36354b);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: k */
    public final void mo15253k(float f11, float f12, float f13, float f14, float f15, float f16, C8626f1 c8626f1) {
        this.f30150a.drawRoundRect(f11, f12, f13, f14, f15, f16, (Paint) c8626f1.f36354b);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: l */
    public final void mo15254l(float f11, float f12, float f13, float f14, int i11) {
        this.f30150a.clipRect(f11, f12, f13, f14, i11 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: m */
    public final void mo15255m(float f11, float f12) {
        this.f30150a.translate(f11, f12);
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: n */
    public final void mo15256n() {
        this.f30150a.restore();
    }

    @Override // p299m1.InterfaceC7062n
    /* JADX INFO: renamed from: p */
    public final void mo15257p() {
        C7063o.f30204a.m15304a(this.f30150a, true);
    }

    @Override // p299m1.InterfaceC7062n
    public final void save() {
        this.f30150a.save();
    }
}
