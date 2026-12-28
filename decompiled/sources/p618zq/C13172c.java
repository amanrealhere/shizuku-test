package p618zq;

import kotlin.jvm.internal.AbstractC6405j;
import p263kd.C6359a;

/* JADX INFO: renamed from: zq.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C13172c {

    /* JADX INFO: renamed from: a */
    public final C6359a f48388a;

    public C13172c(C6359a c6359a) {
        this.f48388a = c6359a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13172c) && AbstractC6405j.m14274b(this.f48388a, ((C13172c) obj).f48388a);
    }

    public final int hashCode() {
        return this.f48388a.hashCode();
    }

    public final String toString() {
        return "ImageComponent(imageEditOpenAIUseCase=" + this.f48388a + ")";
    }
}
