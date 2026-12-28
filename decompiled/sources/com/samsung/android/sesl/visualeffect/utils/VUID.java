package com.samsung.android.sesl.visualeffect.utils;

import android.util.Log;
import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\fJ\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\fJ\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R6\u0010\b\u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tj\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/VUID;", "", "tagKey", "", "<init>", "(I)V", "getTagKey", "()I", "idMap", "Ljava/util/HashMap;", "Ljava/util/UUID;", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "getOrCreateMemoized", "v", "get", "forget", ExtensionConst.VALUE_SCS_OP_CLEAR, "", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VUID {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VUID";
    private static final int UUID_TAG_KEY = 1029537645;
    private final HashMap<UUID, WeakReference<View>> idMap;
    private final int tagKey;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/VUID$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "UUID_TAG_KEY", "", "getUUID_TAG_KEY", "()I", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return VUID.TAG;
        }

        public final int getUUID_TAG_KEY() {
            return VUID.UUID_TAG_KEY;
        }

        private Companion() {
        }
    }

    public VUID() {
        this(0, 1, null);
    }

    public final void clear() {
        this.idMap.clear();
    }

    public final WeakReference<View> forget(View v5) {
        AbstractC6405j.m14278f(v5, "v");
        Object tag = v5.getTag(this.tagKey);
        if (tag == null) {
            return null;
        }
        v5.setTag(this.tagKey, null);
        WeakReference<View> weakReference = this.idMap.get(tag);
        AbstractC6419x.m14298c(this.idMap).remove(tag);
        return weakReference;
    }

    public final WeakReference<View> get(View v5) {
        AbstractC6405j.m14278f(v5, "v");
        Object tag = v5.getTag(this.tagKey);
        if (tag != null) {
            UUID uuid = tag instanceof UUID ? (UUID) tag : null;
            if (uuid != null && this.idMap.containsKey(uuid)) {
                return this.idMap.get(uuid);
            }
        }
        return null;
    }

    public final WeakReference<View> getOrCreateMemoized(View v5) {
        UUID uuidRandomUUID;
        AbstractC6405j.m14278f(v5, "v");
        if (v5.getTag(this.tagKey) != null) {
            Object tag = v5.getTag(this.tagKey);
            if ((tag instanceof UUID ? (UUID) tag : null) != null) {
                WeakReference<View> weakReference = this.idMap.get(tag);
                if (weakReference != null) {
                    return weakReference;
                }
                uuidRandomUUID = (UUID) tag;
            } else {
                Log.e(TAG, "key(=" + this.tagKey + ") of the tag on a view has corrupted by me.");
                uuidRandomUUID = UUID.randomUUID();
            }
        } else {
            uuidRandomUUID = UUID.randomUUID();
        }
        v5.setTag(this.tagKey, uuidRandomUUID);
        WeakReference<View> weakReference2 = new WeakReference<>(v5);
        this.idMap.put(uuidRandomUUID, weakReference2);
        return weakReference2;
    }

    public final int getTagKey() {
        return this.tagKey;
    }

    public VUID(int i11) {
        this.tagKey = i11;
        this.idMap = new HashMap<>();
    }

    public /* synthetic */ VUID(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? UUID_TAG_KEY : i11);
    }
}
