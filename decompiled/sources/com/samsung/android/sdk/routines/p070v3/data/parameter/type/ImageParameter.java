package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2933b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00012B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\rJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\tH\u0016J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0004HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0004HÆ\u0003J;\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020'HÖ\u0001J\t\u0010,\u001a\u00020\u0004HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020'R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\rR\u001e\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011¨\u00063"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ImageParameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "Landroid/os/Parcelable;", "id", "", "image", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Image;", "location", "starred", "", "albumId", "<init>", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Image;Ljava/lang/String;ZLjava/lang/String;)V", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Image;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getImage", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Image;", "setImage", "getLocation", "setLocation", "getStarred", "()Z", "setStarred", "(Z)V", "getAlbumId", "setAlbumId", "getType", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "isValid", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ImageParameter implements Parameter, Parcelable {

    @InterfaceC0241b("album_id")
    private String albumId;

    @InterfaceC0241b("id")
    private String id;

    @InterfaceC0241b("image")
    private Image image;

    @InterfaceC0241b("location")
    private String location;

    @InterfaceC0241b("starred")
    private boolean starred;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ImageParameter> CREATOR = new Creator();
    private static final String LOCATION_INTERNAL_STORAGE = "DeviceStorage";

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ImageParameter$Companion;", "", "", "LOCATION_INTERNAL_STORAGE", "Ljava/lang/String;", "getLOCATION_INTERNAL_STORAGE", "()Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final String getLOCATION_INTERNAL_STORAGE() {
            return ImageParameter.LOCATION_INTERNAL_STORAGE;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ImageParameter> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageParameter createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new ImageParameter(parcel.readString(), Image.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageParameter[] newArray(int i11) {
            return new ImageParameter[i11];
        }
    }

    public ImageParameter(String id2, Image image, String location, boolean z9, String albumId) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(location, "location");
        AbstractC6405j.m14278f(albumId, "albumId");
        this.id = id2;
        this.image = image;
        this.location = location;
        this.starred = z9;
        this.albumId = albumId;
    }

    public static /* synthetic */ ImageParameter copy$default(ImageParameter imageParameter, String str, Image image, String str2, boolean z9, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = imageParameter.id;
        }
        if ((i11 & 2) != 0) {
            image = imageParameter.image;
        }
        if ((i11 & 4) != 0) {
            str2 = imageParameter.location;
        }
        if ((i11 & 8) != 0) {
            z9 = imageParameter.starred;
        }
        if ((i11 & 16) != 0) {
            str3 = imageParameter.albumId;
        }
        String str4 = str3;
        String str5 = str2;
        return imageParameter.copy(str, image, str5, z9, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getStarred() {
        return this.starred;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAlbumId() {
        return this.albumId;
    }

    public final ImageParameter copy(String id2, Image image, String location, boolean starred, String albumId) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(location, "location");
        AbstractC6405j.m14278f(albumId, "albumId");
        return new ImageParameter(id2, image, location, starred, albumId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageParameter)) {
            return false;
        }
        ImageParameter imageParameter = (ImageParameter) other;
        return AbstractC6405j.m14274b(this.id, imageParameter.id) && AbstractC6405j.m14274b(this.image, imageParameter.image) && AbstractC6405j.m14274b(this.location, imageParameter.location) && this.starred == imageParameter.starred && AbstractC6405j.m14274b(this.albumId, imageParameter.albumId);
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getId() {
        return this.id;
    }

    public final Image getImage() {
        return this.image;
    }

    public final String getLocation() {
        return this.location;
    }

    public final boolean getStarred() {
        return this.starred;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public ParameterType getType() {
        return ParameterType.IMAGE;
    }

    public int hashCode() {
        return this.albumId.hashCode() + AbstractC0073a.m151c(AbstractC2933b.m8661a(this.location, (this.image.hashCode() + (this.id.hashCode() * 31)) * 31, 31), 31, this.starred);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public boolean isValid() {
        return this.id.length() > 0;
    }

    public final void setAlbumId(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.albumId = str;
    }

    public final void setId(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.id = str;
    }

    public final void setImage(Image image) {
        AbstractC6405j.m14278f(image, "<set-?>");
        this.image = image;
    }

    public final void setLocation(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.location = str;
    }

    public final void setStarred(boolean z9) {
        this.starred = z9;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public String toJsonString() {
        return Parameter.DefaultImpls.toJsonString(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ImageParameter(id=");
        sb2.append(this.id);
        sb2.append(", image=");
        sb2.append(this.image);
        sb2.append(", location=");
        sb2.append(this.location);
        sb2.append(", starred=");
        sb2.append(this.starred);
        sb2.append(", albumId=");
        return AbstractC2932a.m8660a(sb2, this.albumId, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.id);
        this.image.writeToParcel(dest, flags);
        dest.writeString(this.location);
        dest.writeInt(this.starred ? 1 : 0);
        dest.writeString(this.albumId);
    }

    public /* synthetic */ ImageParameter(String str, Image image, String str2, boolean z9, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, image, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? false : z9, (i11 & 16) != 0 ? "" : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageParameter(Image image) {
        this("", image, "", false, "");
        AbstractC6405j.m14278f(image, "image");
    }
}
