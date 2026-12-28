package com.samsung.android.app.smartcapture.aiassist.util;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p127eq.C4291c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/LockScreenHelper;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LockScreenHelper {

    /* JADX INFO: renamed from: a */
    public static final LockScreenHelper f12442a = new LockScreenHelper();

    private LockScreenHelper() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6095a(LockScreenHelper lockScreenHelper, Context context, final Function0 function0) {
        final C4291c c4291c = new C4291c(4);
        lockScreenHelper.getClass();
        AbstractC6405j.m14278f(context, "context");
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (keyguardManager != null) {
            f12442a.getClass();
            if (keyguardManager.isKeyguardLocked()) {
                keyguardManager.requestDismissKeyguard((Activity) context, new KeyguardManager.KeyguardDismissCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.util.LockScreenHelper$requestDismissKeyguard$2$1
                    @Override // android.app.KeyguardManager.KeyguardDismissCallback
                    public final void onDismissCancelled() {
                        c4291c.invoke();
                    }

                    @Override // android.app.KeyguardManager.KeyguardDismissCallback
                    public final void onDismissSucceeded() {
                        function0.invoke();
                    }
                });
            } else {
                function0.invoke();
            }
        }
    }
}
