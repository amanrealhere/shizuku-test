package com.samsung.android.app.smartcapture.smartselect.preview.textextraction;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/smartselect/preview/textextraction/ShapePreviewTextExtractionDataHolder;", "", "<init>", "()V", "TimedCacheEntry", "smartselect_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ShapePreviewTextExtractionDataHolder {

    /* JADX INFO: renamed from: a */
    public static final ShapePreviewTextExtractionDataHolder f16110a = new ShapePreviewTextExtractionDataHolder();

    /* JADX INFO: renamed from: b */
    public static final AtomicReference f16111b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public static C0915p1 f16112c;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/smartselect/preview/textextraction/ShapePreviewTextExtractionDataHolder$TimedCacheEntry;", "", "smartselect_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class TimedCacheEntry {

        /* JADX INFO: renamed from: a */
        public final ShapePreviewTextExtractionData f16113a;

        /* JADX INFO: renamed from: b */
        public final long f16114b;

        public TimedCacheEntry(ShapePreviewTextExtractionData shapePreviewTextExtractionData, long j11) {
            this.f16113a = shapePreviewTextExtractionData;
            this.f16114b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TimedCacheEntry)) {
                return false;
            }
            TimedCacheEntry timedCacheEntry = (TimedCacheEntry) obj;
            return AbstractC6405j.m14274b(this.f16113a, timedCacheEntry.f16113a) && this.f16114b == timedCacheEntry.f16114b;
        }

        public final int hashCode() {
            return Long.hashCode(this.f16114b) + (this.f16113a.hashCode() * 31);
        }

        public final String toString() {
            return "TimedCacheEntry(data=" + this.f16113a + ", timestamp=" + this.f16114b + ")";
        }
    }

    private ShapePreviewTextExtractionDataHolder() {
    }

    /* JADX INFO: renamed from: a */
    public static ShapePreviewTextExtractionData m7740a() {
        AtomicReference atomicReference = f16111b;
        TimedCacheEntry timedCacheEntry = (TimedCacheEntry) atomicReference.get();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (timedCacheEntry != null && jElapsedRealtime - timedCacheEntry.f16114b <= 60000) {
            return timedCacheEntry.f16113a;
        }
        C0915p1 c0915p1 = f16112c;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        atomicReference.set(null);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m7741b(ShapePreviewTextExtractionData shapePreviewTextExtractionData) {
        f16111b.set(new TimedCacheEntry(shapePreviewTextExtractionData, SystemClock.elapsedRealtime()));
        C0915p1 c0915p1 = f16112c;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        f16112c = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new ShapePreviewTextExtractionDataHolder$setData$1(2, null), 3);
    }
}
