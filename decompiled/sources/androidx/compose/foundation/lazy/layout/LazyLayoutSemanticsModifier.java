package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p108e0.EnumC4118i0;
import p135f1.AbstractC4518k;
import p180h0.C5204d;
import p206i0.C5557g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifier;", "Lc2/b1;", "Li0/g0;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class LazyLayoutSemanticsModifier extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final Function0 f1296a;

    /* JADX INFO: renamed from: b */
    public final C5204d f1297b;

    /* JADX INFO: renamed from: c */
    public final EnumC4118i0 f1298c;

    /* JADX INFO: renamed from: d */
    public final boolean f1299d;

    public LazyLayoutSemanticsModifier(Function0 function0, C5204d c5204d, EnumC4118i0 enumC4118i0, boolean z9) {
        this.f1296a = function0;
        this.f1297b = c5204d;
        this.f1298c = enumC4118i0;
        this.f1299d = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.f1296a == lazyLayoutSemanticsModifier.f1296a && AbstractC6405j.m14274b(this.f1297b, lazyLayoutSemanticsModifier.f1297b) && this.f1298c == lazyLayoutSemanticsModifier.f1298c && this.f1299d == lazyLayoutSemanticsModifier.f1299d;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        return new C5557g0(this.f1296a, this.f1297b, this.f1298c, this.f1299d);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C5557g0 c5557g0 = (C5557g0) abstractC4518k;
        c5557g0.f25454Z = this.f1296a;
        c5557g0.f25453V1 = this.f1297b;
        EnumC4118i0 enumC4118i0 = c5557g0.f25455h2;
        EnumC4118i0 enumC4118i1 = this.f1298c;
        if (enumC4118i0 != enumC4118i1) {
            c5557g0.f25455h2 = enumC4118i1;
            AbstractC1426f.m3131p(c5557g0);
        }
        boolean z9 = c5557g0.f25456i2;
        boolean z11 = this.f1299d;
        if (z9 == z11) {
            return;
        }
        c5557g0.f25456i2 = z11;
        c5557g0.m13092v0();
        AbstractC1426f.m3131p(c5557g0);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC0073a.m151c((this.f1298c.hashCode() + ((this.f1297b.hashCode() + (this.f1296a.hashCode() * 31)) * 31)) * 31, 31, this.f1299d);
    }
}
