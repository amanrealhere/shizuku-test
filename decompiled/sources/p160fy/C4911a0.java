package p160fy;

import kotlin.jvm.internal.AbstractC6405j;
import p131ey.C4371d1;
import p131ey.InterfaceC4404o1;

/* JADX INFO: renamed from: fy.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4911a0 extends C4371d1 implements InterfaceC4404o1 {
    @Override // p131ey.InterfaceC4404o1
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f21772H;
            AbstractC6405j.m14275c(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f21773L + ((long) ((int) ((m11827r() + ((long) this.f21775Q)) - this.f21773L)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    /* JADX INFO: renamed from: y */
    public final void m12363y(int i11) {
        synchronized (this) {
            Object[] objArr = this.f21772H;
            AbstractC6405j.m14275c(objArr);
            mo4803e(Integer.valueOf(((Number) objArr[((int) ((this.f21773L + ((long) ((int) ((m11827r() + ((long) this.f21775Q)) - this.f21773L)))) - 1)) & (objArr.length - 1)]).intValue() + i11));
        }
    }
}
