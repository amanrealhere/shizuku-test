package com.samsung.android.sdk.scs.base.connection;

import android.content.Context;
import android.os.Process;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextConstants;

/* JADX INFO: loaded from: classes2.dex */
public final class GatewaySessionSupport {
    private static final String GATEWAY_SESSION_CLASS = "android.app.ondeviceintelligence.GatewaySession";
    private static final String PERMISSION_USE_ON_DEVICE_INTELLIGENCE = "android.permission.USE_ON_DEVICE_INTELLIGENCE";
    private static final String TAG = "ScsApi@GatewaySessionSupport";
    private static volatile Boolean sGatewayApiAvailable;

    private GatewaySessionSupport() {
    }

    private static boolean isGatewayApiAvailable() {
        Boolean bool = sGatewayApiAvailable;
        if (bool == null) {
            try {
                Class.forName(GATEWAY_SESSION_CLASS);
                bool = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                bool = Boolean.FALSE;
            }
            sGatewayApiAvailable = bool;
        }
        return bool.booleanValue();
    }

    public static boolean isGatewaySessionAllowed(Context context) {
        if (context == null) {
            Log.m9291e(TAG, "isGatewaySessionAllowed(). context is null");
            return false;
        }
        if (!isGatewayApiAvailable()) {
            Log.m9291e(TAG, "gateway session unavailable: platform has no android.app.ondeviceintelligence.GatewaySession");
            return false;
        }
        if (context.checkSelfPermission(PERMISSION_USE_ON_DEVICE_INTELLIGENCE) == 0) {
            return true;
        }
        Log.m9291e(TAG, "gateway session unavailable: caller lacks android.permission.USE_ON_DEVICE_INTELLIGENCE");
        return false;
    }

    public static boolean isPrivateComputeCoreUid(int i11) {
        int i12 = i11 % TextConstants.MAX_INPUT_LENGTH;
        return i12 >= 30000 && i12 <= 39999;
    }

    public static boolean shouldUseGatewaySession(boolean z9) {
        return z9 && isPrivateComputeCoreUid(Process.myUid());
    }
}
