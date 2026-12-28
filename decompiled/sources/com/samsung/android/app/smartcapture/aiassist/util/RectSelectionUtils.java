package com.samsung.android.app.smartcapture.aiassist.util;

import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/RectSelectionUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RectSelectionUtils {

    /* JADX INFO: renamed from: a */
    public static final RectSelectionUtils f12450a = new RectSelectionUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12451b;

    static {
        Logger.f13199a.getClass();
        f12451b = Logger.Companion.m6513b("RectSelectionUtils");
    }

    private RectSelectionUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static int m6105a(RectF itemBoundary, ArrayList arrayList) {
        AbstractC6405j.m14278f(itemBoundary, "itemBoundary");
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Iterator<T> it2 = ((TextEntity) it.next()).f16756c.getLineList().iterator();
            while (it2.hasNext()) {
                Iterator<T> it3 = ((OcrData.LineInfo) it2.next()).getWordList().iterator();
                while (it3.hasNext()) {
                    Iterator<T> it4 = ((OcrData.WordInfo) it3.next()).getCharList().iterator();
                    while (it4.hasNext()) {
                        if (itemBoundary.contains(new RectF(((OcrData.CharInfo) it4.next()).getRect()))) {
                            i11++;
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6106b(RectF itemBoundary, ArrayList arrayList) {
        AbstractC6405j.m14278f(itemBoundary, "itemBoundary");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((TextEntity) it.next()).f16756c.getLineList().iterator();
            while (it2.hasNext()) {
                Iterator<T> it3 = ((OcrData.LineInfo) it2.next()).getWordList().iterator();
                while (it3.hasNext()) {
                    Iterator<T> it4 = ((OcrData.WordInfo) it3.next()).getCharList().iterator();
                    while (it4.hasNext()) {
                        if (itemBoundary.contains(new RectF(((OcrData.CharInfo) it4.next()).getRect()))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
