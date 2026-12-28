package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.Bundle;
import android.os.IBinder;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IClassificationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IEmojiAugmentationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IExtractionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IFormatConversionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IGenericService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmClientService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.INotesOrganizationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IOnDeviceService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCaptureService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCoverService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartReplyService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISuggestionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISuggestionServiceForExternal;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISummarizationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IToneConvertService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ITranslationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IUsageService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.service.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3022a implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18397a;

    public /* synthetic */ C3022a(int i11) {
        this.f18397a = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18397a) {
            case 0:
                return ISmartCoverService.Stub.asInterface((IBinder) obj);
            case 1:
                return IExtractionService.Stub.asInterface((IBinder) obj);
            case 2:
                return ISmartCaptureService.Stub.asInterface((IBinder) obj);
            case 3:
                return ISmartReplyService.Stub.asInterface((IBinder) obj);
            case 4:
                return IOnDeviceService.Stub.asInterface((IBinder) obj);
            case 5:
                return IFormatConversionService.Stub.asInterface((IBinder) obj);
            case 6:
                return ILlmClientService.Stub.asInterface((IBinder) obj);
            case 7:
                return ITranslationService.Stub.asInterface((IBinder) obj);
            case 8:
                return IToneConvertService.Stub.asInterface((IBinder) obj);
            case 9:
                return IEmojiAugmentationService.Stub.asInterface((IBinder) obj);
            case 10:
                return ISummarizationService.Stub.asInterface((IBinder) obj);
            case 11:
                return IGenericService.Stub.asInterface((IBinder) obj);
            case 12:
                return IClassificationService.Stub.asInterface((IBinder) obj);
            case 13:
                return ICorrectionService.Stub.asInterface((IBinder) obj);
            case 14:
                return IConfigurationService.Stub.asInterface((IBinder) obj);
            case 15:
                return IUsageService.Stub.asInterface((IBinder) obj);
            case 16:
                return ISpacClientService.Stub.asInterface((IBinder) obj);
            case 17:
                return ISuggestionService.Stub.asInterface((IBinder) obj);
            case 18:
                return INotesOrganizationService.Stub.asInterface((IBinder) obj);
            case 19:
                return ISuggestionServiceForExternal.Stub.asInterface((IBinder) obj);
            case 20:
                return IWritingComposerService.Stub.asInterface((IBinder) obj);
            default:
                return new Result((Bundle) obj);
        }
    }
}
