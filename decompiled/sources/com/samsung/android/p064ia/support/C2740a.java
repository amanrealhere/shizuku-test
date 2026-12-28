package com.samsung.android.p064ia.support;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ResolveInfo;
import cg.C1701c;
import com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.UriBarcodeAdapterFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.MoreCapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.NextObjectSelectionTypeFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.TapObjectSelectionTypeFactory;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.Category;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilterHelper;
import com.samsung.android.scs.p069ai.sdkcommon.asr.BTCLocaleInfo;
import com.samsung.android.scs.p069ai.sdkcommon.tts.TtsPackageInfo;
import com.samsung.android.sdk.command.provider.CommandProvider;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import dj.C3997a;
import dj.C3999c;
import im.C5685a;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import p187h7.C5351t;
import p395qg.C8576e;
import p484uq.C10397c;
import p554xk.C12033a;
import p585yh.C12807a;

/* JADX INFO: renamed from: com.samsung.android.ia.support.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2740a implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17827a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17828b;

    public /* synthetic */ C2740a(int i11, Object obj) {
        this.f17827a = i11;
        this.f17828b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f17827a;
        Object obj2 = this.f17828b;
        switch (i11) {
            case 0:
                return ((IntelligentAnalyticsHelper) obj2).lambda$getIaAuthority$2((ResolveInfo) obj);
            case 1:
                return ((BTCLocaleInfo) obj2).lambda$getDefaultPackages$0((TtsPackageInfo) obj);
            case 2:
                return ((CommandProvider) obj2).lambda$call$0((String) obj);
            case 3:
                return VibeRenderEffectBase.hasVisibleView$lambda$3((C1701c) obj2, obj);
            case 4:
                return ((com.samsung.android.sivs.p073ai.sdkcommon.asr.BTCLocaleInfo) obj2).lambda$getDefaultPackages$0((com.samsung.android.sivs.p073ai.sdkcommon.tts.TtsPackageInfo) obj);
            case 5:
                OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
                return ((Boolean) ((C3341b0) obj2).invoke(obj)).booleanValue();
            case 6:
                OcrDataUtils ocrDataUtils2 = OcrDataUtils.f13439a;
                return ((Boolean) ((C3997a) obj2).invoke(obj)).booleanValue();
            case 7:
                XorFilterHelper xorFilterHelper = (XorFilterHelper) obj2;
                XorFilterHelper xorFilterHelper2 = XorFilterHelper.f17456b;
                Integer num = (Integer) Category.f17442a.get(((ENTITY_TYPE) obj).mo8202a());
                return (num == null || xorFilterHelper.f17458a.get(num.intValue()) == null) ? false : true;
            case 8:
                return ((String) obj2).startsWith((String) obj);
            case 9:
                return ((Boolean) ((C5685a) obj2).invoke(obj)).booleanValue();
            case 10:
                return ((Boolean) ((C5685a) obj2).invoke(obj)).booleanValue();
            case 11:
                AspectRatioTextController aspectRatioTextController = (AspectRatioTextController) obj2;
                aspectRatioTextController.getClass();
                return ((Float) ((Map.Entry) obj).getKey()).equals(Float.valueOf(aspectRatioTextController.f12874f));
            case 12:
                return ((Class) ((Map.Entry) obj).getKey()).isInstance(obj2);
            case 13:
                return ((Class) ((Map.Entry) obj).getKey()).isInstance((Throwable) obj2);
            case 14:
                return UriBarcodeAdapterFactory.isQuickShareUri$lambda$5((C5351t) obj2, obj);
            case 15:
                return UriBarcodeAdapterFactory.isSamsungAccountUri$lambda$7((C5351t) obj2, obj);
            case 16:
                return UriBarcodeAdapterFactory.isGalaxyStoreUri$lambda$3((C5351t) obj2, obj);
            case 17:
                return UriBarcodeAdapterFactory.isPlayStoreUri$lambda$1((C5351t) obj2, obj);
            case 18:
                float f11 = NextObjectSelectionTypeFactory.f11753o;
                return ((Boolean) ((C8576e) obj2).invoke(obj)).booleanValue();
            case 19:
                float f12 = NextObjectSelectionTypeFactory.f11753o;
                return ((Boolean) ((C3999c) obj2).invoke(obj)).booleanValue();
            case 20:
                int i12 = TapObjectSelectionTypeFactory.f11758o;
                return ((Boolean) ((C8576e) obj2).invoke(obj)).booleanValue();
            case 21:
                int i13 = TapObjectSelectionTypeFactory.f11758o;
                return ((Boolean) ((C3999c) obj2).invoke(obj)).booleanValue();
            case 22:
                Context context = (Context) obj2;
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
                HashMap map = DeviceUtils.f12964a;
                ComponentName componentName = runningTaskInfo.topActivity;
                return (componentName == null || componentName.getPackageName() == null || runningTaskInfo.topActivity.getPackageName().equals(context.getPackageName())) ? false : true;
            case 23:
                int i14 = CapsuleUiViewModel.f10813V1;
                return ((Boolean) ((C10397c) obj2).invoke(obj)).booleanValue();
            case 24:
                int i15 = MoreCapsuleController.f10849e;
                return ((Boolean) ((C10397c) obj2).invoke(obj)).booleanValue();
            case 25:
                int i16 = MoreCapsuleController.f10849e;
                return ((Boolean) ((C10397c) obj2).invoke(obj)).booleanValue();
            case 26:
                DataCollector.Companion companion = DataCollector.f12077d;
                return ((Boolean) ((C12807a) obj2).invoke(obj)).booleanValue();
            case 27:
                DataCollector.Companion companion2 = DataCollector.f12077d;
                return ((Boolean) ((C12033a) obj2).invoke(obj)).booleanValue();
            default:
                DataCollector.Companion companion3 = DataCollector.f12077d;
                return ((Boolean) ((C12807a) obj2).invoke(obj)).booleanValue();
        }
    }
}
