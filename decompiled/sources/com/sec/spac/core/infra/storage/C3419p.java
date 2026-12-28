package com.sec.spac.core.infra.storage;

import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C3419p extends AbstractC3421r {

    /* JADX INFO: renamed from: a */
    public final long f19136a;

    public C3419p(long j11) {
        this.f19136a = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3419p) && this.f19136a == ((C3419p) obj).f19136a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19136a);
    }

    public final String toString() {
        return AbstractC10177l0.m19438d(this.f19136a, "LongEntry(value=", ")");
    }
}
