package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkImageTagEntity;", "Landroid/os/Parcelable;", "prop", "Lcom/samsung/android/vexfwk/param/VexFwkImageTagEntityProp;", "hierarchy", "", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkImageTagEntityProp;Ljava/util/List;)V", "getProp", "()Lcom/samsung/android/vexfwk/param/VexFwkImageTagEntityProp;", "getHierarchy", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkImageTagEntity implements Parcelable {
    public static final Parcelable.Creator<VexFwkImageTagEntity> CREATOR = new Creator();
    private final List<VexFwkImageTagEntityProp> hierarchy;
    private final VexFwkImageTagEntityProp prop;

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkImageTagEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkImageTagEntity createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            VexFwkImageTagEntityProp vexFwkImageTagEntityPropCreateFromParcel = VexFwkImageTagEntityProp.CREATOR.createFromParcel(parcel);
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            int iM17542c = 0;
            while (iM17542c != i11) {
                iM17542c = AbstractC8471a.m17542c(VexFwkImageTagEntityProp.CREATOR, parcel, arrayList, iM17542c, 1);
            }
            return new VexFwkImageTagEntity(vexFwkImageTagEntityPropCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkImageTagEntity[] newArray(int i11) {
            return new VexFwkImageTagEntity[i11];
        }
    }

    public VexFwkImageTagEntity(VexFwkImageTagEntityProp prop, List<VexFwkImageTagEntityProp> hierarchy) {
        AbstractC6405j.m14278f(prop, "prop");
        AbstractC6405j.m14278f(hierarchy, "hierarchy");
        this.prop = prop;
        this.hierarchy = hierarchy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VexFwkImageTagEntity copy$default(VexFwkImageTagEntity vexFwkImageTagEntity, VexFwkImageTagEntityProp vexFwkImageTagEntityProp, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            vexFwkImageTagEntityProp = vexFwkImageTagEntity.prop;
        }
        if ((i11 & 2) != 0) {
            list = vexFwkImageTagEntity.hierarchy;
        }
        return vexFwkImageTagEntity.copy(vexFwkImageTagEntityProp, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VexFwkImageTagEntityProp getProp() {
        return this.prop;
    }

    public final List<VexFwkImageTagEntityProp> component2() {
        return this.hierarchy;
    }

    public final VexFwkImageTagEntity copy(VexFwkImageTagEntityProp prop, List<VexFwkImageTagEntityProp> hierarchy) {
        AbstractC6405j.m14278f(prop, "prop");
        AbstractC6405j.m14278f(hierarchy, "hierarchy");
        return new VexFwkImageTagEntity(prop, hierarchy);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkImageTagEntity)) {
            return false;
        }
        VexFwkImageTagEntity vexFwkImageTagEntity = (VexFwkImageTagEntity) other;
        return AbstractC6405j.m14274b(this.prop, vexFwkImageTagEntity.prop) && AbstractC6405j.m14274b(this.hierarchy, vexFwkImageTagEntity.hierarchy);
    }

    public final List<VexFwkImageTagEntityProp> getHierarchy() {
        return this.hierarchy;
    }

    public final VexFwkImageTagEntityProp getProp() {
        return this.prop;
    }

    public int hashCode() {
        return this.hierarchy.hashCode() + (this.prop.hashCode() * 31);
    }

    public String toString() {
        return "VexFwkImageTagEntity(prop=" + this.prop + ", hierarchy=" + this.hierarchy + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        this.prop.writeToParcel(dest, flags);
        Iterator itM17558s = AbstractC8471a.m17558s(dest, this.hierarchy);
        while (itM17558s.hasNext()) {
            ((VexFwkImageTagEntityProp) itM17558s.next()).writeToParcel(dest, flags);
        }
    }
}
