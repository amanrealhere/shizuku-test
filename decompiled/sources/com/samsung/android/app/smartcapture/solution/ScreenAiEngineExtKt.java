package com.samsung.android.app.smartcapture.solution;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextKt;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.repository.ScreenRepositoryImpl;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7337t;
import mu.C7339v;
import p008a7.C0136i0;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m14256d2 = {"solution_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ScreenAiEngineExtKt {
    /* JADX INFO: renamed from: a */
    public static final List m7821a(ScreenAiEngine screenAiEngine, Context context, Uri uri, List list, boolean z9) {
        Object objM20541a;
        AbstractC6405j.m14278f(screenAiEngine, "<this>");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(uri, "uri");
        ScreenAiEngine.f16395a.getClass();
        ScreenAnalysisImpl screenAnalysisImplM7818c = ScreenAiEngine.m7818c(context);
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                    objM20541a = bitmapDecodeStream != null ? bitmapDecodeStream.copy(Bitmap.Config.ARGB_8888, false) : null;
                    inputStreamOpenInputStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(inputStreamOpenInputStream, th2);
                        throw th3;
                    }
                }
            } else {
                objM20541a = null;
            }
        } catch (Throwable th4) {
            objM20541a = AbstractC11267qe.m20541a(th4);
        }
        Bitmap bitmap = (Bitmap) (objM20541a instanceof C6864m ? null : objM20541a);
        if (bitmap == null) {
            return C7339v.f30921a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Rune.f13043a.getClass();
        if (((Boolean) Rune.f13033V.getValue()).booleanValue()) {
            linkedHashSet.add(new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION));
        }
        if (Rune.m6397p()) {
            ScreenAiFeature screenAiFeature = ScreenAiFeature.MULTIMODAL_INFERENCE;
            linkedHashSet.add(new ScreenAiOption(screenAiFeature, ScreenAiSubFeature.DEFAULT, false));
            if (((Boolean) Rune.f13002F0.getValue()).booleanValue()) {
                linkedHashSet.add(new ScreenAiOption(screenAiFeature, ScreenAiSubFeature.OPEN_GRAPH, true));
            }
        }
        LinkedHashMap linkedHashMapM7826c = screenAnalysisImplM7818c.m7826c(bitmap, linkedHashSet, ScreenAiContextKt.m7841a(new C0136i0(context, uri, list, z9)));
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMapM7826c.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
        }
        screenAnalysisImplM7818c.m7829f(linkedHashSet);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof MultimodalEntity) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof BarcodeEntity) {
                arrayList3.add(obj2);
            }
        }
        ScreenAiEngine.f16395a.getClass();
        new ScreenRepositoryImpl(context).m8023a(arrayList3, m7822b(context, uri));
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static final Long m7822b(Context context, Uri uri) throws IOException {
        Long lM21696q;
        String lastPathSegment = uri.getLastPathSegment();
        Long lValueOf = null;
        if (lastPathSegment != null && (lM21696q = AbstractC12172v.m21696q(lastPathSegment)) != null) {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://secmedia/media/"), new String[]{"_id"}, "media_id == ?", new String[]{String.valueOf(lM21696q.longValue())}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        lValueOf = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
                    }
                    cursorQuery.close();
                    return lValueOf;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(cursorQuery, th2);
                        throw th3;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m7823c(ScreenAiEngine screenAiEngine, Context context, Uri uri, List list) {
        AbstractC6405j.m14278f(screenAiEngine, "<this>");
        AbstractC6405j.m14278f(context, "context");
        ScreenAiEngine.f16395a.getClass();
        new ScreenRepositoryImpl(context).m8023a(list, m7822b(context, uri));
    }
}
