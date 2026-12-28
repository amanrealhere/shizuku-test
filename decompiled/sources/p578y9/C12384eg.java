package p578y9;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: y9.eg */
/* JADX INFO: loaded from: classes.dex */
public final class C12384eg {

    /* JADX INFO: renamed from: a */
    public final String f46668a;

    public C12384eg(String str) {
        this.f46668a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C12384eg) && this.f46668a.equals(((C12384eg) obj).f46668a);
    }

    public final int hashCode() {
        return ((((this.f46668a.hashCode() ^ 1000003) * 1000003) ^ 1231) * 1000003) ^ 1;
    }

    public final String toString() {
        return AbstractC0073a.m167s(new StringBuilder("MLKitLoggingOptions{libraryName="), this.f46668a, ", enableFirelog=true, firelogEventType=1}");
    }
}
