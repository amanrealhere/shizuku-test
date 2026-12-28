package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ry.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9289e extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public boolean[] f38269a;

    /* JADX INFO: renamed from: b */
    public int f38270b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f38269a, this.f38270b);
        AbstractC6405j.m14277e(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        boolean[] zArr = this.f38269a;
        if (zArr.length < i11) {
            int length = zArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, i11);
            AbstractC6405j.m14277e(zArrCopyOf, "copyOf(...)");
            this.f38269a = zArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38270b;
    }
}
