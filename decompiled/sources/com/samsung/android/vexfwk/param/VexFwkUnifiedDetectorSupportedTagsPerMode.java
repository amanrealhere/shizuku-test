package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000b\u001a\u00020\u0004J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkUnifiedDetectorSupportedTagsPerMode;", "Landroid/os/Parcelable;", "value", "Ljava/util/SortedMap;", "", "Ljava/util/SortedSet;", "", "<init>", "(Ljava/util/SortedMap;)V", "getValue", "()Ljava/util/SortedMap;", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkUnifiedDetectorSupportedTagsPerMode implements Parcelable {
    private final SortedMap<Integer, SortedSet<String>> value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkUnifiedDetectorSupportedTagsPerMode> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkUnifiedDetectorSupportedTagsPerMode$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkUnifiedDetectorSupportedTagsPerMode;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkUnifiedDetectorSupportedTagsPerMode> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(20));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkUnifiedDetectorSupportedTagsPerMode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkUnifiedDetectorSupportedTagsPerMode createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            TreeMap treeMap = new TreeMap();
            for (int i12 = 0; i12 != i11; i12++) {
                Integer numValueOf = Integer.valueOf(parcel.readInt());
                int i13 = parcel.readInt();
                TreeSet treeSet = new TreeSet();
                for (int i14 = 0; i14 != i13; i14++) {
                    treeSet.add(parcel.readString());
                }
                treeMap.put(numValueOf, treeSet);
            }
            return new VexFwkUnifiedDetectorSupportedTagsPerMode(treeMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkUnifiedDetectorSupportedTagsPerMode[] newArray(int i11) {
            return new VexFwkUnifiedDetectorSupportedTagsPerMode[i11];
        }
    }

    public VexFwkUnifiedDetectorSupportedTagsPerMode(SortedMap<Integer, SortedSet<String>> value) {
        AbstractC6405j.m14278f(value, "value");
        this.value = value;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final SortedMap<Integer, SortedSet<String>> getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        SortedMap<Integer, SortedSet<String>> sortedMap = this.value;
        dest.writeInt(sortedMap.size());
        for (Map.Entry<Integer, SortedSet<String>> entry : sortedMap.entrySet()) {
            dest.writeInt(entry.getKey().intValue());
            SortedSet<String> value = entry.getValue();
            dest.writeInt(value.size());
            Iterator<String> it = value.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
        }
    }
}
