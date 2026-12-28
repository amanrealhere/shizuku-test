package com.samsung.android.sdk.routines.p070v3.interfaces;

import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\n¨\u0006!"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolTags;", "", "", "get", "set", "navigate", "notify", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolTags;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getGet", "b", "getSet", "c", "getNavigate", "d", "getNotify", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class UnifiedToolTags {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String get;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String set;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String navigate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String notify;

    public UnifiedToolTags() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ UnifiedToolTags copy$default(UnifiedToolTags unifiedToolTags, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = unifiedToolTags.get;
        }
        if ((i11 & 2) != 0) {
            str2 = unifiedToolTags.set;
        }
        if ((i11 & 4) != 0) {
            str3 = unifiedToolTags.navigate;
        }
        if ((i11 & 8) != 0) {
            str4 = unifiedToolTags.notify;
        }
        return unifiedToolTags.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGet() {
        return this.get;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSet() {
        return this.set;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNavigate() {
        return this.navigate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNotify() {
        return this.notify;
    }

    public final UnifiedToolTags copy(String get, String set, String navigate, String notify) {
        return new UnifiedToolTags(get, set, navigate, notify);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnifiedToolTags)) {
            return false;
        }
        UnifiedToolTags unifiedToolTags = (UnifiedToolTags) other;
        return AbstractC6405j.m14274b(this.get, unifiedToolTags.get) && AbstractC6405j.m14274b(this.set, unifiedToolTags.set) && AbstractC6405j.m14274b(this.navigate, unifiedToolTags.navigate) && AbstractC6405j.m14274b(this.notify, unifiedToolTags.notify);
    }

    public final String getGet() {
        return this.get;
    }

    public final String getNavigate() {
        return this.navigate;
    }

    public final String getNotify() {
        return this.notify;
    }

    public final String getSet() {
        return this.set;
    }

    public int hashCode() {
        String str = this.get;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.set;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.navigate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.notify;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UnifiedToolTags(get=");
        sb2.append(this.get);
        sb2.append(", set=");
        sb2.append(this.set);
        sb2.append(", navigate=");
        sb2.append(this.navigate);
        sb2.append(", notify=");
        return AbstractC2932a.m8660a(sb2, this.notify, ')');
    }

    public UnifiedToolTags(String str, String str2, String str3, String str4) {
        this.get = str;
        this.set = str2;
        this.navigate = str3;
        this.notify = str4;
    }

    public /* synthetic */ UnifiedToolTags(String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4);
    }
}
