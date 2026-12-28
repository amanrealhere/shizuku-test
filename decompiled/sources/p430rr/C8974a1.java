package p430rr;

import java.util.Objects;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8658q0;
import p403qr.C8643l0;
import p403qr.C8668t1;
import p403qr.EnumC8645m;

/* JADX INFO: renamed from: rr.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8974a1 extends AbstractC8658q0 {

    /* JADX INFO: renamed from: k */
    public final EnumC8645m f37302k;

    /* JADX INFO: renamed from: l */
    public final C8643l0 f37303l;

    /* JADX INFO: renamed from: m */
    public final C8668t1 f37304m;

    public C8974a1(EnumC8645m enumC8645m, C8643l0 c8643l0, C8668t1 c8668t1) {
        Objects.requireNonNull(enumC8645m, "state");
        this.f37302k = enumC8645m;
        this.f37303l = c8643l0;
        this.f37304m = c8668t1;
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: O */
    public final String mo13233O() {
        return "fixed_picker_lb_internal";
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: x */
    public final AbstractC8618d mo13235x(AbstractC8618d abstractC8618d) {
        return new C9144z0(this, abstractC8618d);
    }
}
