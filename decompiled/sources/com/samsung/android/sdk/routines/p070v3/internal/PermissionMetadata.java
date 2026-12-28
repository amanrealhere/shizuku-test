package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.interfaces.RequiredPermissions;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutinePermissionRegistry;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class PermissionMetadata {
    /* JADX INFO: renamed from: a */
    public static Set m8648a(Context context, String str, boolean z9) {
        String str2 = context.getPackageName() + ".routines.generated.GeneratedRoutinePermissionRegistry";
        try {
            try {
                RoutinePermissionRegistry routinePermissionRegistry = (RoutinePermissionRegistry) Class.forName(str2, false, context.getClassLoader()).getDeclaredConstructor(null).newInstance(null);
                RequiredPermissions requiredPermissionsFindRequiredPermissionsByConditionTag = z9 ? routinePermissionRegistry.findRequiredPermissionsByConditionTag(str) : routinePermissionRegistry.findRequiredPermissionsByActionTag(str);
                return requiredPermissionsFindRequiredPermissionsByConditionTag == null ? Collections.EMPTY_SET : requiredPermissionsFindRequiredPermissionsByConditionTag.getExecutionPermissions();
            } catch (ReflectiveOperationException e2) {
                throw new IllegalStateException(AbstractC2834b.m8492i("Cannot read permission metadata: ", str2), e2);
            }
        } catch (ClassNotFoundException unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static Set<String> getConditionExecutionPermissions(Context context, String tag) {
        return m8648a(context, tag, true);
    }

    public static Set<String> getExecutionPermissions(Context context, String tag) {
        return m8648a(context, tag, false);
    }
}
