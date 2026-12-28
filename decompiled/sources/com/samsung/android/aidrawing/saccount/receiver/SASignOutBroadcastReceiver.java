package com.samsung.android.aidrawing.saccount.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/saccount/receiver/SASignOutBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SASignOutBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9412a;

    /* JADX INFO: renamed from: b */
    public final IntentFilter f9413b;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/aidrawing/saccount/receiver/SASignOutBroadcastReceiver$Companion;", "", "<init>", "()V", "SA_SIGN_OUT_COMPLETED_NEW", "", "SA_SIGN_IN_COMPLETED_NEW", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public SASignOutBroadcastReceiver() {
        Logger.f8663a.getClass();
        this.f9412a = Logger.Companion.m4849a("SASignOutBroadcastReceiver");
        this.f9413b = new IntentFilter();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        LoggerBase loggerBase = this.f9412a;
        loggerBase.m4853d("called OnReceive()", new Object[0]);
        if (intent != null) {
            String action = intent.getAction();
            loggerBase.m4853d(AbstractC2834b.m8492i("called OnReceive(), action = ", action), new Object[0]);
            if (context == null) {
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("ai_drawing", 0);
            if ("com.samsung.account.SAMSUNGACCOUNT_SIGNOUT_COMPLETED".equals(action)) {
                sharedPreferences.edit().putString("sa_access_token_refresh_time", "").apply();
                SAccountTokenManager.f9392a.getClass();
                SAccountTokenManager.m5007k();
                SAccountTokenManager.m5008l();
                sharedPreferences.edit().putBoolean("sa_is_child_account", false).apply();
                return;
            }
            if ("com.samsung.account.SAMSUNGACCOUNT_SIGNIN_COMPLETED".equals(action)) {
                SAccountTokenManager.f9392a.getClass();
                if (SAccountTokenManager.m5004h()) {
                    loggerBase.m4853d("Child SA account", new Object[0]);
                    sharedPreferences.edit().putBoolean("sa_is_child_account", true).apply();
                } else {
                    loggerBase.m4853d("Non-child SA account", new Object[0]);
                    sharedPreferences.edit().putBoolean("sa_is_child_account", false).apply();
                }
            }
        }
    }
}
