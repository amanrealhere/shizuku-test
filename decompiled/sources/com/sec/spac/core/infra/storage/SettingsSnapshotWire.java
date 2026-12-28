package com.sec.spac.core.infra.storage;

import ad.InterfaceC0241b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001R&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/core/infra/storage/SettingsSnapshotWire;", "", "", "", "Lcom/sec/spac/core/infra/storage/s;", "entries", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
final /* data */ class SettingsSnapshotWire {

    @InterfaceC0241b("entries")
    private final Map<String, C3422s> entries;

    public SettingsSnapshotWire(Map entries) {
        AbstractC6405j.m14278f(entries, "entries");
        this.entries = entries;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getEntries() {
        return this.entries;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SettingsSnapshotWire) && AbstractC6405j.m14274b(this.entries, ((SettingsSnapshotWire) obj).entries);
    }

    public final int hashCode() {
        return this.entries.hashCode();
    }

    public final String toString() {
        return "SettingsSnapshotWire(entries=" + this.entries + ")";
    }

    public SettingsSnapshotWire() {
        this(C7340w.f30922a);
    }
}
