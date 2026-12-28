package com.sec.spac.shaded.google.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.c2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3437c2 extends AbstractC3445e2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19172b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3437c2(Unsafe unsafe, int i11) {
        super(unsafe);
        this.f19172b = i11;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: c */
    public final boolean mo10452c(long j11, Object obj) {
        switch (this.f19172b) {
            case 0:
                return AbstractC3449f2.f19205e ? AbstractC3449f2.m10533b(j11, obj) : AbstractC3449f2.m10534c(j11, obj);
            default:
                return AbstractC3449f2.f19205e ? AbstractC3449f2.m10533b(j11, obj) : AbstractC3449f2.m10534c(j11, obj);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: d */
    public final double mo10453d(long j11, Object obj) {
        switch (this.f19172b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(m10518g(j11, obj));
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: e */
    public final float mo10454e(long j11, Object obj) {
        switch (this.f19172b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(m10517f(j11, obj));
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: j */
    public final void mo10455j(Object obj, long j11, boolean z9) {
        switch (this.f19172b) {
            case 0:
                if (!AbstractC3449f2.f19205e) {
                    AbstractC3449f2.m10536e(obj, j11, z9);
                } else {
                    AbstractC3449f2.m10535d(obj, j11, z9);
                }
                break;
            default:
                if (!AbstractC3449f2.f19205e) {
                    AbstractC3449f2.m10536e(obj, j11, z9);
                } else {
                    AbstractC3449f2.m10535d(obj, j11, z9);
                }
                break;
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: k */
    public final void mo10456k(Object obj, long j11, double d11) {
        switch (this.f19172b) {
            case 0:
                m10522n(obj, j11, Double.doubleToLongBits(d11));
                break;
            default:
                m10522n(obj, j11, Double.doubleToLongBits(d11));
                break;
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: l */
    public final void mo10457l(Object obj, long j11, float f11) {
        switch (this.f19172b) {
            case 0:
                m10521m(obj, j11, Float.floatToIntBits(f11));
                break;
            default:
                m10521m(obj, j11, Float.floatToIntBits(f11));
                break;
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: q */
    public final boolean mo10458q() {
        switch (this.f19172b) {
        }
        return false;
    }
}
