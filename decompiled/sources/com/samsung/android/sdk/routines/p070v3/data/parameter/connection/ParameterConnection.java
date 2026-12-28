package com.samsung.android.sdk.routines.p070v3.data.parameter.connection;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.routines.p070v3.data.parameter.ParameterFactory;
import com.samsung.android.sdk.routines.p070v3.data.parameter.ParameterField;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter;
import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2933b;
import gd.C5130a;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.C7340w;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 42\u00020\u0001:\u00014B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0000J\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0019J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÂ\u0003JI\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010*\u001a\u00020+J\u0013\u0010,\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020+HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\u0016\u00100\u001a\u00020!2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u00065"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/connection/ParameterConnection;", "Landroid/os/Parcelable;", "instanceUuid", "", "parameterKey", "", ScpmApiContract.Key.PACKAGE_NAME, "tag", "selectedField", "Lcom/samsung/android/sdk/routines/v3/data/parameter/ParameterField;", "_injectedValue", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/data/parameter/ParameterField;Ljava/lang/String;)V", "getInstanceUuid", "()J", "getParameterKey", "()Ljava/lang/String;", "getPackageName", "getTag", "getSelectedField", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/ParameterField;", "setSelectedField", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/ParameterField;)V", "toJsonString", "injectedParameter", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "getInjectedParameter", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "isSameItemWith", "", "other", "isValid", "inject", "", "parameter", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ParameterConnection implements Parcelable {
    private static final String TAG = "ParameterConnection";
    private String _injectedValue;
    private final long instanceUuid;
    private final String packageName;
    private final String parameterKey;
    private ParameterField selectedField;
    private final String tag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ParameterConnection> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/connection/ParameterConnection$Companion;", "", "", "jsonString", "Lcom/samsung/android/sdk/routines/v3/data/parameter/connection/ParameterConnection;", "fromJsonString", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/connection/ParameterConnection;", "", "getMapFromJsonString", "(Ljava/lang/String;)Ljava/util/Map;", "TAG", "Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        public final ParameterConnection fromJsonString(String jsonString) {
            Object objM20541a;
            AbstractC6405j.m14278f(jsonString, "jsonString");
            try {
                ParameterConnection parameterConnection = (ParameterConnection) GsonWrapper.INSTANCE.fromJson(jsonString, ParameterConnection.class);
                if (parameterConnection != null) {
                    boolean zIsValid = parameterConnection.isValid();
                    objM20541a = parameterConnection;
                    if (!zIsValid) {
                        objM20541a = null;
                    }
                } else {
                    objM20541a = null;
                }
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            return (ParameterConnection) (objM20541a instanceof C6864m ? null : objM20541a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [lu.m] */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.util.LinkedHashMap, java.util.Map] */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v6 */
        public final Map<String, ParameterConnection> getMapFromJsonString(String jsonString) {
            ?? M20541a;
            AbstractC6405j.m14278f(jsonString, "jsonString");
            try {
                GsonWrapper gsonWrapper = GsonWrapper.INSTANCE;
                Type type = new C5130a<Map<String, ? extends ParameterConnection>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.connection.ParameterConnection$Companion$getMapFromJsonString$1$1
                }.getType();
                AbstractC6405j.m14277e(type, "getType(...)");
                Map map = (Map) gsonWrapper.fromJson(jsonString, type);
                if (map != null) {
                    M20541a = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (((ParameterConnection) entry.getValue()).isValid()) {
                            M20541a.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else {
                    M20541a = 0;
                }
            } catch (Throwable th2) {
                M20541a = AbstractC11267qe.m20541a(th2);
            }
            Map<String, ParameterConnection> map2 = (Map) (M20541a instanceof C6864m ? 0 : M20541a);
            return map2 == null ? C7340w.f30922a : map2;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ParameterConnection> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParameterConnection createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new ParameterConnection(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : ParameterField.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParameterConnection[] newArray(int i11) {
            return new ParameterConnection[i11];
        }
    }

    public ParameterConnection(long j11, String parameterKey, String packageName, String tag, ParameterField parameterField, String str) {
        AbstractC6405j.m14278f(parameterKey, "parameterKey");
        AbstractC6405j.m14278f(packageName, "packageName");
        AbstractC6405j.m14278f(tag, "tag");
        this.instanceUuid = j11;
        this.parameterKey = parameterKey;
        this.packageName = packageName;
        this.tag = tag;
        this.selectedField = parameterField;
        this._injectedValue = str;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final String get_injectedValue() {
        return this._injectedValue;
    }

    public static /* synthetic */ ParameterConnection copy$default(ParameterConnection parameterConnection, long j11, String str, String str2, String str3, ParameterField parameterField, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = parameterConnection.instanceUuid;
        }
        long j12 = j11;
        if ((i11 & 2) != 0) {
            str = parameterConnection.parameterKey;
        }
        String str5 = str;
        if ((i11 & 4) != 0) {
            str2 = parameterConnection.packageName;
        }
        String str6 = str2;
        if ((i11 & 8) != 0) {
            str3 = parameterConnection.tag;
        }
        String str7 = str3;
        if ((i11 & 16) != 0) {
            parameterField = parameterConnection.selectedField;
        }
        ParameterField parameterField2 = parameterField;
        if ((i11 & 32) != 0) {
            str4 = parameterConnection._injectedValue;
        }
        return parameterConnection.copy(j12, str5, str6, str7, parameterField2, str4);
    }

    public static final ParameterConnection fromJsonString(String str) {
        return INSTANCE.fromJsonString(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInstanceUuid() {
        return this.instanceUuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParameterKey() {
        return this.parameterKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ParameterField getSelectedField() {
        return this.selectedField;
    }

    public final ParameterConnection copy(long instanceUuid, String parameterKey, String packageName, String tag, ParameterField selectedField, String _injectedValue) {
        AbstractC6405j.m14278f(parameterKey, "parameterKey");
        AbstractC6405j.m14278f(packageName, "packageName");
        AbstractC6405j.m14278f(tag, "tag");
        return new ParameterConnection(instanceUuid, parameterKey, packageName, tag, selectedField, _injectedValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParameterConnection)) {
            return false;
        }
        ParameterConnection parameterConnection = (ParameterConnection) other;
        return this.instanceUuid == parameterConnection.instanceUuid && AbstractC6405j.m14274b(this.parameterKey, parameterConnection.parameterKey) && AbstractC6405j.m14274b(this.packageName, parameterConnection.packageName) && AbstractC6405j.m14274b(this.tag, parameterConnection.tag) && AbstractC6405j.m14274b(this.selectedField, parameterConnection.selectedField) && AbstractC6405j.m14274b(this._injectedValue, parameterConnection._injectedValue);
    }

    public final Parameter getInjectedParameter() {
        String str = this._injectedValue;
        if (str != null) {
            return ParameterFactory.fromJsonString(str);
        }
        return null;
    }

    public final long getInstanceUuid() {
        return this.instanceUuid;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getParameterKey() {
        return this.parameterKey;
    }

    public final ParameterField getSelectedField() {
        return this.selectedField;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iM8661a = AbstractC2933b.m8661a(this.tag, AbstractC2933b.m8661a(this.packageName, AbstractC2933b.m8661a(this.parameterKey, Long.hashCode(this.instanceUuid) * 31, 31), 31), 31);
        ParameterField parameterField = this.selectedField;
        int iHashCode = (iM8661a + (parameterField == null ? 0 : parameterField.hashCode())) * 31;
        String str = this._injectedValue;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void inject(Parameter parameter) {
        AbstractC6405j.m14278f(parameter, "parameter");
        this._injectedValue = parameter.toJsonString();
    }

    public final boolean isSameItemWith(ParameterConnection other) {
        AbstractC6405j.m14278f(other, "other");
        return AbstractC6405j.m14274b(this.tag, other.tag) && AbstractC6405j.m14274b(this.packageName, other.packageName) && AbstractC6405j.m14274b(this.parameterKey, other.parameterKey);
    }

    public final boolean isValid() {
        String str;
        String str2;
        String str3 = this.parameterKey;
        return (str3 == null || str3.length() == 0 || (str = this.packageName) == null || str.length() == 0 || (str2 = this.tag) == null || str2.length() == 0) ? false : true;
    }

    public final void setSelectedField(ParameterField parameterField) {
        this.selectedField = parameterField;
    }

    public final String toJsonString() {
        String json = GsonWrapper.INSTANCE.toJson(this);
        return json == null ? "" : json;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ParameterConnection(instanceUuid=");
        sb2.append(this.instanceUuid);
        sb2.append(", parameterKey=");
        sb2.append(this.parameterKey);
        sb2.append(", packageName=");
        sb2.append(this.packageName);
        sb2.append(", tag=");
        sb2.append(this.tag);
        sb2.append(", selectedField=");
        sb2.append(this.selectedField);
        sb2.append(", _injectedValue=");
        return AbstractC2932a.m8660a(sb2, this._injectedValue, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeLong(this.instanceUuid);
        dest.writeString(this.parameterKey);
        dest.writeString(this.packageName);
        dest.writeString(this.tag);
        ParameterField parameterField = this.selectedField;
        if (parameterField == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            parameterField.writeToParcel(dest, flags);
        }
        dest.writeString(this._injectedValue);
    }

    public /* synthetic */ ParameterConnection(long j11, String str, String str2, String str3, ParameterField parameterField, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, str, str2, str3, (i11 & 16) != 0 ? null : parameterField, (i11 & 32) != 0 ? null : str4);
    }
}
