package p304m6;

import p301m3.C7143f;
import p522w9.AbstractC11041ef;

/* JADX INFO: renamed from: m6.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7207l extends AbstractC7206k {

    /* JADX INFO: renamed from: a */
    public C7143f[] f30592a;

    /* JADX INFO: renamed from: b */
    public String f30593b;

    /* JADX INFO: renamed from: c */
    public int f30594c;

    public AbstractC7207l() {
        this.f30592a = null;
        this.f30594c = 0;
    }

    public C7143f[] getPathData() {
        return this.f30592a;
    }

    public String getPathName() {
        return this.f30593b;
    }

    public void setPathData(C7143f[] c7143fArr) {
        C7143f[] c7143fArr2 = this.f30592a;
        boolean z9 = false;
        if (c7143fArr2 != null && c7143fArr != null && c7143fArr2.length == c7143fArr.length) {
            int i11 = 0;
            while (true) {
                if (i11 >= c7143fArr2.length) {
                    z9 = true;
                    break;
                }
                C7143f c7143f = c7143fArr2[i11];
                char c11 = c7143f.f30405a;
                C7143f c7143f2 = c7143fArr[i11];
                if (c11 != c7143f2.f30405a || c7143f.f30406b.length != c7143f2.f30406b.length) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        if (!z9) {
            this.f30592a = AbstractC11041ef.m20373c(c7143fArr);
            return;
        }
        C7143f[] c7143fArr3 = this.f30592a;
        for (int i12 = 0; i12 < c7143fArr.length; i12++) {
            c7143fArr3[i12].f30405a = c7143fArr[i12].f30405a;
            int i13 = 0;
            while (true) {
                float[] fArr = c7143fArr[i12].f30406b;
                if (i13 < fArr.length) {
                    c7143fArr3[i12].f30406b[i13] = fArr[i13];
                    i13++;
                }
            }
        }
    }

    public AbstractC7207l(AbstractC7207l abstractC7207l) {
        this.f30592a = null;
        this.f30594c = 0;
        this.f30593b = abstractC7207l.f30593b;
        this.f30592a = AbstractC11041ef.m20373c(abstractC7207l.f30592a);
    }
}
