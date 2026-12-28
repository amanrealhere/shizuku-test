package com.sec.spac.core.infra.storage;

import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C3425v {

    /* JADX INFO: renamed from: a */
    public final Map f19146a;

    public C3425v(Map map) {
        this.f19146a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3425v) && AbstractC6405j.m14274b(this.f19146a, ((C3425v) obj).f19146a);
    }

    public final int hashCode() {
        return this.f19146a.hashCode();
    }

    public final String toString() {
        return "SettingsSnapshot(entries=" + this.f19146a + ")";
    }

    public /* synthetic */ C3425v() {
        this(C7340w.f30922a);
    }
}
