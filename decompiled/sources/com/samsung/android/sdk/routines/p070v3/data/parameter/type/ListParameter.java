package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ListParameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "parameters", "", "getParameters", "()Ljava/util/List;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface ListParameter extends Parameter {

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static String toJsonString(ListParameter listParameter) {
            return Parameter.DefaultImpls.toJsonString(listParameter);
        }
    }

    List<Parameter> getParameters();
}
