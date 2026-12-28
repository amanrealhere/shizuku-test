package com.samsung.android.vexfwk.param;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.vexfwk.extensions.RectKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001\u001a\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, m14256d2 = {"toV2", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "toV1", "convertPointsToRect", "Landroid/graphics/Rect;", "points", "", "Landroid/graphics/Point;", "([Landroid/graphics/Point;)Landroid/graphics/Rect;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkOcrResultConverterKt {
    private static final Rect convertPointsToRect(Point[] pointArr) {
        if (pointArr.length == 0) {
            return new Rect();
        }
        if (pointArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = pointArr[0].x;
        int i12 = 1;
        int length = pointArr.length - 1;
        if (1 <= length) {
            int i13 = 1;
            while (true) {
                int i14 = pointArr[i13].x;
                if (i11 > i14) {
                    i11 = i14;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
            }
        }
        if (pointArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i15 = pointArr[0].x;
        int length2 = pointArr.length - 1;
        if (1 <= length2) {
            int i16 = 1;
            while (true) {
                int i17 = pointArr[i16].x;
                if (i15 < i17) {
                    i15 = i17;
                }
                if (i16 == length2) {
                    break;
                }
                i16++;
            }
        }
        if (pointArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i18 = pointArr[0].y;
        int length3 = pointArr.length - 1;
        if (1 <= length3) {
            int i19 = 1;
            while (true) {
                int i21 = pointArr[i19].y;
                if (i18 > i21) {
                    i18 = i21;
                }
                if (i19 == length3) {
                    break;
                }
                i19++;
            }
        }
        if (pointArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i22 = pointArr[0].y;
        int length4 = pointArr.length - 1;
        if (1 <= length4) {
            while (true) {
                int i23 = pointArr[i12].y;
                if (i22 < i23) {
                    i22 = i23;
                }
                if (i12 == length4) {
                    break;
                }
                i12++;
            }
        }
        return new Rect(i11, i18, i15, i22);
    }

    public static final VexFwkOcrResult toV1(VexFwkOcrResultV2 vexFwkOcrResultV2) {
        AbstractC6405j.m14278f(vexFwkOcrResultV2, "<this>");
        List<VexFwkOcrResultV2.BlockInfo> blockInfoList = vexFwkOcrResultV2.getBlockInfoList();
        int i11 = 10;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
        Iterator it = blockInfoList.iterator();
        while (it.hasNext()) {
            VexFwkOcrResultV2.BlockInfo blockInfo = (VexFwkOcrResultV2.BlockInfo) it.next();
            List<VexFwkOcrResultV2.LineInfo> lineInfoList = blockInfo.getLineInfoList();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineInfoList, i11));
            for (VexFwkOcrResultV2.LineInfo lineInfo : lineInfoList) {
                List<VexFwkOcrResultV2.WordInfo> wordInfoList = lineInfo.getWordInfoList();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordInfoList, i11));
                for (VexFwkOcrResultV2.WordInfo wordInfo : wordInfoList) {
                    List<VexFwkOcrResultV2.CharInfo> charInfoList = wordInfo.getCharInfoList();
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charInfoList, i11));
                    for (VexFwkOcrResultV2.CharInfo charInfo : charInfoList) {
                        String string = charInfo.getString();
                        Iterator it2 = it;
                        Rect rectConvertPointsToRect = convertPointsToRect(charInfo.getRect());
                        Point[] rect = charInfo.getRect();
                        Object[] objArrCopyOf = Arrays.copyOf(rect, rect.length);
                        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                        arrayList4.add(new VexFwkOcrResult.CharInfo(string, rectConvertPointsToRect, (Point[]) objArrCopyOf));
                        it = it2;
                    }
                    Rect rectConvertPointsToRect2 = convertPointsToRect(wordInfo.getRect());
                    Point[] rect2 = wordInfo.getRect();
                    Object[] objArrCopyOf2 = Arrays.copyOf(rect2, rect2.length);
                    AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(...)");
                    arrayList3.add(new VexFwkOcrResult.WordInfo(arrayList4, rectConvertPointsToRect2, (Point[]) objArrCopyOf2));
                    i11 = 10;
                    it = it;
                }
                Rect rectConvertPointsToRect3 = convertPointsToRect(lineInfo.getRect());
                Point[] rect3 = lineInfo.getRect();
                Object[] objArrCopyOf3 = Arrays.copyOf(rect3, rect3.length);
                AbstractC6405j.m14277e(objArrCopyOf3, "copyOf(...)");
                arrayList2.add(new VexFwkOcrResult.LineInfo(arrayList3, rectConvertPointsToRect3, (Point[]) objArrCopyOf3, lineInfo.getIsCurved()));
                i11 = 10;
                it = it;
            }
            Iterator it3 = it;
            Rect rectConvertPointsToRect4 = convertPointsToRect(blockInfo.getRect());
            Point[] rect4 = blockInfo.getRect();
            Object[] objArrCopyOf4 = Arrays.copyOf(rect4, rect4.length);
            AbstractC6405j.m14277e(objArrCopyOf4, "copyOf(...)");
            arrayList.add(new VexFwkOcrResult.BlockInfo(arrayList2, rectConvertPointsToRect4, (Point[]) objArrCopyOf4, blockInfo.getIsTabular(), ""));
            i11 = 10;
            it = it3;
        }
        List<VexFwkOcrResultV2.TableInfo> tableInfoList = vexFwkOcrResultV2.getTableInfoList();
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
        for (VexFwkOcrResultV2.TableInfo tableInfo : tableInfoList) {
            List<VexFwkOcrResultV2.TableRowInfo> tableRowInfoList = tableInfo.getTableRowInfoList();
            ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(tableRowInfoList, 10));
            Iterator<T> it4 = tableRowInfoList.iterator();
            while (it4.hasNext()) {
                List<VexFwkOcrResultV2.TableCellInfo> tableCellInfoList = ((VexFwkOcrResultV2.TableRowInfo) it4.next()).getTableCellInfoList();
                ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(tableCellInfoList, 10));
                for (VexFwkOcrResultV2.TableCellInfo tableCellInfo : tableCellInfoList) {
                    arrayList7.add(new VexFwkOcrResult.TableCellInfo(convertPointsToRect(tableCellInfo.getCellBoundary()), tableCellInfo.getCellText()));
                }
                arrayList6.add(new VexFwkOcrResult.TableRowInfo(arrayList7));
            }
            arrayList5.add(new VexFwkOcrResult.TableInfo(arrayList6, convertPointsToRect(tableInfo.getTableBoundary())));
        }
        return new VexFwkOcrResult(arrayList, arrayList5, vexFwkOcrResultV2.getIsHandwrittenResult());
    }

    public static final VexFwkOcrResultV2 toV2(VexFwkOcrResult vexFwkOcrResult) {
        AbstractC6405j.m14278f(vexFwkOcrResult, "<this>");
        List<VexFwkOcrResult.BlockInfo> blockInfoList = vexFwkOcrResult.getBlockInfoList();
        int i11 = 10;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
        for (VexFwkOcrResult.BlockInfo blockInfo : blockInfoList) {
            List<VexFwkOcrResult.LineInfo> lineInfo = blockInfo.getLineInfo();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineInfo, i11));
            for (VexFwkOcrResult.LineInfo lineInfo2 : lineInfo) {
                List<VexFwkOcrResult.WordInfo> wordInfo = lineInfo2.getWordInfo();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordInfo, i11));
                for (VexFwkOcrResult.WordInfo wordInfo2 : wordInfo) {
                    List<VexFwkOcrResult.CharInfo> charInfo = wordInfo2.getCharInfo();
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charInfo, i11));
                    for (VexFwkOcrResult.CharInfo charInfo2 : charInfo) {
                        arrayList4.add(new VexFwkOcrResultV2.CharInfo(charInfo2.getString(), charInfo2.getPoly(), 0.0f));
                    }
                    arrayList3.add(new VexFwkOcrResultV2.WordInfo(arrayList4, wordInfo2.getPoly(), wordInfo2.getPoly(), 0.0f));
                    i11 = 10;
                }
                arrayList2.add(new VexFwkOcrResultV2.LineInfo(arrayList3, lineInfo2.getPoly(), lineInfo2.getIsCurved(), 0.0f));
                i11 = 10;
            }
            arrayList.add(new VexFwkOcrResultV2.BlockInfo(arrayList2, blockInfo.getPoly(), blockInfo.getIsTabular(), 0.0f));
            i11 = 10;
        }
        List<VexFwkOcrResult.TableInfo> tableInfoList = vexFwkOcrResult.getTableInfoList();
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
        for (VexFwkOcrResult.TableInfo tableInfo : tableInfoList) {
            List<VexFwkOcrResult.TableRowInfo> tableRowInfo = tableInfo.getTableRowInfo();
            ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(tableRowInfo, 10));
            Iterator<T> it = tableRowInfo.iterator();
            while (it.hasNext()) {
                List<VexFwkOcrResult.TableCellInfo> tableCellInfo = ((VexFwkOcrResult.TableRowInfo) it.next()).getTableCellInfo();
                ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(tableCellInfo, 10));
                for (VexFwkOcrResult.TableCellInfo tableCellInfo2 : tableCellInfo) {
                    arrayList7.add(new VexFwkOcrResultV2.TableCellInfo(RectKt.toArrayOfPoints(tableCellInfo2.getCellBoundary()), tableCellInfo2.getCellText(), 0.0f, 0, 0, 24, null));
                }
                arrayList6.add(new VexFwkOcrResultV2.TableRowInfo(arrayList7, 0.0f));
            }
            arrayList5.add(new VexFwkOcrResultV2.TableInfo(arrayList6, RectKt.toArrayOfPoints(tableInfo.getTableBoundary()), 0.0f));
        }
        return new VexFwkOcrResultV2(arrayList, arrayList5, vexFwkOcrResult.getIsHandwrittenResult());
    }
}
