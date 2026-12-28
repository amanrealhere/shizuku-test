package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import androidx.annotation.Keep;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12634sf;
import p610zc.C13113q;
import p610zc.C13115s;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/RawParameter;", "", "type", "", "jsonContents", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getJsonContents", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class RawParameter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String jsonContents;
    private final String type;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/RawParameter$Companion;", "", "", "jsonString", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/RawParameter;", "fromJsonString$routine_plugin_sdk_4_0_27_release", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/RawParameter;", "fromJsonString", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final RawParameter fromJsonString$routine_plugin_sdk_4_0_27_release(String jsonString) {
            Object objM20541a;
            AbstractC6405j.m14278f(jsonString, "jsonString");
            try {
                objM20541a = AbstractC12634sf.m22163c(jsonString).m3825q();
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            String strMo3828t = null;
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            C13113q c13113q = (C13113q) objM20541a;
            if (c13113q != null) {
                JsonElement jsonElementM22587A = c13113q.m22587A("type");
                if (jsonElementM22587A != null) {
                    if (!(jsonElementM22587A instanceof C13115s)) {
                        jsonElementM22587A = null;
                    }
                    if (jsonElementM22587A != null) {
                        strMo3828t = jsonElementM22587A.mo3828t();
                    }
                }
                JsonElement jsonElementM22587A2 = c13113q.m22587A("jsonContents");
                if (strMo3828t != null && jsonElementM22587A2 != null && !(jsonElementM22587A2 instanceof C13115s)) {
                    return new RawParameter(strMo3828t, jsonElementM22587A2.toString());
                }
            }
            return (RawParameter) GsonWrapper.INSTANCE.fromJson(jsonString, RawParameter.class);
        }
    }

    public RawParameter(String str, String str2) {
        this.type = str;
        this.jsonContents = str2;
    }

    public static /* synthetic */ RawParameter copy$default(RawParameter rawParameter, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = rawParameter.type;
        }
        if ((i11 & 2) != 0) {
            str2 = rawParameter.jsonContents;
        }
        return rawParameter.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJsonContents() {
        return this.jsonContents;
    }

    public final RawParameter copy(String type, String jsonContents) {
        return new RawParameter(type, jsonContents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawParameter)) {
            return false;
        }
        RawParameter rawParameter = (RawParameter) other;
        return AbstractC6405j.m14274b(this.type, rawParameter.type) && AbstractC6405j.m14274b(this.jsonContents, rawParameter.jsonContents);
    }

    public final String getJsonContents() {
        return this.jsonContents;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.jsonContents;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RawParameter(type=");
        sb2.append(this.type);
        sb2.append(", jsonContents=");
        return AbstractC2932a.m8660a(sb2, this.jsonContents, ')');
    }
}
