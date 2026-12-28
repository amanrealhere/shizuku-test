package androidx.compose.foundation.layout;

import p135f1.InterfaceC4519l;
import p163g0.C4965k;
import p163g0.C4970m0;
import p163g0.EnumC4958g0;
import p382q0.AbstractC8460x0;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0289b {
    /* JADX INFO: renamed from: a */
    public static final C4970m0 m743a(float f11, float f12, float f13, float f14) {
        return new C4970m0(f11, f12, f13, f14);
    }

    /* JADX INFO: renamed from: b */
    public static C4970m0 m744b(float f11) {
        return new C4970m0(0, 0, 0, f11);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4519l m745c(EnumC4958g0 enumC4958g0) {
        return new IntrinsicHeightElement(enumC4958g0);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4519l m746d(InterfaceC4519l interfaceC4519l, C4970m0 c4970m0) {
        return interfaceC4519l.mo11932d(new PaddingValuesElement(c4970m0, new C4965k(1, 6)));
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC4519l m747e(InterfaceC4519l interfaceC4519l) {
        float f11 = AbstractC8460x0.f35888a;
        return interfaceC4519l.mo11932d(new PaddingElement(f11, f11, f11, f11, new C4965k(1, 5)));
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4519l m748f(InterfaceC4519l interfaceC4519l, float f11, float f12) {
        return interfaceC4519l.mo11932d(new PaddingElement(f11, f12, f11, f12, new C4965k(1, 4)));
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC4519l m749g(InterfaceC4519l interfaceC4519l, float f11, float f12, int i11) {
        if ((i11 & 1) != 0) {
            f11 = 0;
        }
        if ((i11 & 2) != 0) {
            f12 = 0;
        }
        return m748f(interfaceC4519l, f11, f12);
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC4519l m750h(InterfaceC4519l interfaceC4519l, float f11, float f12, float f13, float f14) {
        return interfaceC4519l.mo11932d(new PaddingElement(f11, f12, f13, f14, new C4965k(1, 3)));
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC4519l m751i(InterfaceC4519l interfaceC4519l, float f11, float f12, int i11) {
        if ((i11 & 1) != 0) {
            f11 = 0;
        }
        float f13 = 0;
        if ((i11 & 4) != 0) {
            f12 = 0;
        }
        return m750h(interfaceC4519l, f11, f13, f12, 0);
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC4519l m752j(InterfaceC4519l interfaceC4519l, EnumC4958g0 enumC4958g0) {
        return interfaceC4519l.mo11932d(new IntrinsicWidthElement(enumC4958g0));
    }
}
