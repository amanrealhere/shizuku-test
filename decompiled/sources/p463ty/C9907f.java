package p463ty;

import p005a4.C0099k;
import p027b4.C0998f;

/* JADX INFO: renamed from: ty.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9907f extends C0998f {

    /* JADX INFO: renamed from: d */
    public final boolean f40579d;

    public C9907f(C0099k c0099k, boolean z9) {
        super((Object) c0099k, 10, false);
        this.f40579d = z9;
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: B */
    public final void mo2542B(short s5) {
        if (this.f40579d) {
            mo2543C(String.valueOf(s5 & 65535));
        } else {
            m2572z(String.valueOf(s5 & 65535));
        }
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: v */
    public final void mo2568v(byte b9) {
        if (this.f40579d) {
            mo2543C(String.valueOf(b9 & 255));
        } else {
            m2572z(String.valueOf(b9 & 255));
        }
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: x */
    public final void mo2570x(int i11) {
        boolean z9 = this.f40579d;
        String unsignedString = Integer.toUnsignedString(i11);
        if (z9) {
            mo2543C(unsignedString);
        } else {
            m2572z(unsignedString);
        }
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: y */
    public final void mo2571y(long j11) {
        boolean z9 = this.f40579d;
        String unsignedString = Long.toUnsignedString(j11);
        if (z9) {
            mo2543C(unsignedString);
        } else {
            m2572z(unsignedString);
        }
    }
}
