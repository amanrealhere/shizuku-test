package p334o2;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: o2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7770a implements InterfaceC7785p {

    /* JADX INFO: renamed from: a */
    public final int f32528a;

    public C7770a(int i11) {
        this.f32528a = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7770a) && this.f32528a == ((C7770a) obj).f32528a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32528a);
    }

    public final String toString() {
        return AbstractC0073a.m166r(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f32528a, ')');
    }
}
