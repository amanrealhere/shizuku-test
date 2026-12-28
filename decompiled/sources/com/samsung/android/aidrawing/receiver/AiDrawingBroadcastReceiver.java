package com.samsung.android.aidrawing.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.UserHandle;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.knox.SemEnterpriseDeviceManager;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/receiver/AiDrawingBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9383a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/aidrawing/receiver/AiDrawingBroadcastReceiver$Companion;", "", "<init>", "()V", "ACTION_KNOX_RESTRICTIONS_CHANGED", "", "KNOX_CONTROL_AI_RESTRICTIONS", "DRAWING_ASSIST_CONTROL", "KNOX_CONTROL_GRAY_OUT", "KNOX_CONTROL_VALUE", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public AiDrawingBroadcastReceiver() {
        Logger.f8663a.getClass();
        this.f9383a = Logger.Companion.m4849a("AiDrawingBroadcastReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws IOException {
        Bundle applicationRestrictions;
        Bundle bundle;
        LoggerBase loggerBase = this.f9383a;
        if (intent == null || context == null) {
            loggerBase.m4853d("onReceive : intent is null", new Object[0]);
            return;
        }
        loggerBase.m4853d("onReceive", new Object[0]);
        if ("com.samsung.android.drawing.START_AIDRAWING_BATCH_TEST".equals(intent.getAction())) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.samsung.android.app.smartcapture");
            intent2.addCategory("android.intent.category.DEFAULT");
            intent2.setAction("com.samsung.android.drawing.START_DRAWING_PANEL");
            intent2.setFlags(402657280);
            intent2.putExtra("StartAutoBatchTest", true);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                applicationContext.startActivity(intent2);
            }
        }
        AiDrawingSettingsProvider aiDrawingSettingsProvider = new AiDrawingSettingsProvider(context);
        SharedPreferences prefs = aiDrawingSettingsProvider.f9482c;
        AbstractC6405j.m14277e(prefs, "prefs");
        SharedPreferences.Editor editorEdit = prefs.edit();
        editorEdit.putBoolean("PREF_KEY_GRAY_OUT_DRAWING_ASSIST_BY_KNOX", false);
        editorEdit.commit();
        if ("com.samsung.android.knox.intent.action.KNOX_RESTRICTIONS_CHANGED_INTERNAL".equals(intent.getAction())) {
            loggerBase.m4853d("ACTION_KNOX_RESTRICTIONS_CHANGED", new Object[0]);
            SemEnterpriseDeviceManager semEnterpriseDeviceManager = SemEnterpriseDeviceManager.getInstance(context);
            if (semEnterpriseDeviceManager == null || (applicationRestrictions = semEnterpriseDeviceManager.getApplicationRestrictions("com.samsung.android.knox.galaxyai", UserHandle.semGetMyUserId())) == null || applicationRestrictions.isEmpty()) {
                applicationRestrictions = null;
            } else {
                loggerBase.m4854f("getApplicationRestrictions : restrictionBundle != null && !restrictionBundle.isEmpty", new Object[0]);
            }
            if (applicationRestrictions == null || (bundle = applicationRestrictions.getBundle("key_air_command")) == null) {
                return;
            }
            boolean z9 = bundle.getBoolean("grayout");
            AbstractC6405j.m14277e(prefs, "prefs");
            SharedPreferences.Editor editorEdit2 = prefs.edit();
            editorEdit2.putBoolean("PREF_KEY_GRAY_OUT_DRAWING_ASSIST_BY_KNOX", z9);
            editorEdit2.commit();
            String string = bundle.getString("value");
            if (string != null) {
                aiDrawingSettingsProvider.m5038d(string.equals("1"));
            }
        }
    }
}
