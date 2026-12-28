package com.google.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.ia */
/* JADX INFO: loaded from: classes.dex */
public final class C1860ia extends AbstractC1884ka {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f7665b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1860ia(Unsafe unsafe, int i11) {
        super(unsafe);
        this.f7665b = i11;
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: c */
    public final void mo4143c(long j11, byte[] bArr, long j12, long j13) {
        switch (this.f7665b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: d */
    public final boolean mo4144d(long j11, Object obj) {
        switch (this.f7665b) {
            case 0:
                if (AbstractC1896la.f7811h) {
                    if (AbstractC1896la.m4292h(j11, obj) == 0) {
                        return false;
                    }
                } else if (AbstractC1896la.m4293i(j11, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (AbstractC1896la.f7811h) {
                    if (AbstractC1896la.m4292h(j11, obj) == 0) {
                        return false;
                    }
                } else if (AbstractC1896la.m4293i(j11, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: e */
    public final byte mo4145e(long j11) {
        switch (this.f7665b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: f */
    public final byte mo4146f(long j11, Object obj) {
        switch (this.f7665b) {
            case 0:
                return AbstractC1896la.f7811h ? AbstractC1896la.m4292h(j11, obj) : AbstractC1896la.m4293i(j11, obj);
            default:
                return AbstractC1896la.f7811h ? AbstractC1896la.m4292h(j11, obj) : AbstractC1896la.m4293i(j11, obj);
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: g */
    public final double mo4147g(long j11, Object obj) {
        switch (this.f7665b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(m4234j(j11, obj));
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: h */
    public final float mo4148h(long j11, Object obj) {
        switch (this.f7665b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(m4233i(j11, obj));
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: m */
    public final void mo4149m(Object obj, long j11, boolean z9) {
        switch (this.f7665b) {
            case 0:
                if (!AbstractC1896la.f7811h) {
                    AbstractC1896la.m4297m(obj, j11, z9 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC1896la.m4296l(obj, j11, z9 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!AbstractC1896la.f7811h) {
                    AbstractC1896la.m4297m(obj, j11, z9 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC1896la.m4296l(obj, j11, z9 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: n */
    public final void mo4150n(Object obj, long j11, byte b9) {
        switch (this.f7665b) {
            case 0:
                if (!AbstractC1896la.f7811h) {
                    AbstractC1896la.m4297m(obj, j11, b9);
                } else {
                    AbstractC1896la.m4296l(obj, j11, b9);
                }
                break;
            default:
                if (!AbstractC1896la.f7811h) {
                    AbstractC1896la.m4297m(obj, j11, b9);
                } else {
                    AbstractC1896la.m4296l(obj, j11, b9);
                }
                break;
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: o */
    public final void mo4151o(Object obj, long j11, double d11) {
        switch (this.f7665b) {
            case 0:
                m4238r(obj, j11, Double.doubleToLongBits(d11));
                break;
            default:
                m4238r(obj, j11, Double.doubleToLongBits(d11));
                break;
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: p */
    public final void mo4152p(Object obj, long j11, float f11) {
        switch (this.f7665b) {
            case 0:
                m4237q(obj, j11, Float.floatToIntBits(f11));
                break;
            default:
                m4237q(obj, j11, Float.floatToIntBits(f11));
                break;
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: u */
    public final boolean mo4153u() {
        switch (this.f7665b) {
        }
        return false;
    }
}
