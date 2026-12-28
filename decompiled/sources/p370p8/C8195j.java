package p370p8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;

/* JADX INFO: renamed from: p8.j */
/* JADX INFO: loaded from: classes.dex */
public final class C8195j extends AbstractC8202q {

    /* JADX INFO: renamed from: a */
    public final EnumC8201p f34616a;

    /* JADX INFO: renamed from: b */
    public final C8193h f34617b;

    public C8195j(EnumC8201p enumC8201p, C8193h c8193h) {
        this.f34616a = enumC8201p;
        this.f34617b = c8193h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC8202q)) {
            return false;
        }
        AbstractC8202q abstractC8202q = (AbstractC8202q) obj;
        EnumC8201p enumC8201p = this.f34616a;
        if (enumC8201p == null) {
            if (((C8195j) abstractC8202q).f34616a != null) {
                return false;
            }
        } else if (!enumC8201p.equals(((C8195j) abstractC8202q).f34616a)) {
            return false;
        }
        return this.f34617b.equals(((C8195j) abstractC8202q).f34617b);
    }

    public final int hashCode() {
        EnumC8201p enumC8201p = this.f34616a;
        return this.f34617b.hashCode() ^ (((enumC8201p == null ? 0 : enumC8201p.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f34616a + ", androidClientInfo=" + this.f34617b + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
