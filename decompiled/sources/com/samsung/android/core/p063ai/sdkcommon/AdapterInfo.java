package com.samsung.android.core.p063ai.sdkcommon;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0012\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\u000e\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0003J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0018HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u0011¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/core/ai/sdkcommon/AdapterInfo;", "Landroid/os/Parcelable;", "loraConfigJson", "", "samplerJson", "loraName", "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getLoraConfigJson", "()Ljava/lang/String;", "getSamplerJson", "getLoraName", "setLoraName", "(Ljava/lang/String;)V", "getLanguage", "setLanguage", "", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class AdapterInfo implements Parcelable {
    private String language;
    private final String loraConfigJson;
    private String loraName;
    private final String samplerJson;
    public static final Parcelable.Creator<AdapterInfo> CREATOR = new Parcelable.Creator<AdapterInfo>() { // from class: com.samsung.android.core.ai.sdkcommon.AdapterInfo$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdapterInfo createFromParcel(Parcel source) {
            AbstractC6405j.m14278f(source, "source");
            return new AdapterInfo(source, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdapterInfo[] newArray(int size) {
            return new AdapterInfo[size];
        }
    };

    public /* synthetic */ AdapterInfo(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public static /* synthetic */ AdapterInfo copy$default(AdapterInfo adapterInfo, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = adapterInfo.loraConfigJson;
        }
        if ((i11 & 2) != 0) {
            str2 = adapterInfo.samplerJson;
        }
        if ((i11 & 4) != 0) {
            str3 = adapterInfo.loraName;
        }
        if ((i11 & 8) != 0) {
            str4 = adapterInfo.language;
        }
        return adapterInfo.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoraConfigJson() {
        return this.loraConfigJson;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSamplerJson() {
        return this.samplerJson;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoraName() {
        return this.loraName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final AdapterInfo copy(String loraConfigJson, String samplerJson, String loraName, String language) {
        AbstractC6405j.m14278f(loraConfigJson, "loraConfigJson");
        AbstractC6405j.m14278f(samplerJson, "samplerJson");
        AbstractC6405j.m14278f(loraName, "loraName");
        AbstractC6405j.m14278f(language, "language");
        return new AdapterInfo(loraConfigJson, samplerJson, loraName, language);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdapterInfo)) {
            return false;
        }
        AdapterInfo adapterInfo = (AdapterInfo) other;
        return AbstractC6405j.m14274b(this.loraConfigJson, adapterInfo.loraConfigJson) && AbstractC6405j.m14274b(this.samplerJson, adapterInfo.samplerJson) && AbstractC6405j.m14274b(this.loraName, adapterInfo.loraName) && AbstractC6405j.m14274b(this.language, adapterInfo.language);
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getLoraConfigJson() {
        return this.loraConfigJson;
    }

    public final String getLoraName() {
        return this.loraName;
    }

    public final String getSamplerJson() {
        return this.samplerJson;
    }

    public int hashCode() {
        return this.language.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.loraConfigJson.hashCode() * 31, 31, this.samplerJson), 31, this.loraName);
    }

    public final void setLanguage(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.language = str;
    }

    /* JADX INFO: renamed from: setLoraName, reason: collision with other method in class */
    public final void m22718setLoraName(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.loraName = str;
    }

    public String toString() {
        String str = this.loraConfigJson;
        String str2 = this.samplerJson;
        return AbstractC0073a.m168t(AbstractC8471a.m17555p("AdapterInfo(loraConfigJson=", str, ", samplerJson=", str2, ", loraName="), this.loraName, ", language=", this.language, ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        AbstractC6405j.m14278f(parcel, "parcel");
        parcel.writeString(this.loraConfigJson);
        parcel.writeString(this.samplerJson);
        parcel.writeString(this.loraName);
        parcel.writeString(this.language);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdapterInfo(String loraConfigJson) {
        this(loraConfigJson, null, null, null, 14, null);
        AbstractC6405j.m14278f(loraConfigJson, "loraConfigJson");
    }

    public final byte setLoraName(String loraName) {
        AbstractC6405j.m14278f(loraName, "loraName");
        String lowerCase = loraName.toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        this.loraName = lowerCase;
        return (byte) 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdapterInfo(String loraConfigJson, String samplerJson) {
        this(loraConfigJson, samplerJson, null, null, 12, null);
        AbstractC6405j.m14278f(loraConfigJson, "loraConfigJson");
        AbstractC6405j.m14278f(samplerJson, "samplerJson");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdapterInfo(String loraConfigJson, String samplerJson, String loraName) {
        this(loraConfigJson, samplerJson, loraName, null, 8, null);
        AbstractC6405j.m14278f(loraConfigJson, "loraConfigJson");
        AbstractC6405j.m14278f(samplerJson, "samplerJson");
        AbstractC6405j.m14278f(loraName, "loraName");
    }

    public AdapterInfo(String loraConfigJson, String samplerJson, String loraName, String language) {
        AbstractC6405j.m14278f(loraConfigJson, "loraConfigJson");
        AbstractC6405j.m14278f(samplerJson, "samplerJson");
        AbstractC6405j.m14278f(loraName, "loraName");
        AbstractC6405j.m14278f(language, "language");
        this.loraConfigJson = loraConfigJson;
        this.samplerJson = samplerJson;
        this.loraName = loraName;
        this.language = language;
    }

    public /* synthetic */ AdapterInfo(String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private AdapterInfo(Parcel parcel) {
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        string2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        string3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this(string, string2, string3, string4 != null ? string4 : "");
    }
}
