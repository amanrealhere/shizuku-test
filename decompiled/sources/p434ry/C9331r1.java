package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6869r;

/* JADX INFO: renamed from: ry.r1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9331r1 extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public byte[] f38337a;

    /* JADX INFO: renamed from: b */
    public int f38338b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f38337a, this.f38338b);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
        return new C6869r(bArrCopyOf);
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        byte[] bArr = this.f38337a;
        if (bArr.length < i11) {
            int length = bArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
            AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
            this.f38337a = bArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38338b;
    }
}
