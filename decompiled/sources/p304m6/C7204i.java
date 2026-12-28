package p304m6;

import ac.C0222h;
import android.content.res.ColorStateList;
import android.graphics.Paint;

/* JADX INFO: renamed from: m6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7204i extends AbstractC7207l {

    /* JADX INFO: renamed from: d */
    public C0222h f30570d;

    /* JADX INFO: renamed from: e */
    public float f30571e;

    /* JADX INFO: renamed from: f */
    public C0222h f30572f;

    /* JADX INFO: renamed from: g */
    public float f30573g;

    /* JADX INFO: renamed from: h */
    public float f30574h;

    /* JADX INFO: renamed from: i */
    public float f30575i;

    /* JADX INFO: renamed from: j */
    public float f30576j;

    /* JADX INFO: renamed from: k */
    public float f30577k;

    /* JADX INFO: renamed from: l */
    public Paint.Cap f30578l;

    /* JADX INFO: renamed from: m */
    public Paint.Join f30579m;

    /* JADX INFO: renamed from: n */
    public float f30580n;

    @Override // p304m6.AbstractC7206k
    /* JADX INFO: renamed from: a */
    public final boolean mo15518a() {
        return this.f30572f.m543p() || this.f30570d.m543p();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // p304m6.AbstractC7206k
    /* JADX INFO: renamed from: b */
    public final boolean mo15519b(int[] iArr) {
        boolean z9;
        C0222h c0222h = this.f30572f;
        boolean z11 = true;
        if (c0222h.m543p()) {
            ColorStateList colorStateList = (ColorStateList) c0222h.f678d;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != c0222h.f676b) {
                c0222h.f676b = colorForState;
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        C0222h c0222h2 = this.f30570d;
        if (c0222h2.m543p()) {
            ColorStateList colorStateList2 = (ColorStateList) c0222h2.f678d;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != c0222h2.f676b) {
                c0222h2.f676b = colorForState2;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        return z9 | z11;
    }

    public float getFillAlpha() {
        return this.f30574h;
    }

    public int getFillColor() {
        return this.f30572f.f676b;
    }

    public float getStrokeAlpha() {
        return this.f30573g;
    }

    public int getStrokeColor() {
        return this.f30570d.f676b;
    }

    public float getStrokeWidth() {
        return this.f30571e;
    }

    public float getTrimPathEnd() {
        return this.f30576j;
    }

    public float getTrimPathOffset() {
        return this.f30577k;
    }

    public float getTrimPathStart() {
        return this.f30575i;
    }

    public void setFillAlpha(float f11) {
        this.f30574h = f11;
    }

    public void setFillColor(int i11) {
        this.f30572f.f676b = i11;
    }

    public void setStrokeAlpha(float f11) {
        this.f30573g = f11;
    }

    public void setStrokeColor(int i11) {
        this.f30570d.f676b = i11;
    }

    public void setStrokeWidth(float f11) {
        this.f30571e = f11;
    }

    public void setTrimPathEnd(float f11) {
        this.f30576j = f11;
    }

    public void setTrimPathOffset(float f11) {
        this.f30577k = f11;
    }

    public void setTrimPathStart(float f11) {
        this.f30575i = f11;
    }
}
