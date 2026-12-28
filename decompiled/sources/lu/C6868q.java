package lu;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lu.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C6868q implements Comparable {

    /* JADX INFO: renamed from: a */
    public final byte f29841a;

    public /* synthetic */ C6868q(byte b9) {
        this.f29841a = b9;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return AbstractC6405j.m14279g(this.f29841a & 255, ((C6868q) obj).f29841a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6868q) {
            return this.f29841a == ((C6868q) obj).f29841a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f29841a);
    }

    public final String toString() {
        return String.valueOf(this.f29841a & 255);
    }
}
