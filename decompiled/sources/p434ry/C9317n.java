package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ry.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C9317n extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public char[] f38310a;

    /* JADX INFO: renamed from: b */
    public int f38311b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f38310a, this.f38311b);
        AbstractC6405j.m14277e(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        char[] cArr = this.f38310a;
        if (cArr.length < i11) {
            int length = cArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i11);
            AbstractC6405j.m14277e(cArrCopyOf, "copyOf(...)");
            this.f38310a = cArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38311b;
    }
}
