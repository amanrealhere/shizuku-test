package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p163g0.C4954e1;
import p163g0.EnumC4989w;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Lc2/b1;", "Lg0/e1;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class WrapContentElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final EnumC4989w f1285a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6406k f1286b;

    /* JADX INFO: renamed from: c */
    public final Object f1287c;

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(EnumC4989w enumC4989w, Function2 function2, Object obj) {
        this.f1285a = enumC4989w;
        this.f1286b = (AbstractC6406k) function2;
        this.f1287c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f1285a == wrapContentElement.f1285a && this.f1287c.equals(wrapContentElement.f1287c);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4954e1 c4954e1 = new C4954e1();
        c4954e1.f23480Z = this.f1285a;
        c4954e1.f23479V1 = this.f1286b;
        return c4954e1;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C4954e1 c4954e1 = (C4954e1) abstractC4518k;
        c4954e1.f23480Z = this.f1285a;
        c4954e1.f23479V1 = this.f1286b;
    }

    public final int hashCode() {
        return this.f1287c.hashCode() + AbstractC0073a.m151c(this.f1285a.hashCode() * 31, 31, false);
    }
}
