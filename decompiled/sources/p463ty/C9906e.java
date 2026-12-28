package p463ty;

import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;
import p027b4.C0998f;

/* JADX INFO: renamed from: ty.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9906e extends C0998f {

    /* JADX INFO: renamed from: d */
    public final boolean f40578d;

    public C9906e(C0099k c0099k, boolean z9) {
        super((Object) c0099k, 10, false);
        this.f40578d = z9;
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: C */
    public final void mo2543C(String value) {
        AbstractC6405j.m14278f(value, "value");
        if (this.f40578d) {
            super.mo2543C(value);
        } else {
            m2572z(value);
        }
    }
}
