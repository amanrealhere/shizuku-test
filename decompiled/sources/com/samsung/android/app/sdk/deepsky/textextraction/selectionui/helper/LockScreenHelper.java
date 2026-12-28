package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p127eq.C4291c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/LockScreenHelper;", "", "<init>", "()V", "Landroid/app/KeyguardManager;", "keyguardManager", "", "isScreenLocked", "(Landroid/app/KeyguardManager;)Z", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "succeeded", "cancelled", "requestDismissKeyguard", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LockScreenHelper {
    public static final LockScreenHelper INSTANCE = new LockScreenHelper();

    private LockScreenHelper() {
    }

    private final boolean isScreenLocked(KeyguardManager keyguardManager) {
        return keyguardManager.isKeyguardLocked();
    }

    public static /* synthetic */ void requestDismissKeyguard$default(LockScreenHelper lockScreenHelper, Context context, Function0 function0, Function0 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function1 = new C4291c(9);
        }
        lockScreenHelper.requestDismissKeyguard(context, function0, function1);
    }

    public final void requestDismissKeyguard(Context context, final Function0 succeeded, final Function0 cancelled) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(succeeded, "succeeded");
        AbstractC6405j.m14278f(cancelled, "cancelled");
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (keyguardManager != null) {
            if (INSTANCE.isScreenLocked(keyguardManager)) {
                keyguardManager.requestDismissKeyguard((Activity) context, new KeyguardManager.KeyguardDismissCallback() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.LockScreenHelper$requestDismissKeyguard$2$1
                    @Override // android.app.KeyguardManager.KeyguardDismissCallback
                    public void onDismissCancelled() {
                        LibLogger.m5344i("LockScreenHelper", "Lockscreen dismiss cancelled");
                        cancelled.invoke();
                    }

                    @Override // android.app.KeyguardManager.KeyguardDismissCallback
                    public void onDismissSucceeded() {
                        LibLogger.m5344i("LockScreenHelper", "Lockscreen dismiss succeeded");
                        succeeded.invoke();
                    }
                });
            } else {
                succeeded.invoke();
            }
        }
    }
}
