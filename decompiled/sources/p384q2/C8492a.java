package p384q2;

import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: q2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8492a {

    /* JADX INFO: renamed from: a */
    public final Locale f36006a;

    public C8492a(Locale locale) {
        this.f36006a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C8492a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC6405j.m14274b(this.f36006a.toLanguageTag(), ((C8492a) obj).f36006a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f36006a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f36006a.toLanguageTag();
    }
}
