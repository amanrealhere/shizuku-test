package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor;

import ai.C0261d;
import android.content.Context;
import android.graphics.Bitmap;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.screenai.ScreenAiNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.model.NormalizeCategory;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.Reservation;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate.ExtractDelegate;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model.GenerationConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model.Prompt;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import il.C5684a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p522w9.AbstractC11267qe;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/ReservationExtractor;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/Extractor;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ReservationExtractor implements Extractor {

    /* JADX INFO: renamed from: a */
    public final ExtractDelegate f17480a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17481b;

    public ReservationExtractor(ExtractDelegate extractDelegate) {
        this.f17480a = extractDelegate;
        Logger.f13199a.getClass();
        this.f17481b = Logger.Companion.m6513b("ReservationExtractor");
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.Extractor
    /* JADX INFO: renamed from: a */
    public final List mo8224a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, C0261d c0261d) throws Exception {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ExtractDelegate extractDelegate = this.f17480a;
        GenerationConfig generationConfigMo8229a = extractDelegate.mo8229a();
        Prompt promptMo8230b = extractDelegate.mo8230b(context, collectedOnScreenEntityList, Classification.RESERVATION);
        ArrayList arrayList = new ArrayList();
        JsonLineBuffer jsonLineBuffer = new JsonLineBuffer();
        if (extractDelegate.mo8231c(context, bitmap, generationConfigMo8229a, promptMo8230b, new C5684a(arrayList, jsonLineBuffer, this, c0261d, 1)) == null) {
            return C7339v.f30921a;
        }
        StringBuilder sb2 = jsonLineBuffer.f17479a;
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        sb2.setLength(0);
        ArrayList arrayListM8226b = JsonLineBuffer.m8226b(string);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayListM8226b.iterator();
        while (it.hasNext()) {
            Reservation reservationM8228b = m8228b((String) it.next());
            if (reservationM8228b != null) {
                arrayList2.add(reservationM8228b);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            c0261d.invoke(AbstractC7333p.m15779i((Reservation) it2.next()));
        }
        AbstractC7337t.m15788r(arrayList, arrayList2);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final Reservation m8228b(String str) {
        String str2;
        Object objM20541a;
        String strMo3828t;
        String strMo3828t2;
        String strMo3828t3;
        String strMo3828t4;
        String strMo3828t5;
        String strMo3828t6;
        String strMo3828t7;
        String strMo3828t8;
        String strMo3828t9;
        String strMo3828t10;
        String strMo3828t11;
        try {
            ScreenAiNormalizer screenAiNormalizer = ScreenAiNormalizer.INSTANCE;
            NormalizeCategory normalizeCategory = NormalizeCategory.RESERVATION;
            StringBuilder sb2 = new StringBuilder("[");
            str2 = str;
            try {
                sb2.append(str2);
                sb2.append("]");
                objM20541a = ScreenAiNormalizer.normalize$default(screenAiNormalizer, normalizeCategory, sb2.toString(), null, 4, null);
            } catch (Throwable th2) {
                th = th2;
                objM20541a = AbstractC11267qe.m20541a(th);
            }
        } catch (Throwable th3) {
            th = th3;
            str2 = str;
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            this.f17481b.mo6509a(AbstractC2834b.m8492i("normalize failed: ", thM14262a.getMessage()), new Object[0]);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        C13113q c13113q = (C13113q) objM20541a;
        if (c13113q == null) {
            return null;
        }
        JsonElement jsonElementM22587A = c13113q.m22587A("name");
        String str3 = (jsonElementM22587A == null || (strMo3828t11 = jsonElementM22587A.mo3828t()) == null) ? "" : strMo3828t11;
        JsonElement jsonElementM22587A2 = c13113q.m22587A("from");
        if (jsonElementM22587A2 == null || (strMo3828t = jsonElementM22587A2.mo3828t()) == null) {
            strMo3828t = "";
        }
        JsonElement jsonElementM22587A3 = c13113q.m22587A("to");
        String str4 = (jsonElementM22587A3 == null || (strMo3828t10 = jsonElementM22587A3.mo3828t()) == null) ? "" : strMo3828t10;
        JsonElement jsonElementM22587A4 = c13113q.m22587A("start");
        String str5 = (jsonElementM22587A4 == null || (strMo3828t9 = jsonElementM22587A4.mo3828t()) == null) ? "" : strMo3828t9;
        JsonElement jsonElementM22587A5 = c13113q.m22587A("end");
        String str6 = (jsonElementM22587A5 == null || (strMo3828t8 = jsonElementM22587A5.mo3828t()) == null) ? "" : strMo3828t8;
        JsonElement jsonElementM22587A6 = c13113q.m22587A("code");
        String str7 = (jsonElementM22587A6 == null || (strMo3828t7 = jsonElementM22587A6.mo3828t()) == null) ? "" : strMo3828t7;
        JsonElement jsonElementM22587A7 = c13113q.m22587A("provider");
        String str8 = (jsonElementM22587A7 == null || (strMo3828t6 = jsonElementM22587A7.mo3828t()) == null) ? "" : strMo3828t6;
        JsonElement jsonElementM22587A8 = c13113q.m22587A("category");
        String str9 = (jsonElementM22587A8 == null || (strMo3828t5 = jsonElementM22587A8.mo3828t()) == null) ? "" : strMo3828t5;
        JsonElement jsonElementM22587A9 = c13113q.m22587A(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
        String str10 = (jsonElementM22587A9 == null || (strMo3828t4 = jsonElementM22587A9.mo3828t()) == null) ? "" : strMo3828t4;
        JsonElement jsonElementM22587A10 = c13113q.m22587A("seatNumber");
        String str11 = (jsonElementM22587A10 == null || (strMo3828t3 = jsonElementM22587A10.mo3828t()) == null) ? "" : strMo3828t3;
        JsonElement jsonElementM22587A11 = c13113q.m22587A("reservedItem");
        return new Reservation(str2, str3, strMo3828t, str4, str5, str6, str7, str8, str9, str10, str11, (jsonElementM22587A11 == null || (strMo3828t2 = jsonElementM22587A11.mo3828t()) == null) ? "" : strMo3828t2);
    }
}
