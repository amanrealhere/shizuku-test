package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ry.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9299h extends AbstractC9287d1 {

    /* JADX INFO: renamed from: a */
    public byte[] f38286a;

    /* JADX INFO: renamed from: b */
    public int f38287b;

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: a */
    public final Object mo18508a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f38286a, this.f38287b);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: b */
    public final void mo18509b(int i11) {
        byte[] bArr = this.f38286a;
        if (bArr.length < i11) {
            int length = bArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
            AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
            this.f38286a = bArrCopyOf;
        }
    }

    @Override // p434ry.AbstractC9287d1
    /* JADX INFO: renamed from: d */
    public final int mo18510d() {
        return this.f38287b;
    }
}
