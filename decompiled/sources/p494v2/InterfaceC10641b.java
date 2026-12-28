package p494v2;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p518w2.AbstractC10922b;
import p518w2.InterfaceC10921a;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12432ha;

/* JADX INFO: renamed from: v2.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC10641b {
    /* JADX INFO: renamed from: D */
    default float mo115D(int i11) {
        return i11 / mo122b();
    }

    /* JADX INFO: renamed from: E */
    default float mo116E(float f11) {
        return f11 / mo122b();
    }

    /* JADX INFO: renamed from: J */
    float mo117J();

    /* JADX INFO: renamed from: N */
    default float mo118N(float f11) {
        return mo122b() * f11;
    }

    /* JADX INFO: renamed from: T */
    default int mo119T(float f11) {
        float fMo118N = mo118N(f11);
        return Float.isInfinite(fMo118N) ? EnumC1814f0.EDITION_MAX_VALUE : Math.round(fMo118N);
    }

    /* JADX INFO: renamed from: X */
    default long mo120X(long j11) {
        if (j11 != 9205357640488583168L) {
            return AbstractC11304sd.m20561a(mo118N(Float.intBitsToFloat((int) (j11 >> 32))), mo118N(Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white))));
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: Z */
    default float mo121Z(long j11) {
        if (C10652m.m19983a(C10651l.m19980b(j11), 4294967296L)) {
            return mo118N(mo124o(j11));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    /* JADX INFO: renamed from: b */
    float mo122b();

    /* JADX INFO: renamed from: j */
    default long mo123j(float f11) {
        float[] fArr = AbstractC10922b.f43530a;
        if (mo117J() < 1.03f) {
            return AbstractC12432ha.m21946d(4294967296L, f11 / mo117J());
        }
        InterfaceC10921a interfaceC10921aM20310a = AbstractC10922b.m20310a(mo117J());
        return AbstractC12432ha.m21946d(4294967296L, interfaceC10921aM20310a != null ? interfaceC10921aM20310a.mo19977a(f11) : f11 / mo117J());
    }

    /* JADX INFO: renamed from: o */
    default float mo124o(long j11) {
        if (!C10652m.m19983a(C10651l.m19980b(j11), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = AbstractC10922b.f43530a;
        if (mo117J() < 1.03f) {
            return mo117J() * C10651l.m19981c(j11);
        }
        InterfaceC10921a interfaceC10921aM20310a = AbstractC10922b.m20310a(mo117J());
        if (interfaceC10921aM20310a != null) {
            return interfaceC10921aM20310a.mo19978b(C10651l.m19981c(j11));
        }
        return mo117J() * C10651l.m19981c(j11);
    }

    /* JADX INFO: renamed from: y */
    default long mo125y(float f11) {
        return mo123j(mo116E(f11));
    }
}
