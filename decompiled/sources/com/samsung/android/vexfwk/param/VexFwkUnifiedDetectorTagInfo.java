package com.samsung.android.vexfwk.param;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001J\u0006\u0010%\u001a\u00020\u0003J\u0013\u0010&\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001b¨\u00060"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkUnifiedDetectorTagInfo;", "Landroid/os/Parcelable;", "tagCategory", "", "tag", "", "score", "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "trackId", "supportedTrackId", "", "isSceneCategory", "isObjectCategory", "<init>", "(ILjava/lang/String;FLandroid/graphics/Rect;IZZZ)V", "getTagCategory", "()I", "getTag", "()Ljava/lang/String;", "getScore", "()F", "getRect", "()Landroid/graphics/Rect;", "getTrackId", "getSupportedTrackId", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkUnifiedDetectorTagInfo implements Parcelable {
    public static final Parcelable.Creator<VexFwkUnifiedDetectorTagInfo> CREATOR = new Creator();
    private final boolean isObjectCategory;
    private final boolean isSceneCategory;
    private final Rect rect;
    private final float score;
    private final boolean supportedTrackId;
    private final String tag;
    private final int tagCategory;
    private final int trackId;

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkUnifiedDetectorTagInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkUnifiedDetectorTagInfo createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            String string = parcel.readString();
            float f11 = parcel.readFloat();
            Rect rect = (Rect) parcel.readParcelable(VexFwkUnifiedDetectorTagInfo.class.getClassLoader());
            int i12 = parcel.readInt();
            boolean z9 = false;
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                z9 = true;
            }
            if (parcel.readInt() == 0) {
                z11 = z9;
            }
            return new VexFwkUnifiedDetectorTagInfo(i11, string, f11, rect, i12, z9, z11, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkUnifiedDetectorTagInfo[] newArray(int i11) {
            return new VexFwkUnifiedDetectorTagInfo[i11];
        }
    }

    public VexFwkUnifiedDetectorTagInfo(int i11, String tag, float f11, Rect rect, int i12, boolean z9, boolean z11, boolean z12) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(rect, "rect");
        this.tagCategory = i11;
        this.tag = tag;
        this.score = f11;
        this.rect = rect;
        this.trackId = i12;
        this.supportedTrackId = z9;
        this.isSceneCategory = z11;
        this.isObjectCategory = z12;
    }

    public static /* synthetic */ VexFwkUnifiedDetectorTagInfo copy$default(VexFwkUnifiedDetectorTagInfo vexFwkUnifiedDetectorTagInfo, int i11, String str, float f11, Rect rect, int i12, boolean z9, boolean z11, boolean z12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = vexFwkUnifiedDetectorTagInfo.tagCategory;
        }
        if ((i13 & 2) != 0) {
            str = vexFwkUnifiedDetectorTagInfo.tag;
        }
        if ((i13 & 4) != 0) {
            f11 = vexFwkUnifiedDetectorTagInfo.score;
        }
        if ((i13 & 8) != 0) {
            rect = vexFwkUnifiedDetectorTagInfo.rect;
        }
        if ((i13 & 16) != 0) {
            i12 = vexFwkUnifiedDetectorTagInfo.trackId;
        }
        if ((i13 & 32) != 0) {
            z9 = vexFwkUnifiedDetectorTagInfo.supportedTrackId;
        }
        if ((i13 & 64) != 0) {
            z11 = vexFwkUnifiedDetectorTagInfo.isSceneCategory;
        }
        if ((i13 & 128) != 0) {
            z12 = vexFwkUnifiedDetectorTagInfo.isObjectCategory;
        }
        boolean z13 = z11;
        boolean z14 = z12;
        int i14 = i12;
        boolean z15 = z9;
        return vexFwkUnifiedDetectorTagInfo.copy(i11, str, f11, rect, i14, z15, z13, z14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTagCategory() {
        return this.tagCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Rect getRect() {
        return this.rect;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTrackId() {
        return this.trackId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSupportedTrackId() {
        return this.supportedTrackId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsSceneCategory() {
        return this.isSceneCategory;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsObjectCategory() {
        return this.isObjectCategory;
    }

    public final VexFwkUnifiedDetectorTagInfo copy(int tagCategory, String tag, float score, Rect rect, int trackId, boolean supportedTrackId, boolean isSceneCategory, boolean isObjectCategory) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(rect, "rect");
        return new VexFwkUnifiedDetectorTagInfo(tagCategory, tag, score, rect, trackId, supportedTrackId, isSceneCategory, isObjectCategory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkUnifiedDetectorTagInfo)) {
            return false;
        }
        VexFwkUnifiedDetectorTagInfo vexFwkUnifiedDetectorTagInfo = (VexFwkUnifiedDetectorTagInfo) other;
        return this.tagCategory == vexFwkUnifiedDetectorTagInfo.tagCategory && AbstractC6405j.m14274b(this.tag, vexFwkUnifiedDetectorTagInfo.tag) && Float.compare(this.score, vexFwkUnifiedDetectorTagInfo.score) == 0 && AbstractC6405j.m14274b(this.rect, vexFwkUnifiedDetectorTagInfo.rect) && this.trackId == vexFwkUnifiedDetectorTagInfo.trackId && this.supportedTrackId == vexFwkUnifiedDetectorTagInfo.supportedTrackId && this.isSceneCategory == vexFwkUnifiedDetectorTagInfo.isSceneCategory && this.isObjectCategory == vexFwkUnifiedDetectorTagInfo.isObjectCategory;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final float getScore() {
        return this.score;
    }

    public final boolean getSupportedTrackId() {
        return this.supportedTrackId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final int getTagCategory() {
        return this.tagCategory;
    }

    public final int getTrackId() {
        return this.trackId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isObjectCategory) + AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC2834b.m8485b(this.trackId, (this.rect.hashCode() + AbstractC0073a.m149a(this.score, AbstractC6317a.m14159c(Integer.hashCode(this.tagCategory) * 31, 31, this.tag), 31)) * 31, 31), 31, this.supportedTrackId), 31, this.isSceneCategory);
    }

    public final boolean isObjectCategory() {
        return this.isObjectCategory;
    }

    public final boolean isSceneCategory() {
        return this.isSceneCategory;
    }

    public String toString() {
        int i11 = this.tagCategory;
        String str = this.tag;
        float f11 = this.score;
        Rect rect = this.rect;
        int i12 = this.trackId;
        boolean z9 = this.supportedTrackId;
        boolean z11 = this.isSceneCategory;
        boolean z12 = this.isObjectCategory;
        StringBuilder sbM8499p = AbstractC2834b.m8499p("VexFwkUnifiedDetectorTagInfo(tagCategory=", i11, ", tag=", str, ", score=");
        sbM8499p.append(f11);
        sbM8499p.append(", rect=");
        sbM8499p.append(rect);
        sbM8499p.append(", trackId=");
        sbM8499p.append(i12);
        sbM8499p.append(", supportedTrackId=");
        sbM8499p.append(z9);
        sbM8499p.append(", isSceneCategory=");
        sbM8499p.append(z11);
        sbM8499p.append(", isObjectCategory=");
        sbM8499p.append(z12);
        sbM8499p.append(")");
        return sbM8499p.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeInt(this.tagCategory);
        dest.writeString(this.tag);
        dest.writeFloat(this.score);
        dest.writeParcelable(this.rect, flags);
        dest.writeInt(this.trackId);
        dest.writeInt(this.supportedTrackId ? 1 : 0);
        dest.writeInt(this.isSceneCategory ? 1 : 0);
        dest.writeInt(this.isObjectCategory ? 1 : 0);
    }
}
