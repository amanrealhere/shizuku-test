package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import androidx.annotation.Keep;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/EnumerationParameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "value", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/EnumerationParameter$Enum;", "<init>", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/type/EnumerationParameter$Enum;)V", "getValue", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/type/EnumerationParameter$Enum;", "getType", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "isValid", "", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Enum", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class EnumerationParameter implements Parameter {
    private final Enum value;

    @Keep
    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/EnumerationParameter$Enum;", "", "identifier", "", "<init>", "(Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "isValid", "", "component1", "copy", "equals", "other", "hashCode", "", "toString", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Enum {
        private final String identifier;

        public Enum(String identifier) {
            AbstractC6405j.m14278f(identifier, "identifier");
            this.identifier = identifier;
        }

        public static /* synthetic */ Enum copy$default(Enum r1, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = r1.identifier;
            }
            return r1.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        public final Enum copy(String identifier) {
            AbstractC6405j.m14278f(identifier, "identifier");
            return new Enum(identifier);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Enum) && AbstractC6405j.m14274b(this.identifier, ((Enum) other).identifier);
        }

        public final String getIdentifier() {
            return this.identifier;
        }

        public int hashCode() {
            return this.identifier.hashCode();
        }

        public final boolean isValid() {
            return this.identifier.length() > 0;
        }

        public String toString() {
            return AbstractC2932a.m8660a(new StringBuilder("Enum(identifier="), this.identifier, ')');
        }
    }

    public EnumerationParameter(Enum value) {
        AbstractC6405j.m14278f(value, "value");
        this.value = value;
    }

    public static /* synthetic */ EnumerationParameter copy$default(EnumerationParameter enumerationParameter, Enum r1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            r1 = enumerationParameter.value;
        }
        return enumerationParameter.copy(r1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Enum getValue() {
        return this.value;
    }

    public final EnumerationParameter copy(Enum value) {
        AbstractC6405j.m14278f(value, "value");
        return new EnumerationParameter(value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EnumerationParameter) && AbstractC6405j.m14274b(this.value, ((EnumerationParameter) other).value);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public ParameterType getType() {
        return ParameterType.ENUM;
    }

    public final Enum getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public boolean isValid() {
        return this.value.isValid();
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public String toJsonString() {
        return Parameter.DefaultImpls.toJsonString(this);
    }

    public String toString() {
        return "EnumerationParameter(value=" + this.value + ')';
    }
}
