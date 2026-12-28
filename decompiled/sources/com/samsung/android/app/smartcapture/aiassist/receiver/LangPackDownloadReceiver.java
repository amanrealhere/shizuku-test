package com.samsung.android.app.smartcapture.aiassist.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateLayoutManager;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/receiver/LangPackDownloadReceiver;", "Landroid/content/BroadcastReceiver;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LangPackDownloadReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final TextExtractionViewModel f12152a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f12153b;

    public LangPackDownloadReceiver(TextExtractionViewModel textExtractionViewModel) {
        this.f12152a = textExtractionViewModel;
        Logger.f13199a.getClass();
        this.f12153b = Logger.Companion.m6513b("LangPackDownloadReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(intent, "intent");
        this.f12153b.mo6511c(AbstractC2834b.m8492i("BroadcastReceiver onReceive() : action : ", intent.getAction()), new Object[0]);
        TextExtractionViewModel textExtractionViewModel = this.f12152a;
        if (textExtractionViewModel != null) {
            textExtractionViewModel.f11885d.m6514d("requestRefreshLanguageSelectDialogList called", new Object[0]);
            TranslateLayoutManager translateLayoutManager = textExtractionViewModel.f11893m2;
            if (translateLayoutManager != null) {
                translateLayoutManager.f12270c.m6514d("requestRefreshDialogs called", new Object[0]);
                int i11 = TranslateLayoutManager.WhenMappings.f12293b[translateLayoutManager.f12286s.ordinal()];
                if (i11 == 1) {
                    translateLayoutManager.f12283p.m5702c();
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    translateLayoutManager.f12284q.m5702c();
                }
            }
        }
    }
}
