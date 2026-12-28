package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0382n1 extends AbstractC0388p1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1701b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0382n1(Unsafe unsafe, int i11) {
        super(unsafe);
        this.f1701b = i11;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: c */
    public final boolean mo1150c(long j11, Object obj) {
        switch (this.f1701b) {
            case 0:
                return AbstractC0391q1.f1717g ? AbstractC0391q1.m1173b(j11, obj) : AbstractC0391q1.m1174c(j11, obj);
            default:
                return AbstractC0391q1.f1717g ? AbstractC0391q1.m1173b(j11, obj) : AbstractC0391q1.m1174c(j11, obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: d */
    public final double mo1151d(long j11, Object obj) {
        switch (this.f1701b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(m1166g(j11, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: e */
    public final float mo1152e(long j11, Object obj) {
        switch (this.f1701b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(m1165f(j11, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: j */
    public final void mo1153j(Object obj, long j11, boolean z9) {
        switch (this.f1701b) {
            case 0:
                if (!AbstractC0391q1.f1717g) {
                    AbstractC0391q1.m1183l(obj, j11, z9 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC0391q1.m1182k(obj, j11, z9 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!AbstractC0391q1.f1717g) {
                    AbstractC0391q1.m1183l(obj, j11, z9 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC0391q1.m1182k(obj, j11, z9 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: k */
    public final void mo1154k(Object obj, long j11, byte b9) {
        switch (this.f1701b) {
            case 0:
                if (!AbstractC0391q1.f1717g) {
                    AbstractC0391q1.m1183l(obj, j11, b9);
                } else {
                    AbstractC0391q1.m1182k(obj, j11, b9);
                }
                break;
            default:
                if (!AbstractC0391q1.f1717g) {
                    AbstractC0391q1.m1183l(obj, j11, b9);
                } else {
                    AbstractC0391q1.m1182k(obj, j11, b9);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: l */
    public final void mo1155l(Object obj, long j11, double d11) {
        switch (this.f1701b) {
            case 0:
                m1170o(obj, j11, Double.doubleToLongBits(d11));
                break;
            default:
                m1170o(obj, j11, Double.doubleToLongBits(d11));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: m */
    public final void mo1156m(Object obj, long j11, float f11) {
        switch (this.f1701b) {
            case 0:
                m1169n(obj, j11, Float.floatToIntBits(f11));
                break;
            default:
                m1169n(obj, j11, Float.floatToIntBits(f11));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: r */
    public final boolean mo1157r() {
        switch (this.f1701b) {
        }
        return false;
    }
}
