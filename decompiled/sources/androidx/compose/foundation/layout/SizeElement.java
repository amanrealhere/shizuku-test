package androidx.compose.foundation.layout;

import kotlin.Metadata;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p163g0.C4988v0;
import p494v2.C10644e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "Lc2/b1;", "Lg0/v0;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class SizeElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final float f1278a;

    /* JADX INFO: renamed from: b */
    public final float f1279b;

    /* JADX INFO: renamed from: c */
    public final float f1280c;

    /* JADX INFO: renamed from: d */
    public final float f1281d;

    /* JADX INFO: renamed from: e */
    public final boolean f1282e;

    public SizeElement(float f11, float f12, float f13, float f14, boolean z9) {
        this.f1278a = f11;
        this.f1279b = f12;
        this.f1280c = f13;
        this.f1281d = f14;
        this.f1282e = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return C10644e.m19969a(this.f1278a, sizeElement.f1278a) && C10644e.m19969a(this.f1279b, sizeElement.f1279b) && C10644e.m19969a(this.f1280c, sizeElement.f1280c) && C10644e.m19969a(this.f1281d, sizeElement.f1281d) && this.f1282e == sizeElement.f1282e;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4988v0 c4988v0 = new C4988v0();
        c4988v0.f23556Z = this.f1278a;
        c4988v0.f23555V1 = this.f1279b;
        c4988v0.f23557h2 = this.f1280c;
        c4988v0.f23558i2 = this.f1281d;
        c4988v0.f23559j2 = this.f1282e;
        return c4988v0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C4988v0 c4988v0 = (C4988v0) abstractC4518k;
        c4988v0.f23556Z = this.f1278a;
        c4988v0.f23555V1 = this.f1279b;
        c4988v0.f23557h2 = this.f1280c;
        c4988v0.f23558i2 = this.f1281d;
        c4988v0.f23559j2 = this.f1282e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1282e) + AbstractC0073a.m149a(this.f1281d, AbstractC0073a.m149a(this.f1280c, AbstractC0073a.m149a(this.f1279b, Float.hashCode(this.f1278a) * 31, 31), 31), 31);
    }

    public /* synthetic */ SizeElement(float f11, float f12, float f13, float f14, int i11) {
        this((i11 & 1) != 0 ? Float.NaN : f11, (i11 & 2) != 0 ? Float.NaN : f12, (i11 & 4) != 0 ? Float.NaN : f13, (i11 & 8) != 0 ? Float.NaN : f14, true);
    }
}
