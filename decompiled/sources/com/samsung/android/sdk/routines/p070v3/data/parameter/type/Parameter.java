package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "", "getType", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "isValid", "", "toJsonString", "", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface Parameter {

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static String toJsonString(Parameter parameter) {
            String value = parameter.getType().getValue();
            GsonWrapper gsonWrapper = GsonWrapper.INSTANCE;
            String json = gsonWrapper.toJson(parameter);
            if (json == null) {
                json = "";
            }
            String json2 = gsonWrapper.toJson(new RawParameter(value, json));
            return json2 == null ? "" : json2;
        }
    }

    ParameterType getType();

    boolean isValid();

    String toJsonString();
}
