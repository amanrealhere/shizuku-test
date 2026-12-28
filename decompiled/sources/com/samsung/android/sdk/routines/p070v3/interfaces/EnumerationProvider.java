package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.parameter.enumeration.AvailableEnumeration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/EnumerationProvider;", "", "getAvailableEnumeration", "Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration;", "context", "Landroid/content/Context;", "tag", "", "parameterKey", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface EnumerationProvider {
    AvailableEnumeration getAvailableEnumeration(Context context, String tag, String parameterKey);
}
