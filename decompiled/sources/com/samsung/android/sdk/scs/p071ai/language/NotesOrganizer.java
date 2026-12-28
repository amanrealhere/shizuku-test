package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.INotesOrganizationService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class NotesOrganizer {
    private static final String TAG = "NotesOrganizer";
    private final LanguageServiceExecutor<INotesOrganizationService> mServiceExecutor;

    public NotesOrganizer(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = LanguageServiceExecutors.notesOrganization(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notesOrganize$0(AppInfo appInfo, String str, NotesOrganizationFormatType notesOrganizationFormatType, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((INotesOrganizationService) this.mServiceExecutor.getService()).organizeWithType3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, notesOrganizationFormatType.name(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Task<Result> notesOrganize(AppInfo appInfo, String str, NotesOrganizationFormatType notesOrganizationFormatType) {
        return notesOrganize(appInfo, str, notesOrganizationFormatType, new HashMap());
    }

    public void release() {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("release: "), TAG);
        this.mServiceExecutor.deInit();
    }

    public Task<Result> notesOrganize(AppInfo appInfo, String str, NotesOrganizationFormatType notesOrganizationFormatType, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_NOTES_ORGANIZATION", appInfo.isStreamingMode(), new C2995b(this, appInfo, str, notesOrganizationFormatType, map, 6), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
