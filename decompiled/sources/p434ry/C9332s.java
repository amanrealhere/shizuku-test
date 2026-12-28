package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ry.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C9332s extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public double[] f38339a;

    /* JADX INFO: renamed from: b */
    public int f38340b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f38339a, this.f38340b);
        AbstractC6405j.m14277e(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        double[] dArr = this.f38339a;
        if (dArr.length < i11) {
            int length = dArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            double[] dArrCopyOf = Arrays.copyOf(dArr, i11);
            AbstractC6405j.m14277e(dArrCopyOf, "copyOf(...)");
            this.f38339a = dArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38340b;
    }
}
