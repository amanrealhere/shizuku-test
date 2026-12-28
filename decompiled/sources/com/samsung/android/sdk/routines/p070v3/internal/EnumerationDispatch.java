package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.data.parameter.enumeration.AvailableEnumeration;
import com.samsung.android.sdk.routines.p070v3.interfaces.EnumerationProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/EnumerationDispatch;", "", "Landroid/content/Context;", "context", "handler", "", "tag", "Landroid/os/Bundle;", "extras", "getAvailableEnumerations", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class EnumerationDispatch {
    public static final EnumerationDispatch INSTANCE = new EnumerationDispatch();

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bundle getAvailableEnumerations(Context context, Object handler, String tag, Bundle extras) {
        Map linkedHashMap;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(handler, "handler");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(extras, "extras");
        Iterable stringArrayList = extras.getStringArrayList(ExtraKey.PARAMETER_KEYS.getValue());
        if (stringArrayList == null) {
            stringArrayList = C7339v.f30921a;
        }
        if (handler instanceof EnumerationProvider) {
            int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(stringArrayList, 10));
            if (iM15647a < 16) {
                iM15647a = 16;
            }
            linkedHashMap = new LinkedHashMap(iM15647a);
            for (Object obj : stringArrayList) {
                String str = (String) obj;
                AbstractC6405j.m14275c(str);
                linkedHashMap.put(obj, ((EnumerationProvider) handler).getAvailableEnumeration(context, tag, str));
            }
        } else {
            Log.m8644e("EnumerationDispatch", "getAvailableEnumerations: handler does not implement EnumerationProvider. tag=" + tag + ", parameterKeys=" + stringArrayList + ", handler=" + handler.getClass().getName());
            linkedHashMap = C7340w.f30922a;
        }
        Bundle bundle = new Bundle();
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AvailableEnumeration) it.next()).resolveResourceReferences$routine_plugin_sdk_4_0_27_release(context);
        }
        bundle.putString(ExtraKey.AVAILABLE_ENUMERATIONS.getValue(), AvailableEnumeration.INSTANCE.mapToJsonString(linkedHashMap));
        return bundle;
    }
}
