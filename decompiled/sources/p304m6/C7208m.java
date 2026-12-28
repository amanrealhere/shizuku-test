package p304m6;

import ac.C0222h;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import java.util.ArrayList;
import p301m3.C7143f;
import p600z.C12935e;

/* JADX INFO: renamed from: m6.m */
/* JADX INFO: loaded from: classes.dex */
public final class C7208m {

    /* JADX INFO: renamed from: p */
    public static final Matrix f30595p = new Matrix();

    /* JADX INFO: renamed from: a */
    public final Path f30596a;

    /* JADX INFO: renamed from: b */
    public final Path f30597b;

    /* JADX INFO: renamed from: c */
    public final Matrix f30598c;

    /* JADX INFO: renamed from: d */
    public Paint f30599d;

    /* JADX INFO: renamed from: e */
    public Paint f30600e;

    /* JADX INFO: renamed from: f */
    public PathMeasure f30601f;

    /* JADX INFO: renamed from: g */
    public final C7205j f30602g;

    /* JADX INFO: renamed from: h */
    public float f30603h;

    /* JADX INFO: renamed from: i */
    public float f30604i;

    /* JADX INFO: renamed from: j */
    public float f30605j;

    /* JADX INFO: renamed from: k */
    public float f30606k;

    /* JADX INFO: renamed from: l */
    public int f30607l;

    /* JADX INFO: renamed from: m */
    public String f30608m;

    /* JADX INFO: renamed from: n */
    public Boolean f30609n;

    /* JADX INFO: renamed from: o */
    public final C12935e f30610o;

    public C7208m() {
        this.f30598c = new Matrix();
        this.f30603h = 0.0f;
        this.f30604i = 0.0f;
        this.f30605j = 0.0f;
        this.f30606k = 0.0f;
        this.f30607l = ScoverState.TYPE_NFC_SMART_COVER;
        this.f30608m = null;
        this.f30609n = null;
        this.f30610o = new C12935e(0);
        this.f30602g = new C7205j();
        this.f30596a = new Path();
        this.f30597b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m15521a(C7205j c7205j, Matrix matrix, Canvas canvas, int i11, int i12) {
        int i13;
        float f11;
        int i14;
        Matrix matrix2 = c7205j.f30581a;
        ArrayList arrayList = c7205j.f30582b;
        matrix2.set(matrix);
        Matrix matrix3 = c7205j.f30581a;
        matrix3.preConcat(c7205j.f30590j);
        canvas.save();
        char c11 = 0;
        int i15 = 0;
        while (i15 < arrayList.size()) {
            AbstractC7206k abstractC7206k = (AbstractC7206k) arrayList.get(i15);
            if (abstractC7206k instanceof C7205j) {
                m15521a((C7205j) abstractC7206k, matrix3, canvas, i11, i12);
            } else {
                if (abstractC7206k instanceof AbstractC7207l) {
                    AbstractC7207l abstractC7207l = (AbstractC7207l) abstractC7206k;
                    float f12 = i11 / this.f30605j;
                    float f13 = i12 / this.f30606k;
                    float fMin = Math.min(f12, f13);
                    Matrix matrix4 = this.f30598c;
                    matrix4.set(matrix3);
                    matrix4.postScale(f12, f13);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix3.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c11], fArr[1]);
                    boolean z9 = c11;
                    i13 = i15;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f14 = (fArr[z9 ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f14) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        Path path = this.f30596a;
                        path.reset();
                        C7143f[] c7143fArr = abstractC7207l.f30592a;
                        if (c7143fArr != null) {
                            C7143f.m15481b(c7143fArr, path);
                        }
                        Path path2 = this.f30597b;
                        path2.reset();
                        if (abstractC7207l instanceof C7203h) {
                            path2.setFillType(abstractC7207l.f30594c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix4);
                            canvas.clipPath(path2);
                        } else {
                            C7204i c7204i = (C7204i) abstractC7207l;
                            float f15 = c7204i.f30575i;
                            if (f15 != 0.0f || c7204i.f30576j != 1.0f) {
                                float f16 = c7204i.f30577k;
                                float f17 = (f15 + f16) % 1.0f;
                                float f18 = (c7204i.f30576j + f16) % 1.0f;
                                if (this.f30601f == null) {
                                    this.f30601f = new PathMeasure();
                                }
                                this.f30601f.setPath(path, z9);
                                float length = this.f30601f.getLength();
                                float f19 = f17 * length;
                                float f21 = f18 * length;
                                path.reset();
                                if (f19 > f21) {
                                    this.f30601f.getSegment(f19, length, path, true);
                                    f11 = 0.0f;
                                    this.f30601f.getSegment(0.0f, f21, path, true);
                                } else {
                                    f11 = 0.0f;
                                    this.f30601f.getSegment(f19, f21, path, true);
                                }
                                path.rLineTo(f11, f11);
                            }
                            path2.addPath(path, matrix4);
                            C0222h c0222h = c7204i.f30572f;
                            float f22 = 255.0f;
                            if (((Shader) c0222h.f677c) == null && c0222h.f676b == 0) {
                                f22 = 255.0f;
                                i14 = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
                            } else {
                                if (this.f30600e == null) {
                                    i14 = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
                                    Paint paint = new Paint(1);
                                    this.f30600e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                } else {
                                    i14 = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
                                }
                                Paint paint2 = this.f30600e;
                                Shader shader = (Shader) c0222h.f677c;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix4);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(c7204i.f30574h * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
                                    int i16 = c0222h.f676b;
                                    float f23 = c7204i.f30574h;
                                    PorterDuff.Mode mode = C7211p.f30624M;
                                    paint2.setColor((i16 & i14) | (((int) (Color.alpha(i16) * f23)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(c7204i.f30594c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            C0222h c0222h2 = c7204i.f30570d;
                            if (((Shader) c0222h2.f677c) != null || c0222h2.f676b != 0) {
                                if (this.f30599d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f30599d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f30599d;
                                Paint.Join join = c7204i.f30579m;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = c7204i.f30578l;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(c7204i.f30580n);
                                Shader shader2 = (Shader) c0222h2.f677c;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix4);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(c7204i.f30573g * f22));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
                                    int i17 = c0222h2.f676b;
                                    float f24 = c7204i.f30573g;
                                    PorterDuff.Mode mode2 = C7211p.f30624M;
                                    paint4.setColor((i17 & i14) | (((int) (Color.alpha(i17) * f24)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(c7204i.f30571e * fMin * fAbs);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i15 = i13 + 1;
                c11 = 0;
            }
            i13 = i15;
            i15 = i13 + 1;
            c11 = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f30607l;
    }

    public void setAlpha(float f11) {
        setRootAlpha((int) (f11 * 255.0f));
    }

    public void setRootAlpha(int i11) {
        this.f30607l = i11;
    }

    public C7208m(C7208m c7208m) {
        this.f30598c = new Matrix();
        this.f30603h = 0.0f;
        this.f30604i = 0.0f;
        this.f30605j = 0.0f;
        this.f30606k = 0.0f;
        this.f30607l = ScoverState.TYPE_NFC_SMART_COVER;
        this.f30608m = null;
        this.f30609n = null;
        C12935e c12935e = new C12935e(0);
        this.f30610o = c12935e;
        this.f30602g = new C7205j(c7208m.f30602g, c12935e);
        this.f30596a = new Path(c7208m.f30596a);
        this.f30597b = new Path(c7208m.f30597b);
        this.f30603h = c7208m.f30603h;
        this.f30604i = c7208m.f30604i;
        this.f30605j = c7208m.f30605j;
        this.f30606k = c7208m.f30606k;
        this.f30607l = c7208m.f30607l;
        this.f30608m = c7208m.f30608m;
        String str = c7208m.f30608m;
        if (str != null) {
            c12935e.put(str, this);
        }
        this.f30609n = c7208m.f30609n;
    }
}
