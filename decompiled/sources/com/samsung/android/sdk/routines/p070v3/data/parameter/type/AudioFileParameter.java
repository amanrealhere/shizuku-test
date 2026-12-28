package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import ad.InterfaceC0241b;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0018R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/AudioFileParameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "Landroid/os/Parcelable;", "uriString", "", "extension", "fileName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUriString", "()Ljava/lang/String;", "getExtension", "getFileName", "getType", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "isValid", "", "toUri", "Landroid/net/Uri;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class AudioFileParameter implements Parameter, Parcelable {

    @Deprecated
    public static final String CONTENT_SCHEME = "content";

    @Deprecated
    public static final String FILE_SCHEME = "file";

    @InterfaceC0241b("extension")
    private final String extension;

    @InterfaceC0241b("fileName")
    private final String fileName;

    @InterfaceC0241b("uriString")
    private final String uriString;
    private static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<AudioFileParameter> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/AudioFileParameter$Companion;", "", "", "CONTENT_SCHEME", "Ljava/lang/String;", "FILE_SCHEME", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<AudioFileParameter> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AudioFileParameter createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new AudioFileParameter(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AudioFileParameter[] newArray(int i11) {
            return new AudioFileParameter[i11];
        }
    }

    public AudioFileParameter(String uriString, String str, String str2) {
        AbstractC6405j.m14278f(uriString, "uriString");
        this.uriString = uriString;
        this.extension = str;
        this.fileName = str2;
    }

    public static /* synthetic */ AudioFileParameter copy$default(AudioFileParameter audioFileParameter, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = audioFileParameter.uriString;
        }
        if ((i11 & 2) != 0) {
            str2 = audioFileParameter.extension;
        }
        if ((i11 & 4) != 0) {
            str3 = audioFileParameter.fileName;
        }
        return audioFileParameter.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUriString() {
        return this.uriString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    public final AudioFileParameter copy(String uriString, String extension, String fileName) {
        AbstractC6405j.m14278f(uriString, "uriString");
        return new AudioFileParameter(uriString, extension, fileName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioFileParameter)) {
            return false;
        }
        AudioFileParameter audioFileParameter = (AudioFileParameter) other;
        return AbstractC6405j.m14274b(this.uriString, audioFileParameter.uriString) && AbstractC6405j.m14274b(this.extension, audioFileParameter.extension) && AbstractC6405j.m14274b(this.fileName, audioFileParameter.fileName);
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getFileName() {
        return this.fileName;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public ParameterType getType() {
        return ParameterType.AUDIO_FILE;
    }

    public final String getUriString() {
        return this.uriString;
    }

    public int hashCode() {
        int iHashCode = this.uriString.hashCode() * 31;
        String str = this.extension;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fileName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public boolean isValid() {
        Object objM20541a;
        if (AbstractC12165o.m21648C(this.uriString)) {
            return false;
        }
        try {
            objM20541a = toUri().getScheme();
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        String str = (String) objM20541a;
        if (str != null) {
            return str.equalsIgnoreCase("content") || str.equalsIgnoreCase("file");
        }
        return false;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public String toJsonString() {
        return Parameter.DefaultImpls.toJsonString(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioFileParameter(uriString=");
        sb2.append(this.uriString);
        sb2.append(", extension=");
        sb2.append(this.extension);
        sb2.append(", fileName=");
        return AbstractC2932a.m8660a(sb2, this.fileName, ')');
    }

    public final Uri toUri() {
        Uri uri = Uri.parse(this.uriString);
        AbstractC6405j.m14277e(uri, "parse(...)");
        return uri;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.uriString);
        dest.writeString(this.extension);
        dest.writeString(this.fileName);
    }

    public /* synthetic */ AudioFileParameter(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3);
    }
}
