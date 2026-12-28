package com.samsung.android.lvmmanager.p065ai.direct;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Pair;
import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.remote.pam.ScspPamManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.lvmmanager.utils.logger.Logger;
import com.samsung.android.sdk.pen.ocr.SpenOcrBlockData;
import com.samsung.android.sdk.pen.ocr.SpenOcrPageData;
import com.samsung.android.sdk.routines.p070v3.internal.HandlerProvider;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslator;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paClientEmbedManifestRunnable;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paClientSaveToCacheEmbedToFileRunnable;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paUtils;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.LanguageDirection;
import com.samsung.scs.vision.DataResponse;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import p324nn.C7569g;
import p348on.C7886d;
import p504vm.C10762a;

/* JADX INFO: renamed from: com.samsung.android.lvmmanager.ai.direct.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2824b implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17900a;

    public /* synthetic */ C2824b(int i11) {
        this.f17900a = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f17900a) {
            case 0:
                return RpcObserverBase.lambda$chunkBase64$1((Integer) obj);
            case 1:
                return ((DataResponse) obj).m10010R();
            case 2:
                return RpcObserverBase.lambda$chunkByteString$2((Integer) obj);
            case 3:
                return Logger.lambda$put$0((Long) obj);
            case 4:
                return SpenOcrPageData.lambda$findNearestTextBlock$0((SpenOcrBlockData) obj);
            case 5:
                return HandlerProvider.m8640a((String) obj);
            case 6:
                return Collections.unmodifiableSet((Set) obj);
            case 7:
                return NeuralTranslator.lambda$getAvailableLanguageDirectionStringList$10((LanguageDirection) obj);
            case 8:
                return ((LanguageDirection) obj).getSourceLanguage();
            case 9:
                return (LanguageDirection) ((Map.Entry) obj).getKey();
            case 10:
                return ((LanguageDirection) obj).getTargetLanguage();
            case 11:
                return C2paClientEmbedManifestRunnable.lambda$execute$0((String) obj);
            case 12:
                return C2paUtils.getFileExtension((String) obj);
            case 13:
                return C2paClientSaveToCacheEmbedToFileRunnable.lambda$execute$0((String) obj);
            case 14:
                return ((ENTITY_TYPE) obj).mo8202a();
            case 15:
                C7886d c7886d = (C7886d) ((Throwable) obj);
                return new C7569g(c7886d.f32799a, c7886d.f32800b);
            case 16:
                ScspPamManager scspPamManager = ScspPamManager.f12922a;
                return new C10762a((Predicate) obj);
            case 17:
                return ((Field) obj).getName();
            case 18:
                return TextClassifierExtraUtils.lambda$getEntityIndex$3((Bundle) obj);
            case 19:
                return TextClassifierExtraUtils.lambda$getEntityType$0((Bundle) obj);
            case 20:
                return TextClassifierExtraUtils.lambda$getActionId$10((Bundle) obj);
            case 21:
                return TextClassifierExtraUtils.lambda$getEntityExtras$6((Bundle) obj);
            case 22:
                return (Bundle) Bundle.class.cast((Parcelable) obj);
            case 23:
                return TextClassifierExtraUtils.lambda$getEntityText$1((Bundle) obj);
            case 24:
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
                HashMap map = DeviceUtils.f12964a;
                return new Pair(runningTaskInfo.topActivity, Boolean.valueOf(runningTaskInfo.isVisible()));
            case 25:
                ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) obj;
                HashMap map2 = DeviceUtils.f12964a;
                return new Pair(runningTaskInfo2.topActivity, Boolean.valueOf(runningTaskInfo2.isVisible()));
            case 26:
                return ((MultimodalEntity) obj).f16690e;
            case 27:
                return ((MultimodalEntity) obj).f16688c;
            case 28:
                return (String) ((Map.Entry) obj).getKey();
            default:
                return (List) ((Map.Entry) obj).getValue();
        }
    }
}
