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
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0006\u0010\r\u001a\u00020\u000eJ\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0012R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/FileParameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "Landroid/os/Parcelable;", "uriString", "", "<init>", "(Ljava/lang/String;)V", "getUriString", "()Ljava/lang/String;", "getType", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "isValid", "", "toUri", "Landroid/net/Uri;", "component1", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class FileParameter implements Parameter, Parcelable {

    @Deprecated
    public static final String CONTENT_SCHEME = "content";

    @Deprecated
    public static final String FILE_SCHEME = "file";

    @InterfaceC0241b("uriString")
    private final String uriString;
    private static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<FileParameter> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/FileParameter$Companion;", "", "", "CONTENT_SCHEME", "Ljava/lang/String;", "FILE_SCHEME", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<FileParameter> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FileParameter createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new FileParameter(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FileParameter[] newArray(int i11) {
            return new FileParameter[i11];
        }
    }

    public FileParameter(String uriString) {
        AbstractC6405j.m14278f(uriString, "uriString");
        this.uriString = uriString;
    }

    public static /* synthetic */ FileParameter copy$default(FileParameter fileParameter, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = fileParameter.uriString;
        }
        return fileParameter.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUriString() {
        return this.uriString;
    }

    public final FileParameter copy(String uriString) {
        AbstractC6405j.m14278f(uriString, "uriString");
        return new FileParameter(uriString);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FileParameter) && AbstractC6405j.m14274b(this.uriString, ((FileParameter) other).uriString);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public ParameterType getType() {
        return ParameterType.FILE;
    }

    public final String getUriString() {
        return this.uriString;
    }

    public int hashCode() {
        return this.uriString.hashCode();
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
        return AbstractC2932a.m8660a(new StringBuilder("FileParameter(uriString="), this.uriString, ')');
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
    }
}
