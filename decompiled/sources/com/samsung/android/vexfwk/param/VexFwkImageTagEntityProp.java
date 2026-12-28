package com.samsung.android.vexfwk.param;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0006\u0010'\u001a\u00020\rJ\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\rHÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u00063"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkImageTagEntityProp;", "Landroid/os/Parcelable;", "entityType", "Lcom/samsung/android/vexfwk/param/EntityType;", "mainCategoryTag", "", "mainCategoryTagScore", "", "subCategoryTag", "subCategoryTagScore", "region", "Landroid/graphics/Rect;", "clusterId", "", "clusterIdStory", "<init>", "(Lcom/samsung/android/vexfwk/param/EntityType;Ljava/lang/String;FLjava/lang/String;FLandroid/graphics/Rect;II)V", "getEntityType", "()Lcom/samsung/android/vexfwk/param/EntityType;", "getMainCategoryTag", "()Ljava/lang/String;", "getMainCategoryTagScore", "()F", "getSubCategoryTag", "getSubCategoryTagScore", "getRegion", "()Landroid/graphics/Rect;", "getClusterId", "()I", "getClusterIdStory", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkImageTagEntityProp implements Parcelable {
    public static final Parcelable.Creator<VexFwkImageTagEntityProp> CREATOR = new Creator();
    private final int clusterId;
    private final int clusterIdStory;
    private final EntityType entityType;
    private final String mainCategoryTag;
    private final float mainCategoryTagScore;
    private final Rect region;
    private final String subCategoryTag;
    private final float subCategoryTagScore;

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkImageTagEntityProp> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkImageTagEntityProp createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new VexFwkImageTagEntityProp(EntityType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readFloat(), parcel.readString(), parcel.readFloat(), (Rect) parcel.readParcelable(VexFwkImageTagEntityProp.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkImageTagEntityProp[] newArray(int i11) {
            return new VexFwkImageTagEntityProp[i11];
        }
    }

    public VexFwkImageTagEntityProp(EntityType entityType, String mainCategoryTag, float f11, String subCategoryTag, float f12, Rect region, int i11, int i12) {
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(mainCategoryTag, "mainCategoryTag");
        AbstractC6405j.m14278f(subCategoryTag, "subCategoryTag");
        AbstractC6405j.m14278f(region, "region");
        this.entityType = entityType;
        this.mainCategoryTag = mainCategoryTag;
        this.mainCategoryTagScore = f11;
        this.subCategoryTag = subCategoryTag;
        this.subCategoryTagScore = f12;
        this.region = region;
        this.clusterId = i11;
        this.clusterIdStory = i12;
    }

    public static /* synthetic */ VexFwkImageTagEntityProp copy$default(VexFwkImageTagEntityProp vexFwkImageTagEntityProp, EntityType entityType, String str, float f11, String str2, float f12, Rect rect, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            entityType = vexFwkImageTagEntityProp.entityType;
        }
        if ((i13 & 2) != 0) {
            str = vexFwkImageTagEntityProp.mainCategoryTag;
        }
        if ((i13 & 4) != 0) {
            f11 = vexFwkImageTagEntityProp.mainCategoryTagScore;
        }
        if ((i13 & 8) != 0) {
            str2 = vexFwkImageTagEntityProp.subCategoryTag;
        }
        if ((i13 & 16) != 0) {
            f12 = vexFwkImageTagEntityProp.subCategoryTagScore;
        }
        if ((i13 & 32) != 0) {
            rect = vexFwkImageTagEntityProp.region;
        }
        if ((i13 & 64) != 0) {
            i11 = vexFwkImageTagEntityProp.clusterId;
        }
        if ((i13 & 128) != 0) {
            i12 = vexFwkImageTagEntityProp.clusterIdStory;
        }
        int i14 = i11;
        int i15 = i12;
        float f13 = f12;
        Rect rect2 = rect;
        return vexFwkImageTagEntityProp.copy(entityType, str, f11, str2, f13, rect2, i14, i15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EntityType getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMainCategoryTag() {
        return this.mainCategoryTag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getMainCategoryTagScore() {
        return this.mainCategoryTagScore;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubCategoryTag() {
        return this.subCategoryTag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getSubCategoryTagScore() {
        return this.subCategoryTagScore;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Rect getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getClusterId() {
        return this.clusterId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getClusterIdStory() {
        return this.clusterIdStory;
    }

    public final VexFwkImageTagEntityProp copy(EntityType entityType, String mainCategoryTag, float mainCategoryTagScore, String subCategoryTag, float subCategoryTagScore, Rect region, int clusterId, int clusterIdStory) {
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(mainCategoryTag, "mainCategoryTag");
        AbstractC6405j.m14278f(subCategoryTag, "subCategoryTag");
        AbstractC6405j.m14278f(region, "region");
        return new VexFwkImageTagEntityProp(entityType, mainCategoryTag, mainCategoryTagScore, subCategoryTag, subCategoryTagScore, region, clusterId, clusterIdStory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkImageTagEntityProp)) {
            return false;
        }
        VexFwkImageTagEntityProp vexFwkImageTagEntityProp = (VexFwkImageTagEntityProp) other;
        return this.entityType == vexFwkImageTagEntityProp.entityType && AbstractC6405j.m14274b(this.mainCategoryTag, vexFwkImageTagEntityProp.mainCategoryTag) && Float.compare(this.mainCategoryTagScore, vexFwkImageTagEntityProp.mainCategoryTagScore) == 0 && AbstractC6405j.m14274b(this.subCategoryTag, vexFwkImageTagEntityProp.subCategoryTag) && Float.compare(this.subCategoryTagScore, vexFwkImageTagEntityProp.subCategoryTagScore) == 0 && AbstractC6405j.m14274b(this.region, vexFwkImageTagEntityProp.region) && this.clusterId == vexFwkImageTagEntityProp.clusterId && this.clusterIdStory == vexFwkImageTagEntityProp.clusterIdStory;
    }

    public final int getClusterId() {
        return this.clusterId;
    }

    public final int getClusterIdStory() {
        return this.clusterIdStory;
    }

    public final EntityType getEntityType() {
        return this.entityType;
    }

    public final String getMainCategoryTag() {
        return this.mainCategoryTag;
    }

    public final float getMainCategoryTagScore() {
        return this.mainCategoryTagScore;
    }

    public final Rect getRegion() {
        return this.region;
    }

    public final String getSubCategoryTag() {
        return this.subCategoryTag;
    }

    public final float getSubCategoryTagScore() {
        return this.subCategoryTagScore;
    }

    public int hashCode() {
        return Integer.hashCode(this.clusterIdStory) + AbstractC2834b.m8485b(this.clusterId, (this.region.hashCode() + AbstractC0073a.m149a(this.subCategoryTagScore, AbstractC6317a.m14159c(AbstractC0073a.m149a(this.mainCategoryTagScore, AbstractC6317a.m14159c(this.entityType.hashCode() * 31, 31, this.mainCategoryTag), 31), 31, this.subCategoryTag), 31)) * 31, 31);
    }

    public String toString() {
        return "VexFwkImageTagEntityProp(entityType=" + this.entityType + ", mainCategoryTag=" + this.mainCategoryTag + ", mainCategoryTagScore=" + this.mainCategoryTagScore + ", subCategoryTag=" + this.subCategoryTag + ", subCategoryTagScore=" + this.subCategoryTagScore + ", region=" + this.region + ", clusterId=" + this.clusterId + ", clusterIdStory=" + this.clusterIdStory + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        this.entityType.writeToParcel(dest, flags);
        dest.writeString(this.mainCategoryTag);
        dest.writeFloat(this.mainCategoryTagScore);
        dest.writeString(this.subCategoryTag);
        dest.writeFloat(this.subCategoryTagScore);
        dest.writeParcelable(this.region, flags);
        dest.writeInt(this.clusterId);
        dest.writeInt(this.clusterIdStory);
    }
}
