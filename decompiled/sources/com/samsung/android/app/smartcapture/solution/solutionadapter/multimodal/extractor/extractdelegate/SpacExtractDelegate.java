package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate;

import al.C0273a;
import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model.GenerationConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model.Prompt;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm.SpacServer;
import com.samsung.android.ocr.AbstractC2834b;
import im.C5685a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p534wx.AbstractC11564l;
import p534wx.C11556d;
import p534wx.InterfaceC11562j;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/extractdelegate/SpacExtractDelegate;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/extractdelegate/ExtractDelegate;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SpacExtractDelegate implements ExtractDelegate {

    /* JADX INFO: renamed from: a */
    public final Configuration.ScreenAiEngineConfiguration f17483a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17484b;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17485a;

        static {
            int[] iArr = new int[Configuration.MultimodalInferenceSolution.values().length];
            try {
                iArr[Configuration.MultimodalInferenceSolution.SPAC_QWEN3_6_35B.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Configuration.MultimodalInferenceSolution.SPAC_GEMMA_4_31B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17485a = iArr;
        }
    }

    public SpacExtractDelegate(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        this.f17483a = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f17484b = Logger.Companion.m6513b("SpacExtractDelegate");
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate.ExtractDelegate
    /* JADX INFO: renamed from: a */
    public final GenerationConfig mo8229a() {
        return new GenerationConfig();
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate.ExtractDelegate
    /* JADX INFO: renamed from: b */
    public final Prompt mo8230b(Context context, List collectedOnScreenEntityList, Classification classification) {
        String language;
        String strM15727O;
        OcrData ocrData;
        List<OcrData.BlockInfo> blockList;
        List list;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        AbstractC6405j.m14278f(classification, "classification");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        if (textEntity == null || (list = textEntity.f16757d) == null || (language = (String) AbstractC7332o.m15722J(list)) == null) {
            language = Locale.getDefault().getLanguage();
        }
        if (textEntity == null || (ocrData = textEntity.f16755b) == null || (blockList = ocrData.getBlockList()) == null || (strM15727O = AbstractC7332o.m15727O(blockList, "\n", null, null, new C5685a(9), 30)) == null) {
            strM15727O = "";
        }
        if (AbstractC12165o.m21648C(strM15727O)) {
            strM15727O = null;
        }
        String strConcat = strM15727O != null ? "OCR:\n".concat(strM15727O) : null;
        String str = strConcat != null ? strConcat : "";
        AbstractC6405j.m14275c(language);
        return new Prompt(str, language, classification);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate.ExtractDelegate
    /* JADX INFO: renamed from: c */
    public final String mo8231c(Context context, Bitmap bitmap, GenerationConfig generationConfig, Prompt prompt, Function1 function1) throws IOException {
        String str;
        InterfaceC11562j interfaceC11562jM8233a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(generationConfig, "generationConfig");
        AbstractC6405j.m14278f(prompt, "prompt");
        String str2 = prompt.f17486a;
        Configuration.MultimodalInferenceSolution multimodalInferenceSolutionM6892J0 = this.f17483a.m6892J0();
        int i11 = multimodalInferenceSolutionM6892J0 == null ? -1 : WhenMappings.f17485a[multimodalInferenceSolutionM6892J0.ordinal()];
        if (i11 == 1) {
            SpacServer.f17500a.getClass();
            str = SpacServer.f17502c;
        } else if (i11 != 2) {
            str = null;
        } else {
            SpacServer.f17500a.getClass();
            str = SpacServer.f17503d;
        }
        LoggerBase loggerBase = this.f17484b;
        if (str == null) {
            interfaceC11562jM8233a = C11556d.f44658a;
        } else {
            loggerBase.m6514d("System ->\n", new Object[0]);
            loggerBase.m6514d("User ->\n".concat(str2), new Object[0]);
            interfaceC11562jM8233a = SpacServer.f17500a.m8233a(context, bitmap, str, str2);
        }
        String strM20816i = AbstractC11564l.m20816i(AbstractC11564l.m20817j(interfaceC11562jM8233a, new C0273a(5, function1)), "");
        String str3 = strM20816i.length() != 0 ? strM20816i : null;
        loggerBase.m6514d(AbstractC2834b.m8492i("Answer ->\n", str3), new Object[0]);
        return str3;
    }
}
