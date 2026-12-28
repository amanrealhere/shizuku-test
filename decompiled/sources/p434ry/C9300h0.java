package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ry.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9300h0 extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public int[] f38288a;

    /* JADX INFO: renamed from: b */
    public int f38289b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f38288a, this.f38289b);
        AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        int[] iArr = this.f38288a;
        if (iArr.length < i11) {
            int length = iArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f38288a = iArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38289b;
    }
}
