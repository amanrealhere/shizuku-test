package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ry.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C9353z extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public float[] f38374a;

    /* JADX INFO: renamed from: b */
    public int f38375b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f38374a, this.f38375b);
        AbstractC6405j.m14277e(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        float[] fArr = this.f38374a;
        if (fArr.length < i11) {
            int length = fArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i11);
            AbstractC6405j.m14277e(fArrCopyOf, "copyOf(...)");
            this.f38374a = fArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38375b;
    }
}
