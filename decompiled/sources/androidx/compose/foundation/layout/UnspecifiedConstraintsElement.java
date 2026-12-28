package androidx.compose.foundation.layout;

import kotlin.Metadata;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p163g0.C4992x0;
import p494v2.C10644e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsElement;", "Lc2/b1;", "Lg0/x0;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class UnspecifiedConstraintsElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final float f1283a;

    /* JADX INFO: renamed from: b */
    public final float f1284b;

    public UnspecifiedConstraintsElement(float f11, float f12) {
        this.f1283a = f11;
        this.f1284b = f12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return C10644e.m19969a(this.f1283a, unspecifiedConstraintsElement.f1283a) && C10644e.m19969a(this.f1284b, unspecifiedConstraintsElement.f1284b);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4992x0 c4992x0 = new C4992x0();
        c4992x0.f23565Z = this.f1283a;
        c4992x0.f23564V1 = this.f1284b;
        return c4992x0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C4992x0 c4992x0 = (C4992x0) abstractC4518k;
        c4992x0.f23565Z = this.f1283a;
        c4992x0.f23564V1 = this.f1284b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1284b) + (Float.hashCode(this.f1283a) * 31);
    }
}
