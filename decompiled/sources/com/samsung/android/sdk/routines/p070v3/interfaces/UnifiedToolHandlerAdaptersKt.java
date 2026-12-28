package com.samsung.android.sdk.routines.p070v3.interfaces;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m14256d2 = {"registerUnifiedToolHandler", "", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineSdk;", "tags", "Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolTags;", "handler", "Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolHandler;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 2, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class UnifiedToolHandlerAdaptersKt {
    public static final void registerUnifiedToolHandler(RoutineSdk routineSdk, UnifiedToolTags tags, UnifiedToolHandler handler) {
        AbstractC6405j.m14278f(routineSdk, "<this>");
        AbstractC6405j.m14278f(tags, "tags");
        AbstractC6405j.m14278f(handler, "handler");
        UnifiedToolActionAdapter unifiedToolActionAdapter = new UnifiedToolActionAdapter(handler, tags);
        String get = tags.getGet();
        if (get != null) {
            routineSdk.setActionHandler(get, unifiedToolActionAdapter);
        }
        String set = tags.getSet();
        if (set != null) {
            routineSdk.setActionHandler(set, unifiedToolActionAdapter);
        }
        String navigate = tags.getNavigate();
        if (navigate != null) {
            routineSdk.setActionHandler(navigate, unifiedToolActionAdapter);
        }
        String notify = tags.getNotify();
        if (notify != null) {
            routineSdk.setConditionHandler(notify, new UnifiedToolConditionAdapter(handler, notify, routineSdk));
        }
    }
}
