package p522w9;

import java.util.Arrays;
import p010a9.C0179d;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: w9.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11381x0 {

    /* JADX INFO: renamed from: a */
    public final EnumC11076gc f44263a;

    /* JADX INFO: renamed from: b */
    public final Boolean f44264b;

    /* JADX INFO: renamed from: c */
    public final C11231og f44265c;

    /* JADX INFO: renamed from: d */
    public final C11045f0 f44266d;

    /* JADX INFO: renamed from: e */
    public final C11045f0 f44267e;

    public /* synthetic */ C11381x0(C0179d c0179d) {
        this.f44263a = (EnumC11076gc) c0179d.f523b;
        this.f44264b = (Boolean) c0179d.f524c;
        this.f44265c = (C11231og) c0179d.f525d;
        this.f44266d = (C11045f0) c0179d.f526e;
        this.f44267e = (C11045f0) c0179d.f527f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11381x0)) {
            return false;
        }
        C11381x0 c11381x0 = (C11381x0) obj;
        return AbstractC5116s.m12598h(this.f44263a, c11381x0.f44263a) && AbstractC5116s.m12598h(null, null) && AbstractC5116s.m12598h(this.f44264b, c11381x0.f44264b) && AbstractC5116s.m12598h(null, null) && AbstractC5116s.m12598h(this.f44265c, c11381x0.f44265c) && AbstractC5116s.m12598h(this.f44266d, c11381x0.f44266d) && AbstractC5116s.m12598h(this.f44267e, c11381x0.f44267e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f44263a, null, this.f44264b, null, this.f44265c, this.f44266d, this.f44267e});
    }
}
