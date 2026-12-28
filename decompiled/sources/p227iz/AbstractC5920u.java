package p227iz;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iz.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5920u {

    /* JADX INFO: renamed from: a */
    public static final C5919t f26550a = new C5919t(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: b */
    public static final int f26551b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference[] f26552c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f26551b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i11 = 0; i11 < iHighestOneBit; i11++) {
            atomicReferenceArr[i11] = new AtomicReference();
        }
        f26552c = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m13567a(C5919t segment) {
        AbstractC6405j.m14278f(segment, "segment");
        if (segment.f26548f != null || segment.f26549g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f26546d) {
            return;
        }
        AtomicReference atomicReference = f26552c[(int) (Thread.currentThread().getId() & (((long) f26551b) - 1))];
        C5919t c5919t = f26550a;
        C5919t c5919t2 = (C5919t) atomicReference.getAndSet(c5919t);
        if (c5919t2 == c5919t) {
            return;
        }
        int i11 = c5919t2 != null ? c5919t2.f26545c : 0;
        if (i11 >= 65536) {
            atomicReference.set(c5919t2);
            return;
        }
        segment.f26548f = c5919t2;
        segment.f26544b = 0;
        segment.f26545c = i11 + SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        atomicReference.set(segment);
    }

    /* JADX INFO: renamed from: b */
    public static final C5919t m13568b() {
        AtomicReference atomicReference = f26552c[(int) (Thread.currentThread().getId() & (((long) f26551b) - 1))];
        C5919t c5919t = f26550a;
        C5919t c5919t2 = (C5919t) atomicReference.getAndSet(c5919t);
        if (c5919t2 == c5919t) {
            return new C5919t();
        }
        if (c5919t2 == null) {
            atomicReference.set(null);
            return new C5919t();
        }
        atomicReference.set(c5919t2.f26548f);
        c5919t2.f26548f = null;
        c5919t2.f26545c = 0;
        return c5919t2;
    }
}
