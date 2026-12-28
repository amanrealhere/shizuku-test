package com.samsung.android.core.p063ai.sdkcommon;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0012\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0011HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/core/ai/sdkcommon/PromptTensor;", "Landroid/os/Parcelable;", "mPromptName", "", "mPromptString", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "inParcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getMPromptName", "()Ljava/lang/String;", "getMPromptString", "writeToParcel", "", "dest", "flags", "", "describeContents", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class PromptTensor implements Parcelable {
    private final String mPromptName;
    private final String mPromptString;
    public static final Parcelable.Creator<PromptTensor> CREATOR = new Parcelable.Creator<PromptTensor>() { // from class: com.samsung.android.core.ai.sdkcommon.PromptTensor$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PromptTensor createFromParcel(Parcel source) {
            AbstractC6405j.m14278f(source, "source");
            return new PromptTensor(source, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PromptTensor[] newArray(int size) {
            return new PromptTensor[size];
        }
    };

    public /* synthetic */ PromptTensor(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public static /* synthetic */ PromptTensor copy$default(PromptTensor promptTensor, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = promptTensor.mPromptName;
        }
        if ((i11 & 2) != 0) {
            str2 = promptTensor.mPromptString;
        }
        return promptTensor.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMPromptName() {
        return this.mPromptName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMPromptString() {
        return this.mPromptString;
    }

    public final PromptTensor copy(String mPromptName, String mPromptString) {
        AbstractC6405j.m14278f(mPromptName, "mPromptName");
        AbstractC6405j.m14278f(mPromptString, "mPromptString");
        return new PromptTensor(mPromptName, mPromptString);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromptTensor)) {
            return false;
        }
        PromptTensor promptTensor = (PromptTensor) other;
        return AbstractC6405j.m14274b(this.mPromptName, promptTensor.mPromptName) && AbstractC6405j.m14274b(this.mPromptString, promptTensor.mPromptString);
    }

    public final String getMPromptName() {
        return this.mPromptName;
    }

    public final String getMPromptString() {
        return this.mPromptString;
    }

    public int hashCode() {
        return this.mPromptString.hashCode() + (this.mPromptName.hashCode() * 31);
    }

    public String toString() {
        return AbstractC2834b.m8494k("PromptTensor(mPromptName=", this.mPromptName, ", mPromptString=", this.mPromptString, ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.mPromptName);
        dest.writeString(this.mPromptString);
    }

    public PromptTensor(String mPromptName, String mPromptString) {
        AbstractC6405j.m14278f(mPromptName, "mPromptName");
        AbstractC6405j.m14278f(mPromptString, "mPromptString");
        this.mPromptName = mPromptName;
        this.mPromptString = mPromptString;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private PromptTensor(Parcel parcel) {
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        this(string, string2 != null ? string2 : "");
    }
}
