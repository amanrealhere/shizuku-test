package p203hy;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p252jy.C6233b;

/* JADX INFO: renamed from: hy.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5530o {
    private volatile AtomicReferenceArray<Object> array;

    public C5530o(int i11) {
        this.array = new AtomicReferenceArray<>(i11);
    }

    /* JADX INFO: renamed from: a */
    public final int m13073a() {
        return this.array.length();
    }

    /* JADX INFO: renamed from: b */
    public final Object m13074b(int i11) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i11 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m13075c(int i11, C6233b c6233b) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i11 < length) {
            atomicReferenceArray.set(i11, c6233b);
            return;
        }
        int i12 = i11 + 1;
        int i13 = length * 2;
        if (i12 < i13) {
            i12 = i13;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i12);
        for (int i14 = 0; i14 < length; i14++) {
            atomicReferenceArray2.set(i14, atomicReferenceArray.get(i14));
        }
        atomicReferenceArray2.set(i11, c6233b);
        this.array = atomicReferenceArray2;
    }
}
