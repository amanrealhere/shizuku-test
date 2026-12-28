package p559xq;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xq.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C12068h {

    /* JADX INFO: renamed from: a */
    public final List f45947a;

    public C12068h(List list) {
        this.f45947a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12068h) && AbstractC6405j.m14274b(this.f45947a, ((C12068h) obj).f45947a);
    }

    public final int hashCode() {
        return this.f45947a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17549j("GrpcResiliencyConfig(methodConfig=", ")", this.f45947a);
    }
}
