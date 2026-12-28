package ne;

import android.graphics.Rect;
import ar.C0759c;
import com.samsung.android.aidrawing.common.utils.ChnWatermarkUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine;
import com.samsung.android.app.smartcapture.baseutil.cloud.common.ResourceVersion;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractor;
import com.samsung.android.app.smartcapture.solution.util.LabelGridUtil;
import com.samsung.android.app.smartcapture.solution.util.TokenizerLoader;
import com.samsung.android.vexfwk.param.VexFwkOcrResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.docscan.C3233d;
import com.samsung.android.vexfwk.sdk.imageremovalsuggestion.VexFwkImageRemovalSuggestion;
import com.samsung.android.vexfwk.sdk.imagesegmentation.VexFwkHumanSegmentor;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import com.samsung.android.vexfwk.sdk.imgclipper.VexFwkImageClipper;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import mu.AbstractC7332o;
import p330ny.C7699d;
import p330ny.InterfaceC7696a;
import p395qg.C8580i;
import p434ry.AbstractC9354z0;
import p545x9.AbstractC11761j;
import p545x9.AbstractC11923w5;
import p566xx.C12163m;
import sy.C9570h;

/* JADX INFO: renamed from: ne.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7540a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31621a;

    public /* synthetic */ C7540a(int i11) {
        this.f31621a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f31621a;
        int i12 = 15;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                ChnWatermarkUtil chnWatermarkUtil = ChnWatermarkUtil.f8704a;
                return String.format("%02x", Arrays.copyOf(new Object[]{b9}, 1));
            case 1:
                return LttImageTranslationEngine.doImageTranslation$lambda$6((Unit) obj);
            case 2:
                return VexImageTranslationEngine.onImageTranslationComplete$lambda$1$lambda$0((VexFwkOcrResult.BlockInfo) obj);
            case 3:
                ResourceVersion it = (ResourceVersion) obj;
                AbstractC6405j.m14278f(it, "it");
                return Integer.valueOf(it.f12890b);
            case 4:
                ResourceVersion it2 = (ResourceVersion) obj;
                AbstractC6405j.m14278f(it2, "it");
                return Integer.valueOf(it2.f12891c);
            case 5:
                ResourceVersion it3 = (ResourceVersion) obj;
                AbstractC6405j.m14278f(it3, "it");
                return Integer.valueOf(it3.f12892d);
            case 6:
                C12163m c12163m = SocialEntityExtractor.f17607b;
                return Boolean.TRUE;
            case 7:
                OcrData.LineInfo line = (OcrData.LineInfo) obj;
                C12163m c12163m2 = SocialEntityExtractor.f17607b;
                AbstractC6405j.m14278f(line, "line");
                return AbstractC7332o.m15727O(line.getWordList(), " ", null, null, new C7540a(8), 30);
            case 8:
                OcrData.WordInfo it4 = (OcrData.WordInfo) obj;
                C12163m c12163m3 = SocialEntityExtractor.f17607b;
                AbstractC6405j.m14278f(it4, "it");
                return it4.toString();
            case 9:
                return VexFwkImageRemovalSuggestion.configure$lambda$1((VexFwkImageRemovalSuggestion) obj);
            case 10:
                return VexFwkImageRemovalSuggestion.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 11:
                KClass it5 = (KClass) obj;
                AbstractC6405j.m14278f(it5, "it");
                InterfaceC7696a interfaceC7696aM21076c = AbstractC11761j.m21076c(it5);
                if (interfaceC7696aM21076c != null) {
                    return interfaceC7696aM21076c;
                }
                if (AbstractC9354z0.m18520g(it5)) {
                    return new C7699d(it5);
                }
                return null;
            case 12:
                KClass it6 = (KClass) obj;
                AbstractC6405j.m14278f(it6, "it");
                InterfaceC7696a interfaceC7696aM21076c2 = AbstractC11761j.m21076c(it6);
                if (interfaceC7696aM21076c2 == null) {
                    interfaceC7696aM21076c2 = AbstractC9354z0.m18520g(it6) ? new C7699d(it6) : null;
                }
                if (interfaceC7696aM21076c2 != null) {
                    return AbstractC11923w5.m21310a(interfaceC7696aM21076c2);
                }
                return null;
            case 13:
                Rect it7 = (Rect) obj;
                LabelGridUtil labelGridUtil = LabelGridUtil.f17638a;
                AbstractC6405j.m14278f(it7, "it");
                return Integer.valueOf(it7.centerY());
            case 14:
                Rect it8 = (Rect) obj;
                LabelGridUtil labelGridUtil2 = LabelGridUtil.f17638a;
                AbstractC6405j.m14278f(it8, "it");
                return Integer.valueOf(it8.height() / 2);
            case 15:
                Rect it9 = (Rect) obj;
                LabelGridUtil labelGridUtil3 = LabelGridUtil.f17638a;
                AbstractC6405j.m14278f(it9, "it");
                return Integer.valueOf(it9.centerX());
            case 16:
                Rect it10 = (Rect) obj;
                LabelGridUtil labelGridUtil4 = LabelGridUtil.f17638a;
                AbstractC6405j.m14278f(it10, "it");
                return Integer.valueOf(it10.height());
            case 17:
                C9570h Json = (C9570h) obj;
                TokenizerLoader tokenizerLoader = TokenizerLoader.f17666a;
                AbstractC6405j.m14278f(Json, "$this$Json");
                Json.f39277c = true;
                Json.f39278d = true;
                Json.f39284j = true;
                return unit;
            case 18:
                Byte b11 = (Byte) obj;
                b11.getClass();
                TokenizerLoader.f17666a.getClass();
                Map map = TokenizerLoader.f17683r;
                if (map != null) {
                    String str = (String) map.get(b11);
                    return str != null ? str : "";
                }
                AbstractC6405j.m14283k("bytesToUnicode");
                throw null;
            case 19:
                return VexFwkHumanSegmentor.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 20:
                return VexFwkHumanSegmentor.configure$lambda$1((VexFwkHumanSegmentor) obj);
            case 21:
                return VexFwkImageClipper.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 22:
                return VexFwkImageClipper.configure$lambda$1((VexFwkImageClipper) obj);
            case 23:
                long jLongValue = ((Long) obj).longValue();
                ConfigurationRepository configurationRepository = ConfigurationRepository.f12930a;
                C0759c c0759c = new C0759c(i12, jLongValue);
                configurationRepository.getClass();
                ConfigurationRepository.m6268g(c0759c);
                return unit;
            case 24:
                long jLongValue2 = ((Long) obj).longValue();
                ConfigurationRepository configurationRepository2 = ConfigurationRepository.f12930a;
                C0759c c0759c2 = new C0759c(16, jLongValue2);
                configurationRepository2.getClass();
                ConfigurationRepository.m6268g(c0759c2);
                return unit;
            case 25:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository3 = ConfigurationRepository.f12930a;
                C3233d c3233d = new C3233d(11, zBooleanValue);
                configurationRepository3.getClass();
                ConfigurationRepository.m6268g(c3233d);
                return unit;
            case 26:
                float fFloatValue = ((Float) obj).floatValue();
                ConfigurationRepository configurationRepository4 = ConfigurationRepository.f12930a;
                C8580i c8580i = new C8580i(fFloatValue, 2);
                configurationRepository4.getClass();
                ConfigurationRepository.m6267f(c8580i);
                return unit;
            case 27:
                int iIntValue = ((Integer) obj).intValue();
                ConfigurationRepository configurationRepository5 = ConfigurationRepository.f12930a;
                C3247b c3247b = new C3247b(iIntValue, 9);
                configurationRepository5.getClass();
                ConfigurationRepository.m6267f(c3247b);
                return unit;
            case 28:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ConfigurationRepository configurationRepository6 = ConfigurationRepository.f12930a;
                C3233d c3233d2 = new C3233d(i12, zBooleanValue2);
                configurationRepository6.getClass();
                ConfigurationRepository.m6267f(c3233d2);
                return unit;
            default:
                float fFloatValue2 = ((Float) obj).floatValue();
                ConfigurationRepository configurationRepository7 = ConfigurationRepository.f12930a;
                C8580i c8580i2 = new C8580i(fFloatValue2, 1);
                configurationRepository7.getClass();
                ConfigurationRepository.m6267f(c8580i2);
                return unit;
        }
    }
}
