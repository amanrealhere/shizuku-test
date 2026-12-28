package q50;

import org.tensorflow.lite.EnumC7962a;
import p522w9.AbstractC11135jf;

/* JADX INFO: renamed from: q50.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8520c extends AbstractC8519b {

    /* JADX INFO: renamed from: e */
    public static final EnumC7962a f36099e = EnumC7962a.FLOAT32;

    @Override // q50.AbstractC8519b
    /* JADX INFO: renamed from: h */
    public final EnumC7962a mo17624h() {
        return f36099e;
    }

    @Override // q50.AbstractC8519b
    /* JADX INFO: renamed from: i */
    public final float[] mo17625i() {
        this.f36095a.rewind();
        float[] fArr = new float[this.f36097c];
        this.f36095a.asFloatBuffer().get(fArr);
        return fArr;
    }

    @Override // q50.AbstractC8519b
    /* JADX INFO: renamed from: j */
    public final int[] mo17626j() {
        this.f36095a.rewind();
        float[] fArr = new float[this.f36097c];
        this.f36095a.asFloatBuffer().get(fArr);
        int[] iArr = new int[this.f36097c];
        for (int i11 = 0; i11 < this.f36097c; i11++) {
            iArr[i11] = (int) fArr[i11];
        }
        return iArr;
    }

    @Override // q50.AbstractC8519b
    /* JADX INFO: renamed from: k */
    public final int mo17627k() {
        return f36099e.m17031a();
    }

    @Override // q50.AbstractC8519b
    /* JADX INFO: renamed from: l */
    public final void mo17628l(int[] iArr, float[] fArr) {
        AbstractC11135jf.m20433b(fArr, "The array to be loaded cannot be null.");
        AbstractC11135jf.m20432a("The size of the array to be loaded does not match the specified shape.", fArr.length == AbstractC8519b.m17617c(iArr));
        m17623d();
        m17630n(iArr);
        this.f36095a.rewind();
        this.f36095a.asFloatBuffer().put(fArr);
    }

    @Override // q50.AbstractC8519b
    /* JADX INFO: renamed from: m */
    public final void mo17629m(int[] iArr, int[] iArr2) {
        AbstractC11135jf.m20433b(iArr, "The array to be loaded cannot be null.");
        int i11 = 0;
        AbstractC11135jf.m20432a("The size of the array to be loaded does not match the specified shape.", iArr.length == AbstractC8519b.m17617c(iArr2));
        m17623d();
        m17630n(iArr2);
        this.f36095a.rewind();
        float[] fArr = new float[iArr.length];
        int length = iArr.length;
        int i12 = 0;
        while (i11 < length) {
            fArr[i12] = iArr[i11];
            i11++;
            i12++;
        }
        this.f36095a.asFloatBuffer().put(fArr);
    }
}
