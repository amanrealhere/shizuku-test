package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6871t;

/* JADX INFO: renamed from: ry.u1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9340u1 extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public int[] f38349a;

    /* JADX INFO: renamed from: b */
    public int f38350b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f38349a, this.f38350b);
        AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
        return new C6871t(iArrCopyOf);
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        int[] iArr = this.f38349a;
        if (iArr.length < i11) {
            int length = iArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f38349a = iArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38350b;
    }
}
