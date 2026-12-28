package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import ag.C0255a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaData;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.IconEntity;
import com.samsung.android.app.smartcapture.solution.model.IconLabel;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7336s;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/MediaClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "CustomComparatorOCRRects", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MediaClassifier implements Classifier {

    /* JADX INFO: renamed from: b */
    public static final List f17213b;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17214a;

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/MediaClassifier$Companion;", "", "<init>", "()V", "TAG", "", "negativeKeyword", "", "MAX_TEXT_DISTANCE", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/MediaClassifier$CustomComparatorOCRRects;", "Ljava/util/Comparator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;", "Lkotlin/Comparator;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class CustomComparatorOCRRects implements Comparator<OcrData.LineInfo> {

        /* JADX INFO: renamed from: a */
        public Rect f17215a;

        @Override // java.util.Comparator
        public final int compare(OcrData.LineInfo lineInfo, OcrData.LineInfo lineInfo2) {
            OcrData.LineInfo a11 = lineInfo;
            OcrData.LineInfo b9 = lineInfo2;
            AbstractC6405j.m14278f(a11, "a");
            AbstractC6405j.m14278f(b9, "b");
            int i11 = a11.getRect().left;
            Rect rect = this.f17215a;
            int iMax = Math.max(0, i11 - rect.right);
            int iMax2 = Math.max(0, b9.getRect().left - rect.right);
            return iMax != iMax2 ? AbstractC6405j.m14279g(iMax, iMax2) : AbstractC6405j.m14279g(Math.abs(a11.getRect().centerY() - rect.centerY()), Math.abs(b9.getRect().centerY() - rect.centerY()));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17216a;

        static {
            int[] iArr = new int[IconLabel.values().length];
            try {
                iArr[IconLabel.MUSIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IconLabel.TRENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IconLabel.THREAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IconLabel.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f17216a = iArr;
        }
    }

    static {
        new Companion(0);
        f17213b = AbstractC7333p.m15779i("TikTok");
    }

    public MediaClassifier() {
        Logger.f13199a.getClass();
        this.f17214a = Logger.Companion.m6513b("MediaClassifier");
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m8123b(OcrData ocrData) {
        ArrayList arrayList = new ArrayList();
        Iterator<OcrData.BlockInfo> it = ocrData.getBlockList().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getLineList());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static Point[] m8124c(Rect rect) {
        return new Point[]{new Point(rect.left, rect.top), new Point(rect.right, rect.top), new Point(rect.right, rect.bottom), new Point(rect.left, rect.bottom)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        OcrData ocrData;
        ?? M15710A;
        Iterator it;
        OcrData ocrData2;
        Rect rect;
        int i11;
        String string;
        boolean z9;
        OcrData.WordInfo wordInfo;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof IconEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof TextEntity) {
                arrayList2.add(obj2);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList2);
        if (textEntity == null || (ocrData = textEntity.f16755b) == null) {
            return C7339v.f30921a;
        }
        int i12 = 0;
        Rect rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        ArrayList arrayList3 = new ArrayList();
        LoggerBase loggerBase = this.f17214a;
        loggerBase.mo6511c(AbstractC8471a.m17545f(arrayList.size(), "classifiedIcons: "), new Object[0]);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IconEntity iconEntity = (IconEntity) it2.next();
            IconLabel iconLabel = iconEntity.f16684c;
            Rect musicIcon = iconEntity.f16682a;
            int i13 = WhenMappings.f17216a[iconLabel.ordinal()];
            if (i13 == 1) {
                M15710A = 1;
            } else if (i13 == 2) {
                List allowPackages = IconLabel.TRENDING.getAllowPackages();
                ScreenMetaData screenMetaData = screenAiContext.f16481d;
                M15710A = AbstractC7332o.m15710A(allowPackages, screenMetaData != null ? screenMetaData.f16492a : null);
            } else {
                if (i13 != 3 && i13 != 4) {
                    throw new C0436e0(7);
                }
                M15710A = i12;
            }
            if (M15710A != 0) {
                loggerBase.mo6511c(AbstractC6317a.m14164h(musicIcon, "found media icon: "), new Object[i12]);
                loggerBase.m6514d(m8123b(ocrData).size() + " " + ocrData.getBlockList().size() + " :: " + rect2, new Object[i12]);
                ArrayList arrayList4 = new ArrayList();
                for (OcrData.LineInfo lineInfo : m8123b(ocrData)) {
                    loggerBase.m6514d(lineInfo.getRect() + " :: " + rect2 + " :: " + musicIcon, new Object[i12]);
                    List<OcrData.WordInfo> wordList = lineInfo.getWordList();
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it3 = wordList.iterator();
                    while (it3.hasNext()) {
                        List<OcrData.CharInfo> charList = ((OcrData.WordInfo) it3.next()).getCharList();
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj3 : charList) {
                            Iterator it4 = it2;
                            OcrData.CharInfo charInfo = (OcrData.CharInfo) obj3;
                            OcrData ocrData3 = ocrData;
                            Rect rect3 = rect2;
                            if (musicIcon.right < charInfo.getRect().left && !charInfo.getRect().intersect(musicIcon)) {
                                arrayList6.add(obj3);
                            }
                            it2 = it4;
                            ocrData = ocrData3;
                            rect2 = rect3;
                        }
                        Iterator it5 = it2;
                        OcrData ocrData4 = ocrData;
                        Rect rect4 = rect2;
                        if (arrayList6.isEmpty()) {
                            wordInfo = null;
                        } else {
                            ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(arrayList6, 10));
                            Iterator it6 = arrayList6.iterator();
                            while (it6.hasNext()) {
                                arrayList7.add(((OcrData.CharInfo) it6.next()).getRect());
                            }
                            Iterator it7 = arrayList7.iterator();
                            if (!it7.hasNext()) {
                                throw new UnsupportedOperationException("Empty collection can't be reduced.");
                            }
                            Object next = it7.next();
                            while (it7.hasNext()) {
                                Rect rect5 = (Rect) it7.next();
                                Rect rect6 = new Rect((Rect) next);
                                rect6.union(rect5);
                                next = rect6;
                            }
                            Rect rect7 = (Rect) next;
                            wordInfo = new OcrData.WordInfo(arrayList6, rect7, m8124c(rect7), null, 8, null);
                        }
                        if (wordInfo != null) {
                            arrayList5.add(wordInfo);
                        }
                        it2 = it5;
                        ocrData = ocrData4;
                        rect2 = rect4;
                    }
                    Iterator it8 = it2;
                    OcrData ocrData5 = ocrData;
                    Rect rect8 = rect2;
                    if (arrayList5.isEmpty()) {
                        loggerBase.mo6510b("No possible word", new Object[0]);
                    } else {
                        ArrayList arrayList8 = new ArrayList(AbstractC7333p.m15774d(arrayList5, 10));
                        Iterator it9 = arrayList5.iterator();
                        while (it9.hasNext()) {
                            arrayList8.add(((OcrData.WordInfo) it9.next()).getRect());
                        }
                        Iterator it10 = arrayList8.iterator();
                        if (!it10.hasNext()) {
                            throw new UnsupportedOperationException("Empty collection can't be reduced.");
                        }
                        Object next2 = it10.next();
                        while (it10.hasNext()) {
                            Rect rect9 = (Rect) it10.next();
                            Rect rect10 = new Rect((Rect) next2);
                            rect10.union(rect9);
                            next2 = rect10;
                        }
                        Rect rect11 = (Rect) next2;
                        OcrData.LineInfo lineInfo2 = new OcrData.LineInfo(arrayList5, rect11, m8124c(rect11), false, 8, null);
                        boolean z11 = rect11.left > musicIcon.right || rect11.contains(musicIcon);
                        int iMax = Math.max(0, Math.min(rect11.bottom, musicIcon.bottom) - Math.max(rect11.top, musicIcon.top));
                        int i14 = rect11.left - musicIcon.right;
                        loggerBase.m6514d("isToTheRight : " + z11 + ", horizontalDistance: " + i14 + ", verticalOverlap: " + iMax, new Object[0]);
                        if (z11 && i14 <= 200 && iMax > 0) {
                            arrayList4.add(lineInfo2);
                            loggerBase.m6514d("Added text to the right of icon: " + rect11 + ", distance: " + i14, new Object[0]);
                        }
                    }
                    it2 = it8;
                    ocrData = ocrData5;
                    rect2 = rect8;
                    i12 = 0;
                }
                it = it2;
                ocrData2 = ocrData;
                rect = rect2;
                AbstractC6405j.m14278f(musicIcon, "musicIcon");
                CustomComparatorOCRRects customComparatorOCRRects = new CustomComparatorOCRRects();
                customComparatorOCRRects.f17215a = musicIcon;
                AbstractC7336s.m15787q(arrayList4, customComparatorOCRRects);
                if (arrayList4.isEmpty()) {
                    i11 = 0;
                    loggerBase.mo6511c("icon identified but ocr result is empty", new Object[0]);
                } else {
                    List<OcrData.WordInfo> wordList2 = ((OcrData.LineInfo) arrayList4.get(0)).getWordList();
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj4 : wordList2) {
                        if (!((OcrData.WordInfo) obj4).getRect().intersect(musicIcon)) {
                            arrayList9.add(obj4);
                        }
                    }
                    String input = AbstractC7332o.m15727O(arrayList9, " ", null, null, new C0255a(18), 30);
                    List list = f17213b;
                    if (list != null && list.isEmpty()) {
                        Pattern patternCompile = Pattern.compile("[(\\[][^)]*[)\\]]");
                        AbstractC6405j.m14277e(patternCompile, "compile(...)");
                        AbstractC6405j.m14278f(input, "input");
                        String strReplaceAll = patternCompile.matcher(input).replaceAll(" ");
                        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
                        Pattern patternCompile2 = Pattern.compile("[(\\[].*$");
                        AbstractC6405j.m14277e(patternCompile2, "compile(...)");
                        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(" ");
                        AbstractC6405j.m14277e(strReplaceAll2, "replaceAll(...)");
                        Pattern patternCompile3 = Pattern.compile("[\\p{P}\\p{S}]+");
                        AbstractC6405j.m14277e(patternCompile3, "compile(...)");
                        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll(" ");
                        AbstractC6405j.m14277e(strReplaceAll3, "replaceAll(...)");
                        Pattern patternCompile4 = Pattern.compile("\\s+");
                        AbstractC6405j.m14277e(patternCompile4, "compile(...)");
                        String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll(" ");
                        AbstractC6405j.m14277e(strReplaceAll4, "replaceAll(...)");
                        string = AbstractC12165o.m21669X(strReplaceAll4).toString();
                        break;
                    }
                    Iterator it11 = list.iterator();
                    while (true) {
                        if (!it11.hasNext()) {
                            Pattern patternCompile5 = Pattern.compile("[(\\[][^)]*[)\\]]");
                            AbstractC6405j.m14277e(patternCompile5, "compile(...)");
                            AbstractC6405j.m14278f(input, "input");
                            String strReplaceAll5 = patternCompile5.matcher(input).replaceAll(" ");
                            AbstractC6405j.m14277e(strReplaceAll5, "replaceAll(...)");
                            Pattern patternCompile6 = Pattern.compile("[(\\[].*$");
                            AbstractC6405j.m14277e(patternCompile6, "compile(...)");
                            String strReplaceAll6 = patternCompile6.matcher(strReplaceAll5).replaceAll(" ");
                            AbstractC6405j.m14277e(strReplaceAll6, "replaceAll(...)");
                            Pattern patternCompile7 = Pattern.compile("[\\p{P}\\p{S}]+");
                            AbstractC6405j.m14277e(patternCompile7, "compile(...)");
                            String strReplaceAll7 = patternCompile7.matcher(strReplaceAll6).replaceAll(" ");
                            AbstractC6405j.m14277e(strReplaceAll7, "replaceAll(...)");
                            Pattern patternCompile8 = Pattern.compile("\\s+");
                            AbstractC6405j.m14277e(patternCompile8, "compile(...)");
                            String strReplaceAll8 = patternCompile8.matcher(strReplaceAll7).replaceAll(" ");
                            AbstractC6405j.m14277e(strReplaceAll8, "replaceAll(...)");
                            string = AbstractC12165o.m21669X(strReplaceAll8).toString();
                            break;
                        }
                        if (AbstractC12165o.m21672s(input, (String) it11.next(), false)) {
                            string = "";
                            break;
                        }
                    }
                    i11 = 0;
                    loggerBase.mo6511c("found media entity rect: " + musicIcon + ", lineRect: " + ((OcrData.LineInfo) arrayList4.get(0)).getRect(), new Object[0]);
                    if (string.length() > 0) {
                        Rect rect12 = new Rect(musicIcon);
                        rect12.union(((OcrData.LineInfo) arrayList4.get(0)).getRect());
                        if (arrayList3.isEmpty()) {
                            z9 = true;
                            break;
                        }
                        Iterator it12 = arrayList3.iterator();
                        while (true) {
                            if (!it12.hasNext()) {
                                z9 = true;
                                break;
                            }
                            if (Rect.intersects(((MultimodalEntity) it12.next()).f16686a, rect12)) {
                                z9 = false;
                                break;
                            }
                        }
                        if (z9) {
                            arrayList3.add(new MultimodalEntity(rect12, 0.0f, Classification.MEDIA, false, null, null, 442));
                        }
                        i11 = 0;
                    }
                }
            } else {
                it = it2;
                ocrData2 = ocrData;
                rect = rect2;
                i11 = i12;
            }
            it2 = it;
            i12 = i11;
            ocrData = ocrData2;
            rect2 = rect;
        }
        return arrayList3;
    }
}
