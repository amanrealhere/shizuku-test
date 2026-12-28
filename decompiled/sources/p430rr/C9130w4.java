package p430rr;

import com.samsung.android.sdk.scs.base.StatusCodes;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: rr.w4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9130w4 {

    /* JADX INFO: renamed from: a */
    public final int f37957a;

    /* JADX INFO: renamed from: b */
    public final int f37958b;

    /* JADX INFO: renamed from: c */
    public final int f37959c;

    /* JADX INFO: renamed from: d */
    public final AtomicInteger f37960d;

    public C9130w4(float f11, float f12) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f37960d = atomicInteger;
        this.f37959c = (int) (f12 * 1000.0f);
        int i11 = (int) (f11 * 1000.0f);
        this.f37957a = i11;
        this.f37958b = i11 / 2;
        atomicInteger.set(i11);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18446a() {
        AtomicInteger atomicInteger;
        int i11;
        int i12;
        do {
            atomicInteger = this.f37960d;
            i11 = atomicInteger.get();
            if (i11 == 0) {
                return false;
            }
            i12 = i11 + StatusCodes.UNDEFINED;
        } while (!atomicInteger.compareAndSet(i11, Math.max(i12, 0)));
        return i12 > this.f37958b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9130w4)) {
            return false;
        }
        C9130w4 c9130w4 = (C9130w4) obj;
        return this.f37957a == c9130w4.f37957a && this.f37959c == c9130w4.f37959c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f37957a), Integer.valueOf(this.f37959c));
    }
}
