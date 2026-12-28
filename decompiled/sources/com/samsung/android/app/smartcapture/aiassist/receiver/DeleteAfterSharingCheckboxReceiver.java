package com.samsung.android.app.smartcapture.aiassist.receiver;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.DeleteAfterSharingCheckHandler;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapCropper;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0157t;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/receiver/DeleteAfterSharingCheckboxReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeleteAfterSharingCheckboxReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f12151a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/receiver/DeleteAfterSharingCheckboxReceiver$Companion;", "", "<init>", "()V", "TAG", "", "MY_COLLECTION_PACKAGE_NAME", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public DeleteAfterSharingCheckboxReceiver() {
        Logger.f13199a.getClass();
        this.f12151a = Logger.Companion.m6513b("DeleteAfterSharingCheckboxReceiver");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z9;
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity;
        String string;
        if (intent == null || !"com.android.intentresolver.action.DELETE_AFTER_SHARING".equals(intent.getAction())) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("checked_value", false);
        boolean booleanExtra2 = intent.getBooleanExtra("share_text_only", false);
        LoggerBase loggerBase = this.f12151a;
        loggerBase.m6514d("isChecked = " + booleanExtra + " , isTextOnly = " + booleanExtra2, new Object[0]);
        ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT", ComponentName.class);
        String packageName = componentName != null ? componentName.getPackageName() : null;
        Log.m6504d("SmartSelectDeleteAfterSharingReceiver", "onReceive() : " + booleanExtra + " : " + packageName);
        if (intent.getExtras() == null) {
            Log.m6502b("SmartSelectDeleteAfterSharingReceiver", "bundle is null");
            return;
        }
        if (!booleanExtra2 && !"com.samsung.android.app.memory".equals(packageName)) {
            loggerBase.m6514d("Capture shares bitmap on selection mode.", new Object[0]);
            if (!booleanExtra) {
                z9 = true;
            }
            new DeleteAfterSharingCheckHandler(context).m6183a(booleanExtra);
            AiAssistSmartSelectActivity.f10317q4.getClass();
            aiAssistSmartSelectActivity = AiAssistSmartSelectActivity.f10318r4;
            if (aiAssistSmartSelectActivity != null) {
                if (z9) {
                    AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, false, null, false, 6);
                    return;
                }
                CommonUtil commonUtil = CommonUtil.f12429a;
                Bitmap bitmapM5601S = aiAssistSmartSelectActivity.m5601S();
                CropBoundaryHolder cropBoundaryHolder = aiAssistSmartSelectActivity.f10329F2;
                commonUtil.getClass();
                AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
                CommonUtil.m6086g(commonUtil, aiAssistSmartSelectActivity, BitmapCropper.m6440a(bitmapM5601S, cropBoundaryHolder.f11652a), new C0157t(aiAssistSmartSelectActivity, 1));
                string = aiAssistSmartSelectActivity.getResources().getString(R.string.save_in_gallery_noti_ticker);
                if (string == null) {
                    string = "";
                }
                AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, true, string, false, 4);
            }
        }
        loggerBase.m6514d("Capture shares text or shares to My Collection app.", new Object[0]);
        z9 = false;
        new DeleteAfterSharingCheckHandler(context).m6183a(booleanExtra);
        AiAssistSmartSelectActivity.f10317q4.getClass();
        aiAssistSmartSelectActivity = AiAssistSmartSelectActivity.f10318r4;
        if (aiAssistSmartSelectActivity != null) {
            if (z9) {
                AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, false, null, false, 6);
                return;
            }
            CommonUtil commonUtil2 = CommonUtil.f12429a;
            Bitmap bitmapM5601S2 = aiAssistSmartSelectActivity.m5601S();
            CropBoundaryHolder cropBoundaryHolder2 = aiAssistSmartSelectActivity.f10329F2;
            commonUtil2.getClass();
            AbstractC6405j.m14278f(cropBoundaryHolder2, "cropBoundaryHolder");
            CommonUtil.m6086g(commonUtil2, aiAssistSmartSelectActivity, BitmapCropper.m6440a(bitmapM5601S2, cropBoundaryHolder2.f11652a), new C0157t(aiAssistSmartSelectActivity, 1));
            string = aiAssistSmartSelectActivity.getResources().getString(R.string.save_in_gallery_noti_ticker);
            if (string == null) {
                string = "";
            }
            AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, true, string, false, 4);
        }
    }
}
