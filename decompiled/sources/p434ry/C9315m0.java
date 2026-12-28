package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ry.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9315m0 extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public long[] f38306a;

    /* JADX INFO: renamed from: b */
    public int f38307b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f38306a, this.f38307b);
        AbstractC6405j.m14277e(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        long[] jArr = this.f38306a;
        if (jArr.length < i11) {
            int length = jArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i11);
            AbstractC6405j.m14277e(jArrCopyOf, "copyOf(...)");
            this.f38306a = jArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38307b;
    }
}
