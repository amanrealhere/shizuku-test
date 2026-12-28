package com.samsung.android.sdk.routines.p070v3.data.parameter;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterType;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/ParameterField;", "Landroid/os/Parcelable;", "nameId", "", "type", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "<init>", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;)V", "getNameId", "()Ljava/lang/String;", "getType", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ParameterField implements Parcelable {
    public static final Parcelable.Creator<ParameterField> CREATOR = new Creator();
    private final String nameId;
    private final ParameterType type;

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ParameterField> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParameterField createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new ParameterField(parcel.readString(), ParameterType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParameterField[] newArray(int i11) {
            return new ParameterField[i11];
        }
    }

    public ParameterField(String nameId, ParameterType type) {
        AbstractC6405j.m14278f(nameId, "nameId");
        AbstractC6405j.m14278f(type, "type");
        this.nameId = nameId;
        this.type = type;
    }

    public static /* synthetic */ ParameterField copy$default(ParameterField parameterField, String str, ParameterType parameterType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = parameterField.nameId;
        }
        if ((i11 & 2) != 0) {
            parameterType = parameterField.type;
        }
        return parameterField.copy(str, parameterType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ParameterType getType() {
        return this.type;
    }

    public final ParameterField copy(String nameId, ParameterType type) {
        AbstractC6405j.m14278f(nameId, "nameId");
        AbstractC6405j.m14278f(type, "type");
        return new ParameterField(nameId, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParameterField)) {
            return false;
        }
        ParameterField parameterField = (ParameterField) other;
        return AbstractC6405j.m14274b(this.nameId, parameterField.nameId) && this.type == parameterField.type;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final ParameterType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.nameId.hashCode() * 31);
    }

    public String toString() {
        return "ParameterField(nameId=" + this.nameId + ", type=" + this.type + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.nameId);
        dest.writeString(this.type.name());
    }
}
