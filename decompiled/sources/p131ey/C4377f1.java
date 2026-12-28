package p131ey;

import kotlin.coroutines.Continuation;
import p021ay.C0904m;
import p160fy.AbstractC4912b;
import p160fy.AbstractC4914d;

/* JADX INFO: renamed from: ey.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4377f1 extends AbstractC4914d {

    /* JADX INFO: renamed from: a */
    public long f21794a;

    /* JADX INFO: renamed from: b */
    public C0904m f21795b;

    @Override // p160fy.AbstractC4914d
    /* JADX INFO: renamed from: a */
    public final boolean mo11852a(AbstractC4912b abstractC4912b) {
        C4371d1 c4371d1 = (C4371d1) abstractC4912b;
        if (this.f21794a >= 0) {
            return false;
        }
        long j11 = c4371d1.f21773L;
        if (j11 < c4371d1.f21774M) {
            c4371d1.f21774M = j11;
        }
        this.f21794a = j11;
        return true;
    }

    @Override // p160fy.AbstractC4914d
    /* JADX INFO: renamed from: b */
    public final Continuation[] mo11853b(AbstractC4912b abstractC4912b) {
        long j11 = this.f21794a;
        this.f21794a = -1L;
        this.f21795b = null;
        return ((C4371d1) abstractC4912b).m11833x(j11);
    }
}
