package lu;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lu.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C6875x implements Comparable {

    /* JADX INFO: renamed from: a */
    public final short f29848a;

    public /* synthetic */ C6875x(short s5) {
        this.f29848a = s5;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return AbstractC6405j.m14279g(this.f29848a & 65535, ((C6875x) obj).f29848a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6875x) {
            return this.f29848a == ((C6875x) obj).f29848a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f29848a);
    }

    public final String toString() {
        return String.valueOf(this.f29848a & 65535);
    }
}
