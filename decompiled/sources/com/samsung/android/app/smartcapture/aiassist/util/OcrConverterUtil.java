package com.samsung.android.app.smartcapture.aiassist.util;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/OcrConverterUtil;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OcrConverterUtil {

    /* JADX INFO: renamed from: a */
    public static final OcrConverterUtil f12445a = new OcrConverterUtil();

    private OcrConverterUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6096a(OcrData.BlockInfo blockInfo, Rect rect, ArrayList arrayList) {
        AbstractC6405j.m14278f(blockInfo, "blockInfo");
        ArrayList<OcrData.LineInfo> arrayList2 = new ArrayList();
        for (OcrData.LineInfo lineInfo : blockInfo.getLineList()) {
            ScreenBoundaryInfo.f11993o.getClass();
            ScreenBoundaryInfo screenBoundaryInfo = ScreenBoundaryInfo.f11996r;
            if (rect.contains(ImageUtils.m6468e(screenBoundaryInfo != null ? screenBoundaryInfo.m5977g() : null, lineInfo.getPoly()))) {
                arrayList2.add(lineInfo);
            } else {
                f12445a.getClass();
                ArrayList<OcrData.WordInfo> arrayList3 = new ArrayList();
                for (OcrData.WordInfo wordInfo : lineInfo.getWordList()) {
                    ScreenBoundaryInfo.f11993o.getClass();
                    ScreenBoundaryInfo screenBoundaryInfo2 = ScreenBoundaryInfo.f11996r;
                    if (rect.contains(ImageUtils.m6468e(screenBoundaryInfo2 != null ? screenBoundaryInfo2.m5977g() : null, wordInfo.getPoly()))) {
                        arrayList3.add(wordInfo);
                    } else {
                        ArrayList<OcrData.CharInfo> arrayList4 = new ArrayList();
                        for (OcrData.CharInfo charInfo : wordInfo.getCharList()) {
                            ScreenBoundaryInfo.f11993o.getClass();
                            ScreenBoundaryInfo screenBoundaryInfo3 = ScreenBoundaryInfo.f11996r;
                            if (rect.contains(ImageUtils.m6468e(screenBoundaryInfo3 != null ? screenBoundaryInfo3.m5977g() : null, charInfo.getPoly()))) {
                                arrayList4.add(charInfo);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            Rect rect2 = new Rect(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                            for (OcrData.CharInfo charInfo2 : arrayList4) {
                                rect2.left = Math.min(rect2.left, charInfo2.getRect().left);
                                rect2.right = Math.max(rect2.right, charInfo2.getRect().right);
                                rect2.top = Math.min(rect2.top, charInfo2.getRect().top);
                                rect2.bottom = Math.max(rect2.bottom, charInfo2.getRect().bottom);
                            }
                            arrayList3.add(new OcrData.WordInfo(arrayList4, rect2, new Point[]{((OcrData.CharInfo) AbstractC7332o.m15720H(arrayList4)).getPoly()[0], ((OcrData.CharInfo) AbstractC7332o.m15729Q(arrayList4)).getPoly()[1], ((OcrData.CharInfo) AbstractC7332o.m15729Q(arrayList4)).getPoly()[2], ((OcrData.CharInfo) AbstractC7332o.m15720H(arrayList4)).getPoly()[3]}, null, 8, null));
                        }
                    }
                }
                ArrayList<OcrData.WordInfo> arrayList5 = new ArrayList();
                for (OcrData.WordInfo wordInfo2 : arrayList3) {
                    ScreenBoundaryInfo.f11993o.getClass();
                    ScreenBoundaryInfo screenBoundaryInfo4 = ScreenBoundaryInfo.f11996r;
                    if (rect.contains(ImageUtils.m6468e(screenBoundaryInfo4 != null ? screenBoundaryInfo4.m5977g() : null, wordInfo2.getPoly()))) {
                        arrayList5.add(wordInfo2);
                    }
                }
                if (!arrayList5.isEmpty()) {
                    Rect rect3 = new Rect(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                    for (OcrData.WordInfo wordInfo3 : arrayList5) {
                        rect3.left = Math.min(rect3.left, wordInfo3.getRect().left);
                        rect3.right = Math.max(rect3.right, wordInfo3.getRect().right);
                        rect3.top = Math.min(rect3.top, wordInfo3.getRect().top);
                        rect3.bottom = Math.max(rect3.bottom, wordInfo3.getRect().bottom);
                    }
                    arrayList2.add(new OcrData.LineInfo(arrayList5, rect3, new Point[]{((OcrData.WordInfo) AbstractC7332o.m15720H(arrayList5)).getPoly()[0], ((OcrData.WordInfo) AbstractC7332o.m15729Q(arrayList5)).getPoly()[1], ((OcrData.WordInfo) AbstractC7332o.m15729Q(arrayList5)).getPoly()[2], ((OcrData.WordInfo) AbstractC7332o.m15720H(arrayList5)).getPoly()[3]}, false, 8, null));
                }
            }
        }
        ArrayList<OcrData.LineInfo> arrayList6 = new ArrayList();
        for (OcrData.LineInfo lineInfo2 : arrayList2) {
            ScreenBoundaryInfo.f11993o.getClass();
            ScreenBoundaryInfo screenBoundaryInfo5 = ScreenBoundaryInfo.f11996r;
            if (rect.contains(ImageUtils.m6468e(screenBoundaryInfo5 != null ? screenBoundaryInfo5.m5977g() : null, lineInfo2.getPoly()))) {
                arrayList6.add(lineInfo2);
            }
        }
        if (arrayList6.isEmpty()) {
            return;
        }
        Rect rect4 = new Rect(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        Point[] pointArr = {new Point(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE), new Point(Integer.MIN_VALUE, EnumC1814f0.EDITION_MAX_VALUE), new Point(Integer.MIN_VALUE, Integer.MIN_VALUE), new Point(EnumC1814f0.EDITION_MAX_VALUE, Integer.MIN_VALUE)};
        for (OcrData.LineInfo lineInfo3 : arrayList6) {
            rect4.left = Math.min(rect4.left, lineInfo3.getRect().left);
            rect4.right = Math.max(rect4.right, lineInfo3.getRect().right);
            rect4.top = Math.min(rect4.top, lineInfo3.getRect().top);
            rect4.bottom = Math.max(rect4.bottom, lineInfo3.getRect().bottom);
            Point point = pointArr[0];
            point.x = Math.min(point.x, lineInfo3.getRect().left);
            Point point2 = pointArr[0];
            point2.y = Math.min(point2.y, lineInfo3.getRect().top);
            Point point3 = pointArr[1];
            point3.x = Math.max(point3.x, lineInfo3.getRect().right);
            Point point4 = pointArr[1];
            point4.y = Math.min(point4.y, lineInfo3.getRect().top);
            Point point5 = pointArr[2];
            point5.x = Math.max(point5.x, lineInfo3.getRect().right);
            Point point6 = pointArr[2];
            point6.y = Math.max(point6.y, lineInfo3.getRect().bottom);
            Point point7 = pointArr[3];
            point7.x = Math.min(point7.x, lineInfo3.getRect().left);
            Point point8 = pointArr[3];
            point8.y = Math.max(point8.y, lineInfo3.getRect().bottom);
        }
        arrayList.add(new OcrData.BlockInfo(arrayList6, rect4, pointArr, 0, 8, null));
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m6097b(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ocrData.getBlockList().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((OcrData.BlockInfo) it.next()).getLineList());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static TextData m6098c(TextData textData, int i11, int i12) {
        AbstractC6405j.m14278f(textData, "textData");
        TextData textData2 = new TextData(OcrData.INSTANCE.fromJson(textData.getOcrData().toJson()), textData.getEntityData());
        ArrayList<OcrData.BlockInfo> arrayList = new ArrayList();
        arrayList.addAll(textData2.getOcrData().getBlockList());
        for (OcrData.BlockInfo blockInfo : arrayList) {
            blockInfo.getRect().left -= i11;
            blockInfo.getRect().right -= i11;
            blockInfo.getRect().top -= i12;
            blockInfo.getRect().bottom -= i12;
            for (Point point : blockInfo.getPoly()) {
                point.x -= i11;
                point.y -= i12;
            }
            for (OcrData.LineInfo lineInfo : blockInfo.getLineList()) {
                lineInfo.getRect().left -= i11;
                lineInfo.getRect().right -= i11;
                lineInfo.getRect().top -= i12;
                lineInfo.getRect().bottom -= i12;
                for (Point point2 : lineInfo.getPoly()) {
                    point2.x -= i11;
                    point2.y -= i12;
                }
                for (OcrData.WordInfo wordInfo : lineInfo.getWordList()) {
                    wordInfo.getRect().left -= i11;
                    wordInfo.getRect().right -= i11;
                    wordInfo.getRect().top -= i12;
                    wordInfo.getRect().bottom -= i12;
                    for (Point point3 : wordInfo.getPoly()) {
                        point3.x -= i11;
                        point3.y -= i12;
                    }
                    for (OcrData.CharInfo charInfo : wordInfo.getCharList()) {
                        charInfo.getRect().left -= i11;
                        charInfo.getRect().right -= i11;
                        charInfo.getRect().top -= i12;
                        charInfo.getRect().bottom -= i12;
                        for (Point point4 : charInfo.getPoly()) {
                            point4.x -= i11;
                            point4.y -= i12;
                        }
                    }
                }
            }
        }
        OcrData ocrData = new OcrData(null, arrayList, textData2.getOcrData().getValidRect(), null, 9, null);
        EntityData entityData = textData2.getEntityData();
        if (entityData == null) {
            return new TextData(ocrData, null);
        }
        ArrayList<EntityData.EntityInfo> arrayList2 = new ArrayList();
        arrayList2.addAll(entityData.getEntityList());
        for (EntityData.EntityInfo entityInfo : arrayList2) {
            for (Rect rect : entityInfo.getRectList()) {
                rect.left -= i11;
                rect.right -= i11;
                rect.top -= i12;
                rect.bottom -= i12;
            }
            for (Point[] pointArr : entityInfo.getPolyList()) {
                for (Point point5 : pointArr) {
                    point5.x -= i11;
                    point5.y -= i12;
                }
            }
            for (EntityData.UnderlineInfo underlineInfo : entityInfo.getUnderlineList()) {
                PointF start = underlineInfo.getStart();
                float f11 = i11;
                start.x -= f11;
                float f12 = i12;
                start.y -= f12;
                PointF end = underlineInfo.getEnd();
                end.x -= f11;
                end.y -= f12;
            }
        }
        return new TextData(ocrData, new EntityData(arrayList2, entityData.getValidRect()));
    }
}
