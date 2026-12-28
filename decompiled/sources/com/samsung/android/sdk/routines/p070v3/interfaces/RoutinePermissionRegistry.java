package com.samsung.android.sdk.routines.p070v3.interfaces;

/* JADX INFO: loaded from: classes2.dex */
public interface RoutinePermissionRegistry {
    RequiredPermissions findRequiredPermissionsByActionTag(String tag);

    RequiredPermissions findRequiredPermissionsByConditionTag(String tag);
}
