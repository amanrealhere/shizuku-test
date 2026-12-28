package com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityExtractionResult;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityItem;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.OcrEntityExtractor;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import com.samsung.android.sdk.ocr.OCRResult;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010#\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J1\u0010(\u001a\u00020\"*\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b(\u0010)¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/ocrwrapper/OcrResultConverter;", "", "<init>", "()V", "Lcom/samsung/android/sdk/ocr/OCRResult$BlockData;", "Landroid/graphics/Rect;", "validRect", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$BlockInfo;", "toOcrResultBlockInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$BlockData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$BlockInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$LineData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$LineInfo;", "toOcrResultLineInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$LineData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$LineInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$WordData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$WordInfo;", "toOcrResultWordInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$WordData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$WordInfo;", "Lcom/samsung/android/sdk/ocr/OCRResult$CharData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$CharInfo;", "toOcrResultCharInfo", "(Lcom/samsung/android/sdk/ocr/OCRResult$CharData;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$CharInfo;", "", "Landroid/graphics/Point;", "pointArray", "getTranslatedRect", "([Landroid/graphics/Point;Landroid/graphics/Rect;)Landroid/graphics/Rect;", "getTranslatedPoly", "([Landroid/graphics/Point;Landroid/graphics/Rect;)[Landroid/graphics/Point;", "Lcom/samsung/android/sdk/ocr/OCRResult;", "Landroid/content/Context;", "context", "", "extractTextOnly", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "toOcrResult", "(Lcom/samsung/android/sdk/ocr/OCRResult;Landroid/content/Context;Landroid/graphics/Rect;Z)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "entityTypes", "withEntityInfo", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;Landroid/content/Context;Ljava/util/List;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OcrResultConverter {
    public static final OcrResultConverter INSTANCE = new OcrResultConverter();

    private OcrResultConverter() {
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

    public static /* synthetic */ OcrResult toOcrResult$default(OcrResultConverter ocrResultConverter, OCRResult oCRResult, Context context, Rect rect, boolean z9, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return ocrResultConverter.toOcrResult(oCRResult, context, rect, z9);
    }

    private final OcrResult.BlockInfo toOcrResultBlockInfo(OCRResult.BlockData blockData, Rect rect) {
        ArrayList<OCRResult.LineData> lineDataList = blockData.getLineDataList();
        AbstractC6405j.m14277e(lineDataList, "getLineDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(lineDataList, 10));
        for (OCRResult.LineData lineData : lineDataList) {
            OcrResultConverter ocrResultConverter = INSTANCE;
            AbstractC6405j.m14275c(lineData);
            arrayList.add(ocrResultConverter.toOcrResultLineInfo(lineData, rect));
        }
        Point[] rect2 = blockData.getRect();
        AbstractC6405j.m14277e(rect2, "getRect(...)");
        Rect translatedRect = getTranslatedRect(rect2, rect);
        Point[] rect3 = blockData.getRect();
        AbstractC6405j.m14277e(rect3, "getRect(...)");
        return new OcrResult.BlockInfo(arrayList, translatedRect, getTranslatedPoly(rect3, rect));
    }

    private final OcrResult.CharInfo toOcrResultCharInfo(OCRResult.CharData charData, Rect rect) {
        String text = charData.getText();
        AbstractC6405j.m14277e(text, "getText(...)");
        Point[] rect2 = charData.getRect();
        AbstractC6405j.m14277e(rect2, "getRect(...)");
        Rect translatedRect = getTranslatedRect(rect2, rect);
        Point[] rect3 = charData.getRect();
        AbstractC6405j.m14277e(rect3, "getRect(...)");
        return new OcrResult.CharInfo(text, translatedRect, getTranslatedPoly(rect3, rect));
    }

    private final OcrResult.LineInfo toOcrResultLineInfo(OCRResult.LineData lineData, Rect rect) {
        ArrayList<OCRResult.WordData> wordDataList = lineData.getWordDataList();
        AbstractC6405j.m14277e(wordDataList, "getWordDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(wordDataList, 10));
        for (OCRResult.WordData wordData : wordDataList) {
            OcrResultConverter ocrResultConverter = INSTANCE;
            AbstractC6405j.m14275c(wordData);
            arrayList.add(ocrResultConverter.toOcrResultWordInfo(wordData, rect));
        }
        Point[] rect2 = lineData.getRect();
        AbstractC6405j.m14277e(rect2, "getRect(...)");
        Rect translatedRect = getTranslatedRect(rect2, rect);
        Point[] rect3 = lineData.getRect();
        AbstractC6405j.m14277e(rect3, "getRect(...)");
        return new OcrResult.LineInfo(arrayList, translatedRect, getTranslatedPoly(rect3, rect));
    }

    private final OcrResult.WordInfo toOcrResultWordInfo(OCRResult.WordData wordData, Rect rect) {
        ArrayList<OCRResult.CharData> charDataList = wordData.getCharDataList();
        AbstractC6405j.m14277e(charDataList, "getCharDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(charDataList, 10));
        for (OCRResult.CharData charData : charDataList) {
            OcrResultConverter ocrResultConverter = INSTANCE;
            AbstractC6405j.m14275c(charData);
            arrayList.add(ocrResultConverter.toOcrResultCharInfo(charData, rect));
        }
        Point[] rect2 = wordData.getRect();
        AbstractC6405j.m14277e(rect2, "getRect(...)");
        Rect translatedRect = getTranslatedRect(rect2, rect);
        Point[] rect3 = wordData.getRect();
        AbstractC6405j.m14277e(rect3, "getRect(...)");
        return new OcrResult.WordInfo(arrayList, translatedRect, getTranslatedPoly(rect3, rect));
    }

    public final OcrResult toOcrResult(OCRResult oCRResult, Context context, Rect validRect, boolean z9) {
        AbstractC6405j.m14278f(oCRResult, "<this>");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(validRect, "validRect");
        ArrayList<OCRResult.BlockData> blockDataList = oCRResult.getBlockDataList();
        AbstractC6405j.m14277e(blockDataList, "getBlockDataList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockDataList, 10));
        for (OCRResult.BlockData blockData : blockDataList) {
            OcrResultConverter ocrResultConverter = INSTANCE;
            AbstractC6405j.m14275c(blockData);
            arrayList.add(ocrResultConverter.toOcrResultBlockInfo(blockData, validRect));
        }
        OcrResult ocrResult = new OcrResult(arrayList, null, null, 6, null);
        return z9 ? ocrResult : withEntityInfo(ocrResult, context, EntityType.INSTANCE.listOfEntityType(), validRect);
    }

    public final OcrResult withEntityInfo(OcrResult ocrResult, Context context, List<? extends EntityType> entityTypes, Rect rect) {
        AbstractC6405j.m14278f(ocrResult, "<this>");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(entityTypes, "entityTypes");
        EntityExtractionResult entityExtractionResultExtractEntity = OcrEntityExtractor.INSTANCE.extractEntity(ocrResult, entityTypes, rect, new TextClassificationHelper(context));
        List<EntityItem> items = entityExtractionResultExtractEntity.getItems();
        int i11 = 10;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(items, 10));
        for (EntityItem entityItem : items) {
            String text = entityItem.getText();
            String typeId = entityItem.getType().getTypeId();
            Rect[] rectArr = (Rect[]) entityItem.getRectList().toArray(new Rect[0]);
            Point[][] pointArr = (Point[][]) entityItem.getPolyList().toArray(new Point[0][]);
            List<Point[]> polyList = entityItem.getPolyList();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(polyList, i11));
            for (Point[] pointArr2 : polyList) {
                arrayList2.add(new OcrResult.UnderlineInfo(new PointF(pointArr2[3]), new PointF(pointArr2[2])));
            }
            arrayList.add(new OcrResult.EntityInfo(text, typeId, rectArr, pointArr, (OcrResult.UnderlineInfo[]) arrayList2.toArray(new OcrResult.UnderlineInfo[0]), entityItem.getScore(), AbstractC7333p.m15779i(entityItem.getAction())));
            i11 = 10;
        }
        return new OcrResult(ocrResult.getBlockInfoList(), AbstractC7332o.m15766x0(arrayList), entityExtractionResultExtractEntity.getLanguageTags());
    }
}
