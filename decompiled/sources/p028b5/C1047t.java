package p028b5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0231q;
import ac.C0236v;
import android.graphics.Matrix;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p081d2.AbstractC3763k0;
import p299m1.AbstractC7044d0;

/* JADX INFO: renamed from: b5.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1047t {

    /* JADX INFO: renamed from: a */
    public boolean f4671a;

    /* JADX INFO: renamed from: b */
    public boolean f4672b;

    /* JADX INFO: renamed from: c */
    public boolean f4673c;

    /* JADX INFO: renamed from: d */
    public Serializable f4674d;

    /* JADX INFO: renamed from: e */
    public Object f4675e;

    /* JADX INFO: renamed from: f */
    public Object f4676f;

    /* JADX INFO: renamed from: g */
    public Serializable f4677g;

    /* JADX INFO: renamed from: h */
    public Object f4678h;

    /* JADX WARN: Multi-variable type inference failed */
    public C1047t(Function2 function2) {
        this.f4674d = (AbstractC6406k) function2;
        this.f4671a = true;
        this.f4672b = true;
        this.f4673c = true;
    }

    /* JADX INFO: renamed from: a */
    public float[] m2592a(Object obj) {
        float[] fArrM15271k = (float[]) this.f4678h;
        if (fArrM15271k == null) {
            fArrM15271k = AbstractC7044d0.m15271k();
            this.f4678h = fArrM15271k;
        }
        if (this.f4672b) {
            this.f4673c = AbstractC3763k0.m11094l(m2593b(obj), fArrM15271k);
            this.f4672b = false;
        }
        if (this.f4673c) {
            return fArrM15271k;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: b */
    public float[] m2593b(Object obj) {
        float[] fArr = (float[]) this.f4677g;
        float[] fArr2 = fArr;
        if (fArr == null) {
            ?? M15271k = AbstractC7044d0.m15271k();
            this.f4677g = M15271k;
            fArr2 = M15271k;
        }
        if (!this.f4671a) {
            return fArr2;
        }
        Matrix matrix = (Matrix) this.f4675e;
        if (matrix == null) {
            matrix = new Matrix();
            this.f4675e = matrix;
        }
        ((AbstractC6406k) this.f4674d).invoke(obj, matrix);
        Matrix matrix2 = (Matrix) this.f4676f;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            AbstractC7044d0.m15275o(fArr2, matrix);
            this.f4675e = matrix2;
            this.f4676f = matrix;
        }
        this.f4671a = false;
        return fArr2;
    }

    /* JADX INFO: renamed from: c */
    public void m2594c() {
        this.f4671a = true;
        this.f4672b = true;
    }

    public C1047t() {
        this.f4676f = C0236v.f713s;
        this.f4672b = true;
        C0216b c0216b = AbstractC0220f.f671b;
        this.f4677g = C0231q.f701e;
    }
}
