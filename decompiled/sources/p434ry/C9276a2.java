package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6876y;

/* JADX INFO: renamed from: ry.a2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9276a2 extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public short[] f38241a;

    /* JADX INFO: renamed from: b */
    public int f38242b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f38241a, this.f38242b);
        AbstractC6405j.m14277e(sArrCopyOf, "copyOf(...)");
        return new C6876y(sArrCopyOf);
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        short[] sArr = this.f38241a;
        if (sArr.length < i11) {
            int length = sArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i11);
            AbstractC6405j.m14277e(sArrCopyOf, "copyOf(...)");
            this.f38241a = sArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38242b;
    }
}
