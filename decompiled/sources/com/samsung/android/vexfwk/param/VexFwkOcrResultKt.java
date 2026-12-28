package com.samsung.android.vexfwk.param;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0002H\u0002\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0002\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¨\u0006\u000b"}, m14256d2 = {"toResultMeta", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "getCurvedList", "", "", "toAdditionalMeta", "Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta;", "updateAdditionalMeta", "", "additionalMeta", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkOcrResultKt {
    private static final List<Boolean> getCurvedList(VexFwkOcrResult vexFwkOcrResult) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = vexFwkOcrResult.getBlockInfoList().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((VexFwkOcrResult.BlockInfo) it.next()).getLineInfo().iterator();
            while (it2.hasNext()) {
                arrayList.add(Boolean.valueOf(((VexFwkOcrResult.LineInfo) it2.next()).getIsCurved()));
            }
        }
        return arrayList;
    }

    public static final VexFwkOcrAdditionalMeta toAdditionalMeta(VexFwkOcrResult vexFwkOcrResult) {
        AbstractC6405j.m14278f(vexFwkOcrResult, "<this>");
        List<VexFwkOcrResult.TableInfo> tableInfoList = vexFwkOcrResult.getTableInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
        for (VexFwkOcrResult.TableInfo tableInfo : tableInfoList) {
            List<VexFwkOcrResult.TableRowInfo> tableRowInfo = tableInfo.getTableRowInfo();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(tableRowInfo, 10));
            Iterator<T> it = tableRowInfo.iterator();
            while (it.hasNext()) {
                List<VexFwkOcrResult.TableCellInfo> tableCellInfo = ((VexFwkOcrResult.TableRowInfo) it.next()).getTableCellInfo();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(tableCellInfo, 10));
                for (VexFwkOcrResult.TableCellInfo tableCellInfo2 : tableCellInfo) {
                    arrayList3.add(new VexFwkOcrAdditionalMeta.TableCellInfo(tableCellInfo2.getCellBoundary(), tableCellInfo2.getCellText()));
                }
                arrayList2.add(new VexFwkOcrAdditionalMeta.TableRowInfo(arrayList3));
            }
            arrayList.add(new VexFwkOcrAdditionalMeta.TableInfo(arrayList2, tableInfo.getTableBoundary()));
        }
        return new VexFwkOcrAdditionalMeta(arrayList, getCurvedList(vexFwkOcrResult), vexFwkOcrResult.getIsHandwrittenResult());
    }

    public static final VexFwkOcrResultMeta toResultMeta(VexFwkOcrResult vexFwkOcrResult) {
        AbstractC6405j.m14278f(vexFwkOcrResult, "<this>");
        List<VexFwkOcrResult.BlockInfo> blockInfoList = vexFwkOcrResult.getBlockInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
        for (VexFwkOcrResult.BlockInfo blockInfo : blockInfoList) {
            List<VexFwkOcrResult.LineInfo> lineInfo = blockInfo.getLineInfo();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineInfo, 10));
            for (VexFwkOcrResult.LineInfo lineInfo2 : lineInfo) {
                List<VexFwkOcrResult.WordInfo> wordInfo = lineInfo2.getWordInfo();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordInfo, 10));
                for (VexFwkOcrResult.WordInfo wordInfo2 : wordInfo) {
                    List<VexFwkOcrResult.CharInfo> charInfo = wordInfo2.getCharInfo();
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charInfo, 10));
                    for (VexFwkOcrResult.CharInfo charInfo2 : charInfo) {
                        arrayList4.add(new VexFwkOcrResultMeta.CharInfo(charInfo2.getString(), charInfo2.getRect(), charInfo2.getPoly()));
                    }
                    arrayList3.add(new VexFwkOcrResultMeta.WordInfo(arrayList4, wordInfo2.getRect(), wordInfo2.getPoly()));
                }
                arrayList2.add(new VexFwkOcrResultMeta.LineInfo(arrayList3, lineInfo2.getRect(), lineInfo2.getPoly()));
            }
            arrayList.add(new VexFwkOcrResultMeta.BlockInfo(arrayList2, blockInfo.getRect(), blockInfo.getPoly(), blockInfo.getIsTabular(), blockInfo.getTranslatedText()));
        }
        return new VexFwkOcrResultMeta(arrayList);
    }

    public static final void updateAdditionalMeta(VexFwkOcrResult vexFwkOcrResult, VexFwkOcrAdditionalMeta additionalMeta) {
        AbstractC6405j.m14278f(vexFwkOcrResult, "<this>");
        AbstractC6405j.m14278f(additionalMeta, "additionalMeta");
        List<VexFwkOcrAdditionalMeta.TableInfo> tableInfoList = additionalMeta.getTableInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
        for (VexFwkOcrAdditionalMeta.TableInfo tableInfo : tableInfoList) {
            List<VexFwkOcrAdditionalMeta.TableRowInfo> tableRowInfo = tableInfo.getTableRowInfo();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(tableRowInfo, 10));
            Iterator<T> it = tableRowInfo.iterator();
            while (it.hasNext()) {
                List<VexFwkOcrAdditionalMeta.TableCellInfo> tableCellInfo = ((VexFwkOcrAdditionalMeta.TableRowInfo) it.next()).getTableCellInfo();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(tableCellInfo, 10));
                for (VexFwkOcrAdditionalMeta.TableCellInfo tableCellInfo2 : tableCellInfo) {
                    arrayList3.add(new VexFwkOcrResult.TableCellInfo(tableCellInfo2.getCellBoundary(), tableCellInfo2.getCellText()));
                }
                arrayList2.add(new VexFwkOcrResult.TableRowInfo(arrayList3));
            }
            arrayList.add(new VexFwkOcrResult.TableInfo(arrayList2, tableInfo.getTableBoundary()));
        }
        vexFwkOcrResult.setTableInfoList(arrayList);
        Iterator<Boolean> it2 = additionalMeta.getLineCurveInfo().iterator();
        Iterator<T> it3 = vexFwkOcrResult.getBlockInfoList().iterator();
        while (it3.hasNext()) {
            Iterator<T> it4 = ((VexFwkOcrResult.BlockInfo) it3.next()).getLineInfo().iterator();
            while (it4.hasNext()) {
                ((VexFwkOcrResult.LineInfo) it4.next()).setCurved(it2.next().booleanValue());
            }
        }
    }
}
