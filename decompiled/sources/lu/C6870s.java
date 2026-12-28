package lu;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lu.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C6870s implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f29843a;

    public /* synthetic */ C6870s(int i11) {
        this.f29843a = i11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC6405j.m14279g(this.f29843a ^ Integer.MIN_VALUE, ((C6870s) obj).f29843a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6870s) {
            return this.f29843a == ((C6870s) obj).f29843a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29843a);
    }

    public final String toString() {
        return String.valueOf(((long) this.f29843a) & SeslTokenColorPrimitives.basic_token_gray_white);
    }
}
