package com.sec.spac.core.infra.storage;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C3418o extends AbstractC3421r {

    /* JADX INFO: renamed from: a */
    public final boolean f19135a;

    public C3418o(boolean z9) {
        this.f19135a = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3418o) && this.f19135a == ((C3418o) obj).f19135a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19135a);
    }

    public final String toString() {
        return "BooleanEntry(value=" + this.f19135a + ")";
    }
}
