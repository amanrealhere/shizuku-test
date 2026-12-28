package p395qg;

import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.NextObjectSelectionTypeFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.TapObjectSelectionTypeFactory;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.ObjectDetector;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.TableDetector;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Pipeline;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.docscan.C3233d;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import com.samsung.android.vexfwk.sdk.imgstyletransfer.VexFwkImageStyleTransfer;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjSegmentor;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p195hi.C5422b;

/* JADX INFO: renamed from: qg.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8576e implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36207a;

    public /* synthetic */ C8576e(int i11) {
        this.f36207a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f36207a;
        int i12 = 19;
        int i13 = 23;
        int i14 = 22;
        int i15 = 8;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository = ConfigurationRepository.f12930a;
                C3233d c3233d = new C3233d(22, zBooleanValue);
                configurationRepository.getClass();
                ConfigurationRepository.m6267f(c3233d);
                return unit;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository2 = ConfigurationRepository.f12930a;
                C3233d c3233d2 = new C3233d(23, zBooleanValue2);
                configurationRepository2.getClass();
                ConfigurationRepository.m6267f(c3233d2);
                return unit;
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository3 = ConfigurationRepository.f12930a;
                C3233d c3233d3 = new C3233d(10, zBooleanValue3);
                configurationRepository3.getClass();
                ConfigurationRepository.m6267f(c3233d3);
                return unit;
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository4 = ConfigurationRepository.f12930a;
                C3233d c3233d4 = new C3233d(12, zBooleanValue4);
                configurationRepository4.getClass();
                ConfigurationRepository.m6267f(c3233d4);
                return unit;
            case 4:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository5 = ConfigurationRepository.f12930a;
                C3233d c3233d5 = new C3233d(13, zBooleanValue5);
                configurationRepository5.getClass();
                ConfigurationRepository.m6269h(c3233d5);
                return unit;
            case 5:
                boolean zBooleanValue6 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository6 = ConfigurationRepository.f12930a;
                C3233d c3233d6 = new C3233d(20, zBooleanValue6);
                configurationRepository6.getClass();
                ConfigurationRepository.m6269h(c3233d6);
                return unit;
            case 6:
                boolean zBooleanValue7 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository7 = ConfigurationRepository.f12930a;
                C3233d c3233d7 = new C3233d(19, zBooleanValue7);
                configurationRepository7.getClass();
                ConfigurationRepository.m6267f(c3233d7);
                return unit;
            case 7:
                Map it = (Map) obj;
                AbstractC6405j.m14278f(it, "it");
                for (Map.Entry entry : it.entrySet()) {
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        Configuration.SmallVisionLanguageModel smallVisionLanguageModel = (Configuration.SmallVisionLanguageModel) entry.getKey();
                        ConfigurationRepository configurationRepository8 = ConfigurationRepository.f12930a;
                        C5422b c5422b = new C5422b(21, smallVisionLanguageModel);
                        configurationRepository8.getClass();
                        ConfigurationRepository.m6269h(c5422b);
                        return unit;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 8:
                boolean zBooleanValue8 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository9 = ConfigurationRepository.f12930a;
                C3233d c3233d8 = new C3233d(16, zBooleanValue8);
                configurationRepository9.getClass();
                ConfigurationRepository.m6269h(c3233d8);
                return unit;
            case 9:
                boolean zBooleanValue9 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository10 = ConfigurationRepository.f12930a;
                C3233d c3233d9 = new C3233d(7, zBooleanValue9);
                configurationRepository10.getClass();
                ConfigurationRepository.m6267f(c3233d9);
                return unit;
            case 10:
                boolean zBooleanValue10 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository11 = ConfigurationRepository.f12930a;
                C3233d c3233d10 = new C3233d(14, zBooleanValue10);
                configurationRepository11.getClass();
                ConfigurationRepository.m6269h(c3233d10);
                return unit;
            case 11:
                boolean zBooleanValue11 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository12 = ConfigurationRepository.f12930a;
                C3233d c3233d11 = new C3233d(8, zBooleanValue11);
                configurationRepository12.getClass();
                ConfigurationRepository.m6267f(c3233d11);
                return unit;
            case 12:
                boolean zBooleanValue12 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository13 = ConfigurationRepository.f12930a;
                C3233d c3233d12 = new C3233d(18, zBooleanValue12);
                configurationRepository13.getClass();
                ConfigurationRepository.m6269h(c3233d12);
                return unit;
            case 13:
                Map it2 = (Map) obj;
                AbstractC6405j.m14278f(it2, "it");
                for (Map.Entry entry2 : it2.entrySet()) {
                    if (((Boolean) entry2.getValue()).booleanValue()) {
                        Configuration.TableSolution tableSolution = (Configuration.TableSolution) entry2.getKey();
                        ConfigurationRepository configurationRepository14 = ConfigurationRepository.f12930a;
                        C5422b c5422b2 = new C5422b(i12, tableSolution);
                        configurationRepository14.getClass();
                        ConfigurationRepository.m6269h(c5422b2);
                        return unit;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 14:
                Map it3 = (Map) obj;
                AbstractC6405j.m14278f(it3, "it");
                for (Map.Entry entry3 : it3.entrySet()) {
                    if (((Boolean) entry3.getValue()).booleanValue()) {
                        Configuration.OcrSolution ocrSolution = (Configuration.OcrSolution) entry3.getKey();
                        ConfigurationRepository configurationRepository15 = ConfigurationRepository.f12930a;
                        C5422b c5422b3 = new C5422b(i13, ocrSolution);
                        configurationRepository15.getClass();
                        ConfigurationRepository.m6269h(c5422b3);
                        return unit;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 15:
                boolean zBooleanValue13 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository16 = ConfigurationRepository.f12930a;
                C3233d c3233d13 = new C3233d(9, zBooleanValue13);
                configurationRepository16.getClass();
                ConfigurationRepository.m6267f(c3233d13);
                return unit;
            case 16:
                Map it4 = (Map) obj;
                AbstractC6405j.m14278f(it4, "it");
                for (Map.Entry entry4 : it4.entrySet()) {
                    if (((Boolean) entry4.getValue()).booleanValue()) {
                        Configuration.ObjectExtractionSolution objectExtractionSolution = (Configuration.ObjectExtractionSolution) entry4.getKey();
                        ConfigurationRepository configurationRepository17 = ConfigurationRepository.f12930a;
                        C5422b c5422b4 = new C5422b(i14, objectExtractionSolution);
                        configurationRepository17.getClass();
                        ConfigurationRepository.m6269h(c5422b4);
                        return unit;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 17:
                boolean zBooleanValue14 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository18 = ConfigurationRepository.f12930a;
                C3233d c3233d14 = new C3233d(24, zBooleanValue14);
                configurationRepository18.getClass();
                ConfigurationRepository.m6267f(c3233d14);
                return unit;
            case 18:
                float fFloatValue = ((Float) obj).floatValue();
                ConfigurationRepository configurationRepository19 = ConfigurationRepository.f12930a;
                C8580i c8580i = new C8580i(fFloatValue, 0);
                configurationRepository19.getClass();
                ConfigurationRepository.m6267f(c8580i);
                return unit;
            case 19:
                int iIntValue = ((Integer) obj).intValue();
                ConfigurationRepository configurationRepository20 = ConfigurationRepository.f12930a;
                C3247b c3247b = new C3247b(iIntValue, i15);
                configurationRepository20.getClass();
                ConfigurationRepository.m6267f(c3247b);
                return unit;
            case 20:
                ObjectEntity it5 = (ObjectEntity) obj;
                int i16 = ObjectDetector.f16459d;
                AbstractC6405j.m14278f(it5, "it");
                return "(" + it5.f16700a + ")";
            case 21:
                OnScreenEntity it6 = (OnScreenEntity) obj;
                int i17 = TableDetector.f16465f;
                AbstractC6405j.m14278f(it6, "it");
                return Integer.valueOf(it6.getF16738a().top);
            case 22:
                OnScreenEntity it7 = (OnScreenEntity) obj;
                int i18 = TableDetector.f16465f;
                AbstractC6405j.m14278f(it7, "it");
                return Integer.valueOf(it7.getF16738a().left);
            case 23:
                return VexFwkImageStyleTransfer.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 24:
                return VexFwkImageStyleTransfer.configure$lambda$1((VexFwkImageStyleTransfer) obj);
            case 25:
                OnScreenEntity data = (OnScreenEntity) obj;
                float f11 = NextObjectSelectionTypeFactory.f11753o;
                AbstractC6405j.m14278f(data, "data");
                return Boolean.valueOf(data instanceof TextEntity);
            case 26:
                OnScreenEntity data2 = (OnScreenEntity) obj;
                int i19 = TapObjectSelectionTypeFactory.f11758o;
                AbstractC6405j.m14278f(data2, "data");
                return Boolean.valueOf(data2 instanceof TextEntity);
            case 27:
                int i21 = PipelineDelegate.f16513j;
                AbstractC6405j.m14278f((ScreenAiOption) obj, "it");
                Pipeline.f16509d.getClass();
                return Pipeline.Companion.m7849a();
            case 28:
                return VexFwkObjSegmentor.configure$lambda$1((VexFwkObjSegmentor) obj);
            default:
                return VexFwkObjSegmentor.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
        }
    }
}
