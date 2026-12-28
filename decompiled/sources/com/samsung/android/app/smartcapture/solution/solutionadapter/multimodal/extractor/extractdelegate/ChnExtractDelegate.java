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
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm.ChnLMM;
import com.samsung.android.ocr.AbstractC2834b;
import im.C5685a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import p083d4.C3903p0;
import p522w9.AbstractC11267qe;
import p534wx.AbstractC11564l;
import p534wx.C11556d;
import p534wx.InterfaceC11562j;
import p566xx.AbstractC12165o;
import p566xx.C12163m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/extractdelegate/ChnExtractDelegate;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/extractdelegate/ExtractDelegate;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ChnExtractDelegate implements ExtractDelegate {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17482a;

    public ChnExtractDelegate(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        Logger.f13199a.getClass();
        this.f17482a = Logger.Companion.m6513b("ChnExtractDelegate");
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
        if (textEntity == null || (ocrData = textEntity.f16755b) == null || (blockList = ocrData.getBlockList()) == null || (strM15727O = AbstractC7332o.m15727O(blockList, "\n", null, null, new C5685a(7), 30)) == null) {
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
        InterfaceC11562j c3903p0;
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(generationConfig, "generationConfig");
        AbstractC6405j.m14278f(prompt, "prompt");
        LoggerBase loggerBase = this.f17482a;
        loggerBase.m6514d("User ->\n".concat(prompt.f17486a), new Object[0]);
        ChnLMM.f17489a.getClass();
        String strM8232a = ChnLMM.m8232a(context, bitmap, prompt);
        if (strM8232a != null) {
            loggerBase.m6514d("Raw answer ->\n".concat(strM8232a), new Object[0]);
            str = strM8232a;
        } else {
            str = null;
        }
        if (str != null) {
            try {
                objM20541a = new C12163m("\"(\\d{1,2})[月./](\\d{1,2})日? ?(\\d{2})[:时点](\\d{2})分?\"").m21644f(str, new C5685a(6));
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Object obj = str;
            if (!(objM20541a instanceof C6864m)) {
                obj = objM20541a;
            }
            c3903p0 = new C3903p0(5, (String) obj);
        } else {
            c3903p0 = C11556d.f44658a;
        }
        String strM20816i = AbstractC11564l.m20816i(AbstractC11564l.m20817j(c3903p0, new C0273a(5, function1)), "");
        String str2 = strM20816i.length() != 0 ? strM20816i : null;
        loggerBase.m6514d(AbstractC2834b.m8492i("Answer ->\n", str2), new Object[0]);
        return str2;
    }
}
