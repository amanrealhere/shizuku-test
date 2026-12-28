package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7336s;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/OcrUtil;", "", "<init>", "()V", "", "lineTop1", "lineBottom1", "lineTop2", "lineBottom2", "", "calculateLineIoU", "(IIII)F", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "sortOcrData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "", "Landroid/graphics/Rect;", "rectList", "calculateBoundingRect", "(Ljava/util/List;)Landroid/graphics/Rect;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OcrUtil {
    public static final OcrUtil INSTANCE = new OcrUtil();

    private OcrUtil() {
    }

    private final float calculateLineIoU(int lineTop1, int lineBottom1, int lineTop2, int lineBottom2) {
        int iMax = Math.max(0, Math.min(lineBottom1, lineBottom2) - Math.max(lineTop1, lineTop2));
        return Math.max(iMax / ((((lineBottom2 - lineTop2) + (lineBottom1 - lineTop1)) - iMax) + 1.0E-4f), 0.0f);
    }

    public final Rect calculateBoundingRect(List<Rect> rectList) {
        Integer numValueOf;
        AbstractC6405j.m14278f(rectList, "rectList");
        Iterator<T> it = rectList.iterator();
        Integer numValueOf2 = null;
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((Rect) it.next()).right);
            while (it.hasNext()) {
                Integer numValueOf3 = Integer.valueOf(((Rect) it.next()).right);
                if (numValueOf.compareTo(numValueOf3) < 0) {
                    numValueOf = numValueOf3;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        Iterator<T> it2 = rectList.iterator();
        if (it2.hasNext()) {
            numValueOf2 = Integer.valueOf(((Rect) it2.next()).bottom);
            while (it2.hasNext()) {
                Integer numValueOf4 = Integer.valueOf(((Rect) it2.next()).bottom);
                if (numValueOf2.compareTo(numValueOf4) < 0) {
                    numValueOf2 = numValueOf4;
                }
            }
        }
        return new Rect(0, 0, iIntValue, numValueOf2 != null ? numValueOf2.intValue() : 0);
    }

    public final OcrData sortOcrData(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        if (ocrData.getBlockList().isEmpty()) {
            return ocrData;
        }
        List listM15754p0 = AbstractC7332o.m15754p0(ocrData.getBlockList(), new Comparator() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.util.OcrUtil$sortOcrData$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t5, T t8) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.BlockInfo) t5).getRect().top), Integer.valueOf(((OcrData.BlockInfo) t8).getRect().top));
            }
        });
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(listM15754p0);
        while (!arrayListM15766x0.isEmpty()) {
            OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) arrayListM15766x0.remove(0);
            ArrayList arrayListM15782l = AbstractC7333p.m15782l(blockInfo);
            int iMin = blockInfo.getRect().top;
            int iMax = blockInfo.getRect().bottom;
            Iterator it = arrayListM15766x0.iterator();
            while (it.hasNext()) {
                OcrData.BlockInfo blockInfo2 = (OcrData.BlockInfo) it.next();
                if (calculateLineIoU(iMin, iMax, blockInfo2.getRect().top, blockInfo2.getRect().bottom) > 0.7f) {
                    arrayListM15782l.add(blockInfo2);
                    it.remove();
                    iMin = Math.min(iMin, blockInfo2.getRect().top);
                    iMax = Math.max(iMax, blockInfo2.getRect().bottom);
                }
            }
            if (arrayListM15782l.size() > 1) {
                AbstractC7336s.m15787q(arrayListM15782l, new Comparator() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.util.OcrUtil$sortOcrData$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t5, T t8) {
                        return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.BlockInfo) t5).getRect().left), Integer.valueOf(((OcrData.BlockInfo) t8).getRect().left));
                    }
                });
            }
            arrayList.addAll(arrayListM15782l);
        }
        return OcrData.copy$default(ocrData, null, arrayList, null, null, 13, null);
    }
}
