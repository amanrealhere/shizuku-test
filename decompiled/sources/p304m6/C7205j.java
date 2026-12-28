package p304m6;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import p600z.C12935e;

/* JADX INFO: renamed from: m6.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7205j extends AbstractC7206k {

    /* JADX INFO: renamed from: a */
    public final Matrix f30581a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f30582b;

    /* JADX INFO: renamed from: c */
    public float f30583c;

    /* JADX INFO: renamed from: d */
    public float f30584d;

    /* JADX INFO: renamed from: e */
    public float f30585e;

    /* JADX INFO: renamed from: f */
    public float f30586f;

    /* JADX INFO: renamed from: g */
    public float f30587g;

    /* JADX INFO: renamed from: h */
    public float f30588h;

    /* JADX INFO: renamed from: i */
    public float f30589i;

    /* JADX INFO: renamed from: j */
    public final Matrix f30590j;

    /* JADX INFO: renamed from: k */
    public String f30591k;

    public C7205j() {
        this.f30581a = new Matrix();
        this.f30582b = new ArrayList();
        this.f30583c = 0.0f;
        this.f30584d = 0.0f;
        this.f30585e = 0.0f;
        this.f30586f = 1.0f;
        this.f30587g = 1.0f;
        this.f30588h = 0.0f;
        this.f30589i = 0.0f;
        this.f30590j = new Matrix();
        this.f30591k = null;
    }

    @Override // p304m6.AbstractC7206k
    /* JADX INFO: renamed from: a */
    public final boolean mo15518a() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f30582b;
            if (i11 >= arrayList.size()) {
                return false;
            }
            if (((AbstractC7206k) arrayList.get(i11)).mo15518a()) {
                return true;
            }
            i11++;
        }
    }

    @Override // p304m6.AbstractC7206k
    /* JADX INFO: renamed from: b */
    public final boolean mo15519b(int[] iArr) {
        int i11 = 0;
        boolean zMo15519b = false;
        while (true) {
            ArrayList arrayList = this.f30582b;
            if (i11 >= arrayList.size()) {
                return zMo15519b;
            }
            zMo15519b |= ((AbstractC7206k) arrayList.get(i11)).mo15519b(iArr);
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m15520c() {
        Matrix matrix = this.f30590j;
        matrix.reset();
        matrix.postTranslate(-this.f30584d, -this.f30585e);
        matrix.postScale(this.f30586f, this.f30587g);
        matrix.postRotate(this.f30583c, 0.0f, 0.0f);
        matrix.postTranslate(this.f30588h + this.f30584d, this.f30589i + this.f30585e);
    }

    public String getGroupName() {
        return this.f30591k;
    }

    public Matrix getLocalMatrix() {
        return this.f30590j;
    }

    public float getPivotX() {
        return this.f30584d;
    }

    public float getPivotY() {
        return this.f30585e;
    }

    public float getRotation() {
        return this.f30583c;
    }

    public float getScaleX() {
        return this.f30586f;
    }

    public float getScaleY() {
        return this.f30587g;
    }

    public float getTranslateX() {
        return this.f30588h;
    }

    public float getTranslateY() {
        return this.f30589i;
    }

    public void setPivotX(float f11) {
        if (f11 != this.f30584d) {
            this.f30584d = f11;
            m15520c();
        }
    }

    public void setPivotY(float f11) {
        if (f11 != this.f30585e) {
            this.f30585e = f11;
            m15520c();
        }
    }

    public void setRotation(float f11) {
        if (f11 != this.f30583c) {
            this.f30583c = f11;
            m15520c();
        }
    }

    public void setScaleX(float f11) {
        if (f11 != this.f30586f) {
            this.f30586f = f11;
            m15520c();
        }
    }

    public void setScaleY(float f11) {
        if (f11 != this.f30587g) {
            this.f30587g = f11;
            m15520c();
        }
    }

    public void setTranslateX(float f11) {
        if (f11 != this.f30588h) {
            this.f30588h = f11;
            m15520c();
        }
    }

    public void setTranslateY(float f11) {
        if (f11 != this.f30589i) {
            this.f30589i = f11;
            m15520c();
        }
    }

    public C7205j(C7205j c7205j, C12935e c12935e) {
        AbstractC7207l c7203h;
        this.f30581a = new Matrix();
        this.f30582b = new ArrayList();
        this.f30583c = 0.0f;
        this.f30584d = 0.0f;
        this.f30585e = 0.0f;
        this.f30586f = 1.0f;
        this.f30587g = 1.0f;
        this.f30588h = 0.0f;
        this.f30589i = 0.0f;
        Matrix matrix = new Matrix();
        this.f30590j = matrix;
        this.f30591k = null;
        this.f30583c = c7205j.f30583c;
        this.f30584d = c7205j.f30584d;
        this.f30585e = c7205j.f30585e;
        this.f30586f = c7205j.f30586f;
        this.f30587g = c7205j.f30587g;
        this.f30588h = c7205j.f30588h;
        this.f30589i = c7205j.f30589i;
        String str = c7205j.f30591k;
        this.f30591k = str;
        if (str != null) {
            c12935e.put(str, this);
        }
        matrix.set(c7205j.f30590j);
        ArrayList arrayList = c7205j.f30582b;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Object obj = arrayList.get(i11);
            if (obj instanceof C7205j) {
                this.f30582b.add(new C7205j((C7205j) obj, c12935e));
            } else {
                if (obj instanceof C7204i) {
                    C7204i c7204i = (C7204i) obj;
                    C7204i c7204i2 = new C7204i(c7204i);
                    c7204i2.f30571e = 0.0f;
                    c7204i2.f30573g = 1.0f;
                    c7204i2.f30574h = 1.0f;
                    c7204i2.f30575i = 0.0f;
                    c7204i2.f30576j = 1.0f;
                    c7204i2.f30577k = 0.0f;
                    c7204i2.f30578l = Paint.Cap.BUTT;
                    c7204i2.f30579m = Paint.Join.MITER;
                    c7204i2.f30580n = 4.0f;
                    c7204i2.f30570d = c7204i.f30570d;
                    c7204i2.f30571e = c7204i.f30571e;
                    c7204i2.f30573g = c7204i.f30573g;
                    c7204i2.f30572f = c7204i.f30572f;
                    c7204i2.f30594c = c7204i.f30594c;
                    c7204i2.f30574h = c7204i.f30574h;
                    c7204i2.f30575i = c7204i.f30575i;
                    c7204i2.f30576j = c7204i.f30576j;
                    c7204i2.f30577k = c7204i.f30577k;
                    c7204i2.f30578l = c7204i.f30578l;
                    c7204i2.f30579m = c7204i.f30579m;
                    c7204i2.f30580n = c7204i.f30580n;
                    c7203h = c7204i2;
                } else if (obj instanceof C7203h) {
                    c7203h = new C7203h((C7203h) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f30582b.add(c7203h);
                Object obj2 = c7203h.f30593b;
                if (obj2 != null) {
                    c12935e.put(obj2, c7203h);
                }
            }
        }
    }
}
