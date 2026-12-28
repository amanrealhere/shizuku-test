package com.samsung.android.vexfwk.param;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"toResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkOcrResultMetaKt {
    public static final VexFwkOcrResult toResult(VexFwkOcrResultMeta vexFwkOcrResultMeta) {
        AbstractC6405j.m14278f(vexFwkOcrResultMeta, "<this>");
        List<VexFwkOcrResultMeta.BlockInfo> blockInfoList = vexFwkOcrResultMeta.getBlockInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
        for (VexFwkOcrResultMeta.BlockInfo blockInfo : blockInfoList) {
            List<VexFwkOcrResultMeta.LineInfo> lineInfo = blockInfo.getLineInfo();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineInfo, 10));
            for (VexFwkOcrResultMeta.LineInfo lineInfo2 : lineInfo) {
                List<VexFwkOcrResultMeta.WordInfo> wordInfo = lineInfo2.getWordInfo();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordInfo, 10));
                for (VexFwkOcrResultMeta.WordInfo wordInfo2 : wordInfo) {
                    List<VexFwkOcrResultMeta.CharInfo> charInfo = wordInfo2.getCharInfo();
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charInfo, 10));
                    for (VexFwkOcrResultMeta.CharInfo charInfo2 : charInfo) {
                        arrayList4.add(new VexFwkOcrResult.CharInfo(charInfo2.getString(), charInfo2.getRect(), charInfo2.getPoly()));
                    }
                    arrayList3.add(new VexFwkOcrResult.WordInfo(arrayList4, wordInfo2.getRect(), wordInfo2.getPoly()));
                }
                arrayList2.add(new VexFwkOcrResult.LineInfo(arrayList3, lineInfo2.getRect(), lineInfo2.getPoly(), false, 8, null));
            }
            arrayList.add(new VexFwkOcrResult.BlockInfo(arrayList2, blockInfo.getRect(), blockInfo.getPoly(), blockInfo.getIsTabular(), blockInfo.getTranslatedText()));
        }
        return new VexFwkOcrResult(arrayList, null, false, 6, null);
    }
}
