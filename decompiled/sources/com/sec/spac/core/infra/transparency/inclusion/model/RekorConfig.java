package com.sec.spac.core.infra.transparency.inclusion.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u0000 \b2\u00020\u0001:\u0001\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/core/infra/transparency/inclusion/model/RekorConfig;", "", "", "Lcom/sec/spac/core/infra/transparency/inclusion/model/RekorKey;", "keys", "Ljava/util/List;", "a", "()Ljava/util/List;", "Companion", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class RekorConfig {
    public static final String DEFAULT_ORIGIN = "rekor-server";
    private final List<RekorKey> keys;

    public RekorConfig(List list) {
        this.keys = list;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("RekorConfig must contain at least one key");
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getKeys() {
        return this.keys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RekorConfig) && AbstractC6405j.m14274b(this.keys, ((RekorConfig) obj).keys);
    }

    public final int hashCode() {
        return this.keys.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17549j("RekorConfig(keys=", ")", this.keys);
    }
}
