package com.samsung.android.lvmmanager.utils;

import ac.AbstractC0220f;
import ac.C0216b;
import android.content.Context;
import android.util.Log;
import com.google.common.util.concurrent.EnumC1736k;
import java.io.IOException;
import java.io.InputStream;
import p580yb.AbstractC12787o;
import p580yb.AbstractC12798z;

/* JADX INFO: loaded from: classes.dex */
public class GetKey {
    private static final String TAG = "GetKey";

    public static String getToken(Context context) {
        String str = null;
        try {
            InputStream inputStreamOpen = context.getAssets().open("service-account-key.json");
            try {
                AbstractC12787o abstractC12787oM22290l = AbstractC12787o.m22290l(inputStreamOpen);
                C0216b c0216b = AbstractC0220f.f671b;
                AbstractC12787o abstractC12787oMo22276k = abstractC12787oM22290l.mo22276k(AbstractC0220f.m521r((Object[]) new String[]{"https://www.googleapis.com/auth/cloud-platform"}.clone()));
                AbstractC12798z.m22295i(abstractC12787oMo22276k.m22296c(EnumC1736k.INSTANCE));
                str = abstractC12787oMo22276k.m22297d().f47197a;
                Log.i(TAG, "ac tk " + str);
                inputStreamOpen.close();
                return str;
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return str;
        }
    }
}
