package com.sec.spac.core.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/Workload;", "", "", "type", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "Lcom/sec/spac/core/domain/model/Parameter;", "parameters", "Ljava/util/List;", "a", "()Ljava/util/List;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class Workload {
    private final List<Parameter> parameters;
    private final String type;

    public Workload(String type) {
        AbstractC6405j.m14278f(type, "type");
        this.type = type;
        this.parameters = C7339v.f30921a;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Workload)) {
            return false;
        }
        Workload workload = (Workload) obj;
        return AbstractC6405j.m14274b(this.type, workload.type) && AbstractC6405j.m14274b(this.parameters, workload.parameters);
    }

    public final int hashCode() {
        return this.parameters.hashCode() + (this.type.hashCode() * 31);
    }

    public final String toString() {
        return "Workload(type=" + this.type + ", parameters=" + this.parameters + ")";
    }
}
