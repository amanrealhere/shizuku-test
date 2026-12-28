package com.samsung.android.sdk.routines.p070v3.data.parameter;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, m14256d2 = {"isValid", "", "", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 2, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ParameterExtKt {
    public static final boolean isValid(List<? extends Parameter> list) {
        AbstractC6405j.m14278f(list, "<this>");
        if (list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((Parameter) it.next()).isValid()) {
                return false;
            }
        }
        return true;
    }
}
