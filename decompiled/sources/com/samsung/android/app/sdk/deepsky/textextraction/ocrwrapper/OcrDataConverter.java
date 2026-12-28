package com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityExtractionResult;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityItem;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.OcrEntityExtractor;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.ocr.OCRResult;
import com.samsung.android.settings.external.BuildConfig;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u001b*\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010#\u001a\u00020\"*\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'J+\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\u00020**\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010.\u001a\u00020-*\u00020\u0017H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u000200*\u00020\u001bH\u0002¢\u0006\u0004\b1\u00102J\u0013\u00104\u001a\u000203*\u00020\"H\u0002¢\u0006\u0004\b4\u00105J\u001b\u0010\b\u001a\u00020\u0007*\u0002062\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u00107J\u001b\u0010\f\u001a\u00020\u000b*\u0002082\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u00109J\u001d\u0010=\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u0002060:H\u0002¢\u0006\u0004\b=\u0010>J!\u0010B\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A\u0018\u00010@*\u00020?H\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020?2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010DJ\u001b\u0010\u0014\u001a\u00020\u0013*\u00020*2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010EJ\u001b\u0010\u0018\u001a\u00020\u0017*\u00020-2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010FJ\u001b\u0010\u001c\u001a\u00020\u001b*\u0002002\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010GJ)\u0010#\u001a\u00020\"*\u0002032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b#\u0010HJ\u0019\u0010K\u001a\u00020J*\u00020I2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u00020N*\u00020M2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\bO\u0010PJ\u0011\u0010R\u001a\u00020Q*\u00020J¢\u0006\u0004\bR\u0010SJ\u0011\u0010U\u001a\u00020T*\u00020J¢\u0006\u0004\bU\u0010VJ\u0019\u0010K\u001a\u00020J*\u00020T2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\bK\u0010W¨\u0006X"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/ocrwrapper/OcrDataConverter;", "", "<init>", "()V", "Lcom/samsung/android/sdk/ocr/OCRResult$TableData;", "Landroid/graphics/Rect;", "validRect", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "toOcrDataTableInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$TableData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$TableRowData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableRowInfo;", "toOcrDataTableRowInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$TableRowData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableRowInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$TableCellData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;", "toOcrDataTableCellInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$TableCellData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$BlockData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "toOcrDataBlockInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$BlockData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$LineData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;", "toOcrDataLineInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$LineData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$WordData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;", "toOcrDataWordInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$WordData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$CharData;", "", "Landroid/graphics/Point;", "wordPoly", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "toOcrDataCharInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$CharData;Landroid/graphics/Rect;[Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "pointArray", "getTranslatedRect", "([Landroid/graphics/Point;Landroid/graphics/Rect;)Landroid/graphics/Rect;", "getTranslatedPoly", "([Landroid/graphics/Point;Landroid/graphics/Rect;)[Landroid/graphics/Point;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$BlockInfo;", "toVexFwkOcrResultV2BlockInfo", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;)Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$BlockInfo;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$LineInfo;", "toVexFwkOcrResultV2LineInfo", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;)Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$LineInfo;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$WordInfo;", "toVexFwkOcrResultV2WordInfo", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;)Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$WordInfo;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$CharInfo;", "toVexFwkOcrResultV2CharInfo", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;)Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$CharInfo;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableInfo;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableInfo;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableRowInfo;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableRowInfo;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableRowInfo;", "", "tables", "", "logTableStructure", "(Ljava/util/List;)V", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableCellInfo;", "Lkotlin/Pair;", "", "spanOrNull", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableCellInfo;)Lkotlin/Pair;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableCellInfo;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$BlockInfo;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$LineInfo;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$WordInfo;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$CharInfo;Landroid/graphics/Rect;[Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "toOcrData", "(Lcom/samsung/android/sdk/ocr/OCRResult;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityExtractionResult;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "toEntityData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityExtractionResult;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "Lcom/samsung/android/imagetranslation/data/LttOcrResult;", "toLttOcrResult", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)Lcom/samsung/android/imagetranslation/data/LttOcrResult;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "toVexFwkOcrResultV2", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OcrDataConverter {
    public static final OcrDataConverter INSTANCE = new OcrDataConverter();

    private OcrDataConverter() {
    }

    private final Point[] getTranslatedPoly(Point[] pointArray, Rect validRect) {
        ArrayList arrayList = new ArrayList(pointArray.length);
        for (Point point : pointArray) {
            arrayList.add(new Point(point.x + validRect.left, point.y + validRect.top));
        }
        return (Point[]) arrayList.toArray(new Point[0]);
    }

    private final Rect getTranslatedRect(Point[] pointArray, Rect validRect) {
        if (pointArray.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = pointArray[0].x;
        int i12 = 1;
        int length = pointArray.length - 1;
        if (1 <= length) {
            int i13 = 1;
            while (true) {
                int i14 = pointArray[i13].x;
                if (i11 > i14) {
                    i11 = i14;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
            }
        }
        int i15 = i11 + validRect.left;
        if (pointArray.length == 0) {
            throw new NoSuchElementException();
        }
        int i16 = pointArray[0].y;
        int length2 = pointArray.length - 1;
        if (1 <= length2) {
            int i17 = 1;
            while (true) {
                int i18 = pointArray[i17].y;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (i17 == length2) {
                    break;
                }
                i17++;
            }
        }
        int i19 = i16 + validRect.top;
        if (pointArray.length == 0) {
            throw new NoSuchElementException();
        }
        int i21 = pointArray[0].x;
        int length3 = pointArray.length - 1;
        if (1 <= length3) {
            int i22 = 1;
            while (true) {
                int i23 = pointArray[i22].x;
                if (i21 < i23) {
                    i21 = i23;
                }
                if (i22 == length3) {
                    break;
                }
                i22++;
            }
        }
        int i24 = i21 + validRect.left;
        if (pointArray.length == 0) {
            throw new NoSuchElementException();
        }
        int i25 = pointArray[0].y;
        int length4 = pointArray.length - 1;
        if (1 <= length4) {
            while (true) {
                int i26 = pointArray[i12].y;
                if (i25 < i26) {
                    i25 = i26;
                }
                if (i12 == length4) {
                    break;
                }
                i12++;
            }
        }
        return new Rect(i15, i19, i24, i25 + validRect.top);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x011c  */
    /* JADX WARN: Code duplicated, block: B:91:0x011f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    private final void logTableStructure(List<VexFwkOcrResultV2.TableInfo> tables) {
        VexFwkOcrResultV2.TableCellInfo tableCellInfo;
        Object arrayList;
        Iterator it;
        String strM156h;
        if (tables.isEmpty()) {
            return;
        }
        Iterator<T> it2 = tables.iterator();
        do {
            if (!it2.hasNext()) {
                tableCellInfo = null;
                break;
            }
            Iterator<T> it3 = ((VexFwkOcrResultV2.TableInfo) it2.next()).getTableRowInfoList().iterator();
            do {
                if (!it3.hasNext()) {
                    tableCellInfo = null;
                    break;
                }
                tableCellInfo = (VexFwkOcrResultV2.TableCellInfo) AbstractC7332o.m15722J(((VexFwkOcrResultV2.TableRowInfo) it3.next()).getTableCellInfoList());
            } while (tableCellInfo == null);
        } while (tableCellInfo == null);
        boolean z9 = tableCellInfo == null || spanOrNull(tableCellInfo) != null;
        if (!z9) {
            LibLogger.m5345w("OcrDataConverter", "table cell spans unavailable, every cell is treated as 1x1");
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(tables, 10));
        Iterator it4 = tables.iterator();
        int i11 = 0;
        while (it4.hasNext()) {
            Object next = it4.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            List<VexFwkOcrResultV2.TableRowInfo> tableRowInfoList = ((VexFwkOcrResultV2.TableInfo) next).getTableRowInfoList();
            if (z9) {
                arrayList = new ArrayList();
                int i13 = 0;
                for (Object obj : tableRowInfoList) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    List<VexFwkOcrResultV2.TableCellInfo> tableCellInfoList = ((VexFwkOcrResultV2.TableRowInfo) obj).getTableCellInfoList();
                    ArrayList arrayList3 = new ArrayList();
                    int i15 = 0;
                    for (Object obj2 : tableCellInfoList) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        boolean z11 = z9;
                        Pair pairSpanOrNull = INSTANCE.spanOrNull((VexFwkOcrResultV2.TableCellInfo) obj2);
                        if (pairSpanOrNull != null) {
                            it = it4;
                            Pair pair = (((Number) pairSpanOrNull.f28131a).intValue() > 1 || ((Number) pairSpanOrNull.f28132b).intValue() > 1) ? pairSpanOrNull : null;
                            strM156h = pair != null ? AbstractC0073a.m156h(((Number) pair.f28131a).intValue(), ((Number) pair.f28132b).intValue(), "x", AbstractC2834b.m8502s("(r", ",i", ") ", i13, i15)) : null;
                            if (strM156h != null) {
                                arrayList3.add(strM156h);
                            }
                            z9 = z11;
                            it4 = it;
                            i15 = i16;
                            tableRowInfoList = tableRowInfoList;
                        } else {
                            it = it4;
                        }
                        if (strM156h != null) {
                            arrayList3.add(strM156h);
                        }
                        z9 = z11;
                        it4 = it;
                        i15 = i16;
                        tableRowInfoList = tableRowInfoList;
                    }
                    AbstractC7337t.m15788r(arrayList, arrayList3);
                    i13 = i14;
                }
            } else {
                arrayList = "unavailable";
            }
            boolean z12 = z9;
            Iterator it5 = it4;
            List<VexFwkOcrResultV2.TableRowInfo> list = tableRowInfoList;
            int size = list.size();
            Iterator<T> it6 = list.iterator();
            int size2 = 0;
            while (it6.hasNext()) {
                size2 += ((VexFwkOcrResultV2.TableRowInfo) it6.next()).getTableCellInfoList().size();
            }
            StringBuilder sbM8502s = AbstractC2834b.m8502s("t", " rows=", " cells=", i11, size);
            sbM8502s.append(size2);
            sbM8502s.append(" merged=");
            sbM8502s.append(arrayList);
            arrayList2.add(sbM8502s.toString());
            z9 = z12;
            i11 = i12;
            it4 = it5;
        }
        LibLogger.m5344i("OcrDataConverter", "tables=" + tables.size() + " " + arrayList2);
    }

    private final Pair spanOrNull(VexFwkOcrResultV2.TableCellInfo tableCellInfo) {
        Object objM20541a;
        try {
            objM20541a = new Pair(Integer.valueOf(tableCellInfo.getRowSpan()), Integer.valueOf(tableCellInfo.getColSpan()));
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (Pair) objM20541a;
    }

    private final OcrData.BlockInfo toOcrDataBlockInfo(OCRResult.BlockData blockData, Rect rect) {
        ArrayList<OCRResult.LineData> lineDataList = blockData.getLineDataList();
        AbstractC6405j.m14277e(lineDataList, "getLineDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(lineDataList, 10));
        for (OCRResult.LineData lineData : lineDataList) {
            OcrDataConverter ocrDataConverter = INSTANCE;
            AbstractC6405j.m14275c(lineData);
            arrayList.add(ocrDataConverter.toOcrDataLineInfo(lineData, rect));
        }
        Point[] rect2 = blockData.getRect();
        AbstractC6405j.m14277e(rect2, "getRect(...)");
        Rect translatedRect = getTranslatedRect(rect2, rect);
        Point[] rect3 = blockData.getRect();
        AbstractC6405j.m14277e(rect3, "getRect(...)");
        return new OcrData.BlockInfo(arrayList, translatedRect, getTranslatedPoly(rect3, rect), blockData.isTabular());
    }

    private final OcrData.CharInfo toOcrDataCharInfo(OCRResult.CharData charData, Rect rect, Point[] pointArr) {
        Point[] rect2 = charData.getRect();
        AbstractC6405j.m14277e(rect2, "getRect(...)");
        Point[] translatedPoly = getTranslatedPoly(rect2, rect);
        Point[] rect3 = charData.getRect();
        AbstractC6405j.m14277e(rect3, "getRect(...)");
        Rect translatedRect = getTranslatedRect(rect3, rect);
        Point[] pointArrSanitizeCharPoly = OcrEntityExtractor.INSTANCE.sanitizeCharPoly(translatedPoly, pointArr, PointUtil.INSTANCE.getRectContainingPoly(pointArr));
        String text = charData.getText();
        AbstractC6405j.m14277e(text, "getText(...)");
        return new OcrData.CharInfo(text, translatedRect, pointArrSanitizeCharPoly);
    }

    private final OcrData.LineInfo toOcrDataLineInfo(OCRResult.LineData lineData, Rect rect) {
        ArrayList<OCRResult.WordData> wordDataList = lineData.getWordDataList();
        AbstractC6405j.m14277e(wordDataList, "getWordDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(wordDataList, 10));
        for (OCRResult.WordData wordData : wordDataList) {
            OcrDataConverter ocrDataConverter = INSTANCE;
            AbstractC6405j.m14275c(wordData);
            arrayList.add(ocrDataConverter.toOcrDataWordInfo(wordData, rect));
        }
        Point[] rect2 = lineData.getRect();
        AbstractC6405j.m14277e(rect2, "getRect(...)");
        Rect translatedRect = getTranslatedRect(rect2, rect);
        Point[] rect3 = lineData.getRect();
        AbstractC6405j.m14277e(rect3, "getRect(...)");
        return new OcrData.LineInfo(arrayList, translatedRect, getTranslatedPoly(rect3, rect), lineData.isCurved());
    }

    private final OcrData.TableCellInfo toOcrDataTableCellInfo(OCRResult.TableCellData tableCellData, Rect rect) {
        String cellText = tableCellData.getCellText();
        AbstractC6405j.m14277e(cellText, "getCellText(...)");
        Point[] cellRect = tableCellData.getCellRect();
        AbstractC6405j.m14277e(cellRect, "getCellRect(...)");
        Rect translatedRect = getTranslatedRect(cellRect, rect);
        Point[] cellRect2 = tableCellData.getCellRect();
        AbstractC6405j.m14277e(cellRect2, "getCellRect(...)");
        return new OcrData.TableCellInfo(cellText, translatedRect, getTranslatedPoly(cellRect2, rect), 0, 0, 24, null);
    }

    private final OcrData.TableInfo toOcrDataTableInfo(OCRResult.TableData tableData, Rect rect) {
        ArrayList<OCRResult.TableRowData> rowDataList = tableData.getRowDataList();
        AbstractC6405j.m14277e(rowDataList, "getRowDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(rowDataList, 10));
        for (OCRResult.TableRowData tableRowData : rowDataList) {
            OcrDataConverter ocrDataConverter = INSTANCE;
            AbstractC6405j.m14275c(tableRowData);
            arrayList.add(ocrDataConverter.toOcrDataTableRowInfo(tableRowData, rect));
        }
        Point[] tableRect = tableData.getTableRect();
        AbstractC6405j.m14277e(tableRect, "getTableRect(...)");
        Rect translatedRect = getTranslatedRect(tableRect, rect);
        Point[] tableRect2 = tableData.getTableRect();
        AbstractC6405j.m14277e(tableRect2, "getTableRect(...)");
        return new OcrData.TableInfo(arrayList, translatedRect, getTranslatedPoly(tableRect2, rect));
    }

    private final OcrData.TableRowInfo toOcrDataTableRowInfo(OCRResult.TableRowData tableRowData, Rect rect) {
        ArrayList<OCRResult.TableCellData> cellDataList = tableRowData.getCellDataList();
        AbstractC6405j.m14277e(cellDataList, "getCellDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(cellDataList, 10));
        for (OCRResult.TableCellData tableCellData : cellDataList) {
            OcrDataConverter ocrDataConverter = INSTANCE;
            AbstractC6405j.m14275c(tableCellData);
            arrayList.add(ocrDataConverter.toOcrDataTableCellInfo(tableCellData, rect));
        }
        return new OcrData.TableRowInfo(arrayList);
    }

    private final OcrData.WordInfo toOcrDataWordInfo(OCRResult.WordData wordData, Rect rect) {
        Point[] poly = wordData.getPoly();
        AbstractC6405j.m14277e(poly, "getPoly(...)");
        Point[] translatedPoly = getTranslatedPoly(poly, rect);
        ArrayList<OCRResult.CharData> charDataList = wordData.getCharDataList();
        AbstractC6405j.m14277e(charDataList, "getCharDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(charDataList, 10));
        for (OCRResult.CharData charData : charDataList) {
            OcrDataConverter ocrDataConverter = INSTANCE;
            AbstractC6405j.m14275c(charData);
            arrayList.add(ocrDataConverter.toOcrDataCharInfo(charData, rect, translatedPoly));
        }
        Point[] rect2 = wordData.getRect();
        AbstractC6405j.m14277e(rect2, "getRect(...)");
        Rect translatedRect = getTranslatedRect(rect2, rect);
        Point[] rect3 = wordData.getRect();
        AbstractC6405j.m14277e(rect3, "getRect(...)");
        return new OcrData.WordInfo(arrayList, translatedRect, getTranslatedPoly(rect3, rect), translatedPoly);
    }

    private final VexFwkOcrResultV2.BlockInfo toVexFwkOcrResultV2BlockInfo(OcrData.BlockInfo blockInfo) {
        List<OcrData.LineInfo> lineList = blockInfo.getLineList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(lineList, 10));
        Iterator<T> it = lineList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toVexFwkOcrResultV2LineInfo((OcrData.LineInfo) it.next()));
        }
        return new VexFwkOcrResultV2.BlockInfo(arrayList, blockInfo.getPoly(), blockInfo.getIsTabular(), 0.0f);
    }

    private final VexFwkOcrResultV2.CharInfo toVexFwkOcrResultV2CharInfo(OcrData.CharInfo charInfo) {
        return new VexFwkOcrResultV2.CharInfo(charInfo.getText(), charInfo.getPoly(), 0.0f);
    }

    private final VexFwkOcrResultV2.LineInfo toVexFwkOcrResultV2LineInfo(OcrData.LineInfo lineInfo) {
        List<OcrData.WordInfo> wordList = lineInfo.getWordList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(wordList, 10));
        Iterator<T> it = wordList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toVexFwkOcrResultV2WordInfo((OcrData.WordInfo) it.next()));
        }
        return new VexFwkOcrResultV2.LineInfo(arrayList, lineInfo.getPoly(), lineInfo.getIsCurved(), 0.0f);
    }

    private final VexFwkOcrResultV2.WordInfo toVexFwkOcrResultV2WordInfo(OcrData.WordInfo wordInfo) {
        List<OcrData.CharInfo> charList = wordInfo.getCharList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(charList, 10));
        Iterator<T> it = charList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toVexFwkOcrResultV2CharInfo((OcrData.CharInfo) it.next()));
        }
        return new VexFwkOcrResultV2.WordInfo(arrayList, wordInfo.getPoly(), wordInfo.getCurvedPoly(), 0.0f);
    }

    public final EntityData toEntityData(EntityExtractionResult entityExtractionResult, Rect validRect) {
        AbstractC6405j.m14278f(entityExtractionResult, "<this>");
        AbstractC6405j.m14278f(validRect, "validRect");
        List<EntityItem> items = entityExtractionResult.getItems();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(items, 10));
        for (EntityItem entityItem : items) {
            String text = entityItem.getText();
            String typeId = entityItem.getType().getTypeId();
            List<Rect> rectList = entityItem.getRectList();
            List<Point[]> polyList = entityItem.getPolyList();
            List<Point[]> polyList2 = entityItem.getPolyList();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(polyList2, 10));
            for (Point[] pointArr : polyList2) {
                arrayList2.add(new EntityData.UnderlineInfo(new PointF(pointArr[3]), new PointF(pointArr[2])));
            }
            arrayList.add(new EntityData.EntityInfo(text, typeId, rectList, polyList, arrayList2, entityItem.getScore(), entityItem.getAction(), entityItem.getActionId(), entityItem.getStartIndex(), entityItem.getEndIndex()));
        }
        return new EntityData(arrayList, validRect);
    }

    public final LttOcrResult toLttOcrResult(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "<this>");
        ArrayList arrayList = new ArrayList();
        for (OcrData.BlockInfo blockInfo : ocrData.getBlockList()) {
            ArrayList arrayList2 = new ArrayList();
            for (OcrData.LineInfo lineInfo : blockInfo.getLineList()) {
                ArrayList arrayList3 = new ArrayList();
                for (OcrData.WordInfo wordInfo : lineInfo.getWordList()) {
                    ArrayList arrayList4 = new ArrayList();
                    for (OcrData.CharInfo charInfo : wordInfo.getCharList()) {
                        arrayList4.add(new LttOcrResult.CharInfo(charInfo.getText(), charInfo.getRect(), charInfo.getPoly()));
                    }
                    arrayList4.add(new LttOcrResult.CharInfo(" ", null, null));
                    arrayList3.add(new LttOcrResult.WordInfo(arrayList4, wordInfo.getRect(), wordInfo.getPoly(), ""));
                }
                arrayList2.add(new LttOcrResult.LineInfo(arrayList3, lineInfo.getRect(), lineInfo.getPoly(), ""));
            }
            arrayList.add(new LttOcrResult.BlockInfo(arrayList2, blockInfo.getRect(), blockInfo.getPoly(), "", blockInfo.getIsTabular()));
        }
        return new LttOcrResult(arrayList, C7339v.f30921a);
    }

    public final OcrData toOcrData(OCRResult oCRResult, Rect validRect) {
        AbstractC6405j.m14278f(oCRResult, "<this>");
        AbstractC6405j.m14278f(validRect, "validRect");
        ArrayList<OCRResult.BlockData> blockDataList = oCRResult.getBlockDataList();
        AbstractC6405j.m14277e(blockDataList, "getBlockDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockDataList, 10));
        for (OCRResult.BlockData blockData : blockDataList) {
            OcrDataConverter ocrDataConverter = INSTANCE;
            AbstractC6405j.m14275c(blockData);
            arrayList.add(ocrDataConverter.toOcrDataBlockInfo(blockData, validRect));
        }
        ArrayList<OCRResult.TableData> tableDataList = oCRResult.getTableDataList();
        AbstractC6405j.m14277e(tableDataList, "getTableDataList(...)");
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(tableDataList, 10));
        for (OCRResult.TableData tableData : tableDataList) {
            OcrDataConverter ocrDataConverter2 = INSTANCE;
            AbstractC6405j.m14275c(tableData);
            arrayList2.add(ocrDataConverter2.toOcrDataTableInfo(tableData, validRect));
        }
        return new OcrData(BuildConfig.VERSION_NAME, arrayList, validRect, arrayList2);
    }

    public final VexFwkOcrResultV2 toVexFwkOcrResultV2(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "<this>");
        List<OcrData.BlockInfo> blockList = ocrData.getBlockList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockList, 10));
        Iterator<T> it = blockList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toVexFwkOcrResultV2BlockInfo((OcrData.BlockInfo) it.next()));
        }
        return new VexFwkOcrResultV2(arrayList, C7339v.f30921a, false);
    }

    private final OcrData.TableCellInfo toOcrDataTableCellInfo(VexFwkOcrResultV2.TableCellInfo tableCellInfo, Rect rect) {
        Pair pairSpanOrNull = spanOrNull(tableCellInfo);
        if (pairSpanOrNull == null) {
            pairSpanOrNull = new Pair(1, 1);
        }
        return new OcrData.TableCellInfo(tableCellInfo.getCellText(), getTranslatedRect(tableCellInfo.getCellBoundary(), rect), getTranslatedPoly(tableCellInfo.getCellBoundary(), rect), ((Number) pairSpanOrNull.f28131a).intValue(), ((Number) pairSpanOrNull.f28132b).intValue());
    }

    private final OcrData.CharInfo toOcrDataCharInfo(VexFwkOcrResultV2.CharInfo charInfo, Rect rect, Point[] pointArr) {
        Point[] translatedPoly = getTranslatedPoly(charInfo.getRect(), rect);
        Rect translatedRect = getTranslatedRect(charInfo.getRect(), rect);
        Point[] pointArrSanitizeCharPoly = OcrEntityExtractor.INSTANCE.sanitizeCharPoly(translatedPoly, pointArr, PointUtil.INSTANCE.getRectContainingPoly(pointArr));
        String string = charInfo.getString();
        if (string == null) {
            string = "";
        }
        return new OcrData.CharInfo(string, translatedRect, pointArrSanitizeCharPoly);
    }

    private final OcrData.TableRowInfo toOcrDataTableRowInfo(VexFwkOcrResultV2.TableRowInfo tableRowInfo, Rect rect) {
        List<VexFwkOcrResultV2.TableCellInfo> tableCellInfoList = tableRowInfo.getTableCellInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(tableCellInfoList, 10));
        Iterator<T> it = tableCellInfoList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toOcrDataTableCellInfo((VexFwkOcrResultV2.TableCellInfo) it.next(), rect));
        }
        return new OcrData.TableRowInfo(arrayList);
    }

    private final OcrData.TableInfo toOcrDataTableInfo(VexFwkOcrResultV2.TableInfo tableInfo, Rect rect) {
        List<VexFwkOcrResultV2.TableRowInfo> tableRowInfoList = tableInfo.getTableRowInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(tableRowInfoList, 10));
        Iterator<T> it = tableRowInfoList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toOcrDataTableRowInfo((VexFwkOcrResultV2.TableRowInfo) it.next(), rect));
        }
        return new OcrData.TableInfo(arrayList, getTranslatedRect(tableInfo.getTableBoundary(), rect), getTranslatedPoly(tableInfo.getTableBoundary(), rect));
    }

    private final OcrData.BlockInfo toOcrDataBlockInfo(VexFwkOcrResultV2.BlockInfo blockInfo, Rect rect) {
        List<VexFwkOcrResultV2.LineInfo> lineInfoList = blockInfo.getLineInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(lineInfoList, 10));
        Iterator<T> it = lineInfoList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toOcrDataLineInfo((VexFwkOcrResultV2.LineInfo) it.next(), rect));
        }
        return new OcrData.BlockInfo(arrayList, getTranslatedRect(blockInfo.getRect(), rect), getTranslatedPoly(blockInfo.getRect(), rect), blockInfo.getIsTabular());
    }

    private final OcrData.LineInfo toOcrDataLineInfo(VexFwkOcrResultV2.LineInfo lineInfo, Rect rect) {
        List<VexFwkOcrResultV2.WordInfo> wordInfoList = lineInfo.getWordInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(wordInfoList, 10));
        Iterator<T> it = wordInfoList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toOcrDataWordInfo((VexFwkOcrResultV2.WordInfo) it.next(), rect));
        }
        return new OcrData.LineInfo(arrayList, getTranslatedRect(lineInfo.getRect(), rect), getTranslatedPoly(lineInfo.getRect(), rect), lineInfo.getIsCurved());
    }

    private final OcrData.WordInfo toOcrDataWordInfo(VexFwkOcrResultV2.WordInfo wordInfo, Rect rect) {
        Point[] translatedPoly = getTranslatedPoly(wordInfo.getPoly(), rect);
        List<VexFwkOcrResultV2.CharInfo> charInfoList = wordInfo.getCharInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(charInfoList, 10));
        Iterator<T> it = charInfoList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toOcrDataCharInfo((VexFwkOcrResultV2.CharInfo) it.next(), rect, translatedPoly));
        }
        return new OcrData.WordInfo(arrayList, getTranslatedRect(wordInfo.getRect(), rect), getTranslatedPoly(wordInfo.getRect(), rect), translatedPoly);
    }

    public final OcrData toOcrData(VexFwkOcrResultV2 vexFwkOcrResultV2, Rect validRect) {
        AbstractC6405j.m14278f(vexFwkOcrResultV2, "<this>");
        AbstractC6405j.m14278f(validRect, "validRect");
        logTableStructure(vexFwkOcrResultV2.getTableInfoList());
        List<VexFwkOcrResultV2.BlockInfo> blockInfoList = vexFwkOcrResultV2.getBlockInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
        Iterator<T> it = blockInfoList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toOcrDataBlockInfo((VexFwkOcrResultV2.BlockInfo) it.next(), validRect));
        }
        List<VexFwkOcrResultV2.TableInfo> tableInfoList = vexFwkOcrResultV2.getTableInfoList();
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
        Iterator<T> it2 = tableInfoList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(INSTANCE.toOcrDataTableInfo((VexFwkOcrResultV2.TableInfo) it2.next(), validRect));
        }
        return new OcrData(BuildConfig.VERSION_NAME, arrayList, validRect, arrayList2);
    }
}
