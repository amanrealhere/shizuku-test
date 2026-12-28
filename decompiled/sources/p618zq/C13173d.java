package p618zq;

import kotlin.jvm.internal.AbstractC6405j;
import p263kd.C6359a;

/* JADX INFO: renamed from: zq.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C13173d {

    /* JADX INFO: renamed from: a */
    public final C6359a f48389a;

    public C13173d(C6359a c6359a) {
        this.f48389a = c6359a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13173d) && AbstractC6405j.m14274b(this.f48389a, ((C13173d) obj).f48389a);
    }

    public final int hashCode() {
        return this.f48389a.hashCode();
    }

    public final String toString() {
        return "RealtimeComponent(realtimeUseCase=" + this.f48389a + ")";
    }
}
