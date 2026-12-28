package com.samsung.android.app.smartcapture.screenshot.textextraction;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/textextraction/CaptureTextExtractionDataHolder;", "", "<init>", "()V", "TimedCacheEntry", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CaptureTextExtractionDataHolder {

    /* JADX INFO: renamed from: a */
    public static final CaptureTextExtractionDataHolder f15101a = new CaptureTextExtractionDataHolder();

    /* JADX INFO: renamed from: b */
    public static final AtomicReference f15102b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public static C0915p1 f15103c;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/textextraction/CaptureTextExtractionDataHolder$TimedCacheEntry;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class TimedCacheEntry {

        /* JADX INFO: renamed from: a */
        public final CaptureTextExtractionData f15104a;

        /* JADX INFO: renamed from: b */
        public final long f15105b;

        public TimedCacheEntry(CaptureTextExtractionData captureTextExtractionData, long j11) {
            this.f15104a = captureTextExtractionData;
            this.f15105b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TimedCacheEntry)) {
                return false;
            }
            TimedCacheEntry timedCacheEntry = (TimedCacheEntry) obj;
            return AbstractC6405j.m14274b(this.f15104a, timedCacheEntry.f15104a) && this.f15105b == timedCacheEntry.f15105b;
        }

        public final int hashCode() {
            return Long.hashCode(this.f15105b) + (this.f15104a.hashCode() * 31);
        }

        public final String toString() {
            return "TimedCacheEntry(data=" + this.f15104a + ", timestamp=" + this.f15105b + ")";
        }
    }

    private CaptureTextExtractionDataHolder() {
    }

    /* JADX INFO: renamed from: a */
    public static CaptureTextExtractionData m7436a() {
        AtomicReference atomicReference = f15102b;
        TimedCacheEntry timedCacheEntry = (TimedCacheEntry) atomicReference.get();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (timedCacheEntry != null && jElapsedRealtime - timedCacheEntry.f15105b <= 60000) {
            return timedCacheEntry.f15104a;
        }
        C0915p1 c0915p1 = f15103c;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        atomicReference.set(null);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m7437b(CaptureTextExtractionData captureTextExtractionData) {
        f15102b.set(new TimedCacheEntry(captureTextExtractionData, SystemClock.elapsedRealtime()));
        C0915p1 c0915p1 = f15103c;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        f15103c = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new CaptureTextExtractionDataHolder$setData$1(2, null), 3);
    }
}
