package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bj\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/EntityType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "ACTION_TAG", "OBJECT_TAG", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum EntityType implements Parcelable {
    ACTION_TAG,
    OBJECT_TAG;

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
    public static final Parcelable.Creator<EntityType> CREATOR = new Parcelable.Creator<EntityType>() { // from class: com.samsung.android.vexfwk.param.EntityType.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EntityType createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return EntityType.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EntityType[] newArray(int i11) {
            return new EntityType[i11];
        }
    };

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(name());
    }
}
