package p131ey;

import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0904m;
import p021ay.InterfaceC0905m0;

/* JADX INFO: renamed from: ey.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4362a1 implements InterfaceC0905m0 {

    /* JADX INFO: renamed from: a */
    public final C4371d1 f21741a;

    /* JADX INFO: renamed from: b */
    public final long f21742b;

    /* JADX INFO: renamed from: c */
    public final Object f21743c;

    /* JADX INFO: renamed from: d */
    public final C0904m f21744d;

    public C4362a1(C4371d1 c4371d1, long j11, Object obj, C0904m c0904m) {
        this.f21741a = c4371d1;
        this.f21742b = j11;
        this.f21743c = obj;
        this.f21744d = c0904m;
    }

    @Override // p021ay.InterfaceC0905m0
    public final void dispose() {
        C4371d1 c4371d1 = this.f21741a;
        synchronized (c4371d1) {
            if (this.f21742b < c4371d1.m11827r()) {
                return;
            }
            Object[] objArr = c4371d1.f21772H;
            AbstractC6405j.m14275c(objArr);
            long j11 = this.f21742b;
            if (objArr[((int) j11) & (objArr.length - 1)] != this) {
                return;
            }
            AbstractC4374e1.m11838e(objArr, j11, AbstractC4374e1.f21785a);
            c4371d1.m11823m();
        }
    }
}
