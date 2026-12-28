package com.samsung.android.app.smartcapture.baseutil.analytics;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class SamsungAnalyticsUtils {

    /* JADX INFO: renamed from: a */
    public static final HashMap f12841a = new HashMap() { // from class: com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils.1
        {
            put(CapsuleActionType.TRANSLATE, "Translate");
            put(CapsuleActionType.ADD_TO_NOTE, "Add to note");
            put(CapsuleActionType.COPY_ALL, "Copy all");
            put(CapsuleActionType.WALLET_COUPON, "Add to Samsung Wallet (Coupons)");
            put(CapsuleActionType.WALLET_BOARDING_PASS, "Add to Samsung Wallet (Boarding pass)");
            put(CapsuleActionType.WALLET_MEMBERSHIP, "Add to Samsung Wallet (Membership)");
            put(CapsuleActionType.ENTITY_WEBSITE, "Website");
            put(CapsuleActionType.ENTITY_CALL, "Call");
            put(CapsuleActionType.ENTITY_EMAIL, "Email");
            put(CapsuleActionType.ENTITY_ADD_EVENT, "Add event");
            put(CapsuleActionType.ENTITY_CONVERT_UNIT, "Convert");
            put(CapsuleActionType.ENTITY_MAP, "Map");
        }
    };

    /* JADX INFO: renamed from: a */
    public static String m6194a(Context context, int i11) {
        if (context.getResources().getConfiguration().semDisplayDeviceType == 5) {
            i11 += 10;
        }
        return String.valueOf(i11);
    }
}
