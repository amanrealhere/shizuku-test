package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import androidx.annotation.Keep;
import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import org.json.JSONObject;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J!\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0010¢\u0006\u0002\u0010\u0011J\u0018\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0006\b\u0000\u0010\u000e\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0012J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ObjectParameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "jsonContents", "", "<init>", "(Ljava/lang/String;)V", "getJsonContents", "()Ljava/lang/String;", "getType", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "isValid", "", "toJsonString", "toObject", "T", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "()Ljava/lang/Object;", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ObjectParameter implements Parameter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String jsonContents;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ObjectParameter$Companion;", "", "value", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ObjectParameter;", "from", "(Ljava/lang/Object;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ObjectParameter;", "", "jsonString", "fromJson", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ObjectParameter;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final ObjectParameter from(Object value) {
            AbstractC6405j.m14278f(value, "value");
            if (value instanceof ObjectParameter) {
                return (ObjectParameter) value;
            }
            String json = GsonWrapper.INSTANCE.toJson(value);
            if (json != null) {
                return fromJson(json);
            }
            return null;
        }

        public final ObjectParameter fromJson(String jsonString) {
            AbstractC6405j.m14278f(jsonString, "jsonString");
            ObjectParameter objectParameter = new ObjectParameter(jsonString);
            if (objectParameter.isValid()) {
                return objectParameter;
            }
            return null;
        }
    }

    public ObjectParameter(String jsonContents) {
        AbstractC6405j.m14278f(jsonContents, "jsonContents");
        this.jsonContents = jsonContents;
    }

    public static /* synthetic */ ObjectParameter copy$default(ObjectParameter objectParameter, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = objectParameter.jsonContents;
        }
        return objectParameter.copy(str);
    }

    public static final ObjectParameter from(Object obj) {
        return INSTANCE.from(obj);
    }

    public static final ObjectParameter fromJson(String str) {
        return INSTANCE.fromJson(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getJsonContents() {
        return this.jsonContents;
    }

    public final ObjectParameter copy(String jsonContents) {
        AbstractC6405j.m14278f(jsonContents, "jsonContents");
        return new ObjectParameter(jsonContents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ObjectParameter) && AbstractC6405j.m14274b(this.jsonContents, ((ObjectParameter) other).jsonContents);
    }

    public final String getJsonContents() {
        return this.jsonContents;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public ParameterType getType() {
        return ParameterType.OBJECT;
    }

    public int hashCode() {
        return this.jsonContents.hashCode();
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public boolean isValid() {
        Object objM20541a;
        try {
            objM20541a = new JSONObject(this.jsonContents);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        return !(objM20541a instanceof C6864m);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public String toJsonString() {
        String json = GsonWrapper.INSTANCE.toJson(new RawParameter(ParameterType.OBJECT.getValue(), this.jsonContents));
        return json == null ? "" : json;
    }

    public final <T> T toObject(Class<T> clazz) {
        AbstractC6405j.m14278f(clazz, "clazz");
        if (isValid()) {
            return (T) GsonWrapper.INSTANCE.fromJson(this.jsonContents, (Class) clazz);
        }
        return null;
    }

    public String toString() {
        return AbstractC2932a.m8660a(new StringBuilder("ObjectParameter(jsonContents="), this.jsonContents, ')');
    }

    public final /* synthetic */ <T> T toObject() {
        AbstractC6405j.m14281i();
        throw null;
    }
}
