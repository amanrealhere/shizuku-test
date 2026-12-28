package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p163g0.C4968l0;
import p494v2.C10644e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Lc2/b1;", "Lg0/l0;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class PaddingElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final float f1273a;

    /* JADX INFO: renamed from: b */
    public final float f1274b;

    /* JADX INFO: renamed from: c */
    public final float f1275c;

    /* JADX INFO: renamed from: d */
    public final float f1276d;

    public PaddingElement(float f11, float f12, float f13, float f14, Function1 function1) {
        this.f1273a = f11;
        this.f1274b = f12;
        this.f1275c = f13;
        this.f1276d = f14;
        if ((f11 < 0.0f && !C10644e.m19969a(f11, Float.NaN)) || ((f12 < 0.0f && !C10644e.m19969a(f12, Float.NaN)) || ((f13 < 0.0f && !C10644e.m19969a(f13, Float.NaN)) || (f14 < 0.0f && !C10644e.m19969a(f14, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && C10644e.m19969a(this.f1273a, paddingElement.f1273a) && C10644e.m19969a(this.f1274b, paddingElement.f1274b) && C10644e.m19969a(this.f1275c, paddingElement.f1275c) && C10644e.m19969a(this.f1276d, paddingElement.f1276d);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4968l0 c4968l0 = new C4968l0();
        c4968l0.f23506Z = this.f1273a;
        c4968l0.f23505V1 = this.f1274b;
        c4968l0.f23507h2 = this.f1275c;
        c4968l0.f23508i2 = this.f1276d;
        c4968l0.f23509j2 = true;
        return c4968l0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C4968l0 c4968l0 = (C4968l0) abstractC4518k;
        c4968l0.f23506Z = this.f1273a;
        c4968l0.f23505V1 = this.f1274b;
        c4968l0.f23507h2 = this.f1275c;
        c4968l0.f23508i2 = this.f1276d;
        c4968l0.f23509j2 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0073a.m149a(this.f1276d, AbstractC0073a.m149a(this.f1275c, AbstractC0073a.m149a(this.f1274b, Float.hashCode(this.f1273a) * 31, 31), 31), 31);
    }
}
