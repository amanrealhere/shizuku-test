package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityValidation;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "getPhoneValidationRegex", "()Ljava/lang/String;", "phoneValidationRegex", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class EntityValidation implements Parcelable {
    public static final Parcelable.Creator<EntityValidation> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("phoneValidationRegex")
    private final String phoneValidationRegex;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<EntityValidation> {
        @Override // android.os.Parcelable.Creator
        public final EntityValidation createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new EntityValidation(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final EntityValidation[] newArray(int i11) {
            return new EntityValidation[i11];
        }
    }

    public EntityValidation(String str) {
        this.phoneValidationRegex = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EntityValidation) && AbstractC6405j.m14274b(this.phoneValidationRegex, ((EntityValidation) obj).phoneValidationRegex);
    }

    public final int hashCode() {
        String str = this.phoneValidationRegex;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC2834b.m8493j("EntityValidation(phoneValidationRegex=", this.phoneValidationRegex, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.phoneValidationRegex);
    }
}
