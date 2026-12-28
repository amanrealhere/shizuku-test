package com.samsung.android.app.smartcapture.baseutil.user;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import java.lang.reflect.Proxy;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public abstract class UserSwitchUtils {
    /* JADX INFO: renamed from: a */
    public static void m6714a(Object obj) {
        Log.m6504d("UserSwitchUtils", "registerUserSwitchObserver");
        try {
            ReflectionUtils.m6593b(ReflectionUtils.m6593b(null, "android.app.ActivityManagerNative", "getDefault", new Object[0]), null, "registerUserSwitchObserver", obj, "UserSwitchUtils");
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "registerUserSwitchObserver: e = ", "UserSwitchUtils");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6715b(Object obj) {
        Log.m6504d("UserSwitchUtils", "unregisterUserSwitchObserver");
        if (obj == null) {
            return;
        }
        int i11 = UserSwitchObserver.f13444i;
        Object invocationHandler = Proxy.isProxyClass(obj.getClass()) ? Proxy.getInvocationHandler(obj) : obj;
        if (invocationHandler instanceof UserSwitchObserver) {
            UserSwitchObserver userSwitchObserver = (UserSwitchObserver) invocationHandler;
            synchronized (userSwitchObserver) {
                userSwitchObserver.f13445g = null;
                userSwitchObserver.f13446h.removeCallbacksAndMessages(null);
            }
        }
        try {
            ReflectionUtils.m6593b(ReflectionUtils.m6593b(null, "android.app.ActivityManagerNative", "getDefault", new Object[0]), null, "unregisterUserSwitchObserver", obj);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "unregisterUserSwitchObserver: e = ", "UserSwitchUtils");
        }
    }
}
