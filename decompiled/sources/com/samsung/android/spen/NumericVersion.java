package com.samsung.android.spen;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0000H\u0096\u0002J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÂ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/spen/NumericVersion;", "", "segments", "", "", "<init>", "(Ljava/util/List;)V", "compareTo", "other", "component1", "copy", "equals", "", "", "hashCode", "toString", "", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
final /* data */ class NumericVersion implements Comparable<NumericVersion> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Integer> segments;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/NumericVersion$Companion;", "", "<init>", "()V", "parse", "Lcom/samsung/android/spen/NumericVersion;", "versionName", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NumericVersion parse(String versionName) {
            List listM21660O;
            int size;
            if (versionName == null || AbstractC12165o.m21648C(versionName) || 3 > (size = (listM21660O = AbstractC12165o.m21660O(versionName, new char[]{'.'})).size()) || size >= 5) {
                return null;
            }
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21660O, 10));
            Iterator it = listM21660O.iterator();
            while (it.hasNext()) {
                Integer numM21695p = AbstractC12172v.m21695p(AbstractC12165o.m21669X((String) it.next()).toString());
                if (numM21695p == null || numM21695p.intValue() < 0) {
                    return null;
                }
                arrayList.add(numM21695p);
            }
            return new NumericVersion(arrayList);
        }

        private Companion() {
        }
    }

    public NumericVersion(List<Integer> segments) {
        AbstractC6405j.m14278f(segments, "segments");
        this.segments = segments;
    }

    private final List<Integer> component1() {
        return this.segments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NumericVersion copy$default(NumericVersion numericVersion, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = numericVersion.segments;
        }
        return numericVersion.copy(list);
    }

    public final NumericVersion copy(List<Integer> segments) {
        AbstractC6405j.m14278f(segments, "segments");
        return new NumericVersion(segments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NumericVersion) && AbstractC6405j.m14274b(this.segments, ((NumericVersion) other).segments);
    }

    public int hashCode() {
        return this.segments.hashCode();
    }

    public String toString() {
        return AbstractC8471a.m17551l(new StringBuilder("NumericVersion(segments="), this.segments, ')');
    }

    @Override // java.lang.Comparable
    public int compareTo(NumericVersion other) {
        AbstractC6405j.m14278f(other, "other");
        int iMax = Math.max(this.segments.size(), other.segments.size());
        int i11 = 0;
        while (i11 < iMax) {
            List<Integer> list = this.segments;
            int iIntValue = ((i11 < 0 || i11 >= list.size()) ? 0 : list.get(i11)).intValue();
            List<Integer> list2 = other.segments;
            int iIntValue2 = ((i11 < 0 || i11 >= list2.size()) ? 0 : list2.get(i11)).intValue();
            if (iIntValue != iIntValue2) {
                return AbstractC6405j.m14279g(iIntValue, iIntValue2);
            }
            i11++;
        }
        return 0;
    }
}
