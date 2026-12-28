package com.sec.spac.core.infra.storage;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C3420q extends AbstractC3421r {

    /* JADX INFO: renamed from: a */
    public final String f19137a;

    public C3420q(String value) {
        AbstractC6405j.m14278f(value, "value");
        this.f19137a = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3420q) && AbstractC6405j.m14274b(this.f19137a, ((C3420q) obj).f19137a);
    }

    public final int hashCode() {
        return this.f19137a.hashCode();
    }

    public final String toString() {
        return AbstractC2834b.m8493j("StringEntry(value=", this.f19137a, ")");
    }
}
