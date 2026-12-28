package p461tq;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: tq.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9819a1 {

    /* JADX INFO: renamed from: a */
    public final String f40282a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f40283b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet f40284c;

    public C9819a1(String logPrefix, ArrayList arrayList, LinkedHashSet linkedHashSet) {
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        this.f40282a = logPrefix;
        this.f40283b = arrayList;
        this.f40284c = linkedHashSet;
        if (AbstractC12165o.m21648C(logPrefix)) {
            throw new IllegalArgumentException("logPrefix must be non-blank");
        }
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("trustedVkeys must be non-empty");
        }
        if (linkedHashSet.isEmpty()) {
            throw new IllegalArgumentException("expectedCheckpointOrigins must be non-empty");
        }
    }

    public final boolean equals(Object obj) {
        Object obj2 = 300L;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9819a1)) {
            return false;
        }
        C9819a1 c9819a1 = (C9819a1) obj;
        return AbstractC6405j.m14274b(this.f40282a, c9819a1.f40282a) && this.f40283b.equals(c9819a1.f40283b) && obj2.equals(obj2) && this.f40284c.equals(c9819a1.f40284c);
    }

    public final int hashCode() {
        int iHashCode = (this.f40283b.hashCode() + (this.f40282a.hashCode() * 31)) * 31;
        Long l11 = 300L;
        return this.f40284c.hashCode() + ((l11.hashCode() + iHashCode) * 961);
    }

    public final String toString() {
        return "TiledLogConfig(logPrefix=" + this.f40282a + ", trustedVkeys=" + this.f40283b + ", maxWitnessFutureSkewSeconds=" + ((Object) 300L) + ", maxWitnessCosignatureAgeSeconds=null, expectedCheckpointOrigins=" + this.f40284c + ")";
    }
}
