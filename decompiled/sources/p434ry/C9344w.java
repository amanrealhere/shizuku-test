package p434ry;

import androidx.room.C0651j0;
import kotlin.jvm.internal.AbstractC6405j;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C9344w {

    /* JADX INFO: renamed from: e */
    public static final long[] f38356e = new long[0];

    /* JADX INFO: renamed from: a */
    public final InterfaceC8354g f38357a;

    /* JADX INFO: renamed from: b */
    public final C0651j0 f38358b;

    /* JADX INFO: renamed from: c */
    public long f38359c;

    /* JADX INFO: renamed from: d */
    public final long[] f38360d;

    public C9344w(InterfaceC8354g descriptor, C0651j0 c0651j0) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        this.f38357a = descriptor;
        this.f38358b = c0651j0;
        int iMo17476j = descriptor.mo17476j();
        if (iMo17476j <= 64) {
            this.f38359c = iMo17476j != 64 ? (-1) << iMo17476j : 0L;
            this.f38360d = f38356e;
            return;
        }
        this.f38359c = 0L;
        int i11 = (iMo17476j - 1) >>> 6;
        long[] jArr = new long[i11];
        if ((iMo17476j & 63) != 0) {
            jArr[i11 - 1] = (-1) << iMo17476j;
        }
        this.f38360d = jArr;
    }
}
