package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util;

import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.Block;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/util/TextBlockUtil;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextBlockUtil {

    /* JADX INFO: renamed from: a */
    public static final TextBlockUtil f17474a = new TextBlockUtil();

    private TextBlockUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0143  */
    /* JADX INFO: renamed from: a */
    public static ArrayList m8223a(OcrData ocrData) {
        int iHeight;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        List<OcrData.CharInfo> charList;
        OcrData.CharInfo charInfo;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : ocrData.getBlockList()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) obj;
            Rect rect = blockInfo.getRect();
            ArrayList arrayList2 = new ArrayList();
            for (OcrData.LineInfo lineInfo : blockInfo.getLineList()) {
                f17474a.getClass();
                OcrData.WordInfo wordInfo = (OcrData.WordInfo) AbstractC7332o.m15722J(lineInfo.getWordList());
                Rect rect2 = (wordInfo == null || (charList = wordInfo.getCharList()) == null || (charInfo = (OcrData.CharInfo) AbstractC7332o.m15722J(charList)) == null) ? null : charInfo.getRect();
                if (rect2 != null) {
                    int iHeight2 = lineInfo.getRect().height();
                    Iterator<T> it = lineInfo.getWordList().iterator();
                    if (it.hasNext()) {
                        Iterator<T> it2 = ((OcrData.WordInfo) it.next()).getCharList().iterator();
                        if (it2.hasNext()) {
                            numValueOf = Integer.valueOf(((OcrData.CharInfo) it2.next()).getRect().height());
                            while (it2.hasNext()) {
                                Integer numValueOf4 = Integer.valueOf(((OcrData.CharInfo) it2.next()).getRect().height());
                                if (numValueOf.compareTo(numValueOf4) < 0) {
                                    numValueOf = numValueOf4;
                                }
                            }
                        } else {
                            numValueOf = null;
                        }
                        numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0);
                        while (it.hasNext()) {
                            Iterator<T> it3 = ((OcrData.WordInfo) it.next()).getCharList().iterator();
                            if (it3.hasNext()) {
                                numValueOf3 = Integer.valueOf(((OcrData.CharInfo) it3.next()).getRect().height());
                                while (it3.hasNext()) {
                                    Integer numValueOf5 = Integer.valueOf(((OcrData.CharInfo) it3.next()).getRect().height());
                                    if (numValueOf3.compareTo(numValueOf5) < 0) {
                                        numValueOf3 = numValueOf5;
                                    }
                                }
                            } else {
                                numValueOf3 = null;
                            }
                            Integer numValueOf6 = Integer.valueOf(numValueOf3 != null ? numValueOf3.intValue() : 0);
                            if (numValueOf2.compareTo(numValueOf6) < 0) {
                                numValueOf2 = numValueOf6;
                            }
                        }
                    } else {
                        numValueOf2 = null;
                    }
                    if ((numValueOf2 != null ? numValueOf2.intValue() : 0) + 5 < iHeight2) {
                        iHeight = rect2.height();
                    } else {
                        iHeight = lineInfo.getRect().height();
                    }
                } else {
                    iHeight = lineInfo.getRect().height();
                }
                arrayList2.add(Integer.valueOf(iHeight));
            }
            arrayList.add(new Block(new Rect(rect.left, rect.top, rect.right, rect.bottom), blockInfo.toString("\n"), arrayList2));
            i11 = i12;
        }
        return arrayList;
    }
}
