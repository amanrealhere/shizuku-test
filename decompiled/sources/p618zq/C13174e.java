package p618zq;

import kotlin.jvm.internal.AbstractC6405j;
import p457t9.C9781v;

/* JADX INFO: renamed from: zq.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C13174e {

    /* JADX INFO: renamed from: a */
    public final C9781v f48390a;

    public C13174e(C9781v c9781v) {
        this.f48390a = c9781v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13174e) && AbstractC6405j.m14274b(this.f48390a, ((C13174e) obj).f48390a);
    }

    public final int hashCode() {
        return this.f48390a.hashCode();
    }

    public final String toString() {
        return "TtsComponent(ttsUseCase=" + this.f48390a + ")";
    }
}
