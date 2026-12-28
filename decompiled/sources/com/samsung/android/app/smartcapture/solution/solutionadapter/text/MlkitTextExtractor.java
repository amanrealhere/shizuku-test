package com.samsung.android.app.smartcapture.solution.solutionadapter.text;

import ae.C0242a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.LocaleList;
import be.C1129a;
import ca.AbstractC1611i;
import ca.C1615m;
import ca.ExecutorC1614l;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.mlkit.MlkitModelDownloadRequester;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.data.local.p075db.dao.C3363x;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7253h;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p051ce.C1696a;
import p234j5.C6099a;
import p405qu.C8703g;
import p477ud.C10373a;
import p522w9.AbstractC11267qe;
import p525wd.C11441a;
import p525wd.C11442b;
import p525wd.C11443c;
import p525wd.C11444d;
import p525wd.C11445e;
import p545x9.AbstractC11664aa;
import p545x9.AbstractC11726g0;
import p549xd.C12017a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12326bc;
import p582yd.C12800a;
import p611zd.C13126d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/MlkitTextExtractor;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "TextRecognizerType", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MlkitTextExtractor implements SolutionAdapter {

    /* JADX INFO: renamed from: d */
    public static final List f17595d;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17596a;

    /* JADX INFO: renamed from: b */
    public final BlockGrouper f17597b;

    /* JADX INFO: renamed from: c */
    public final MlkitModelDownloadRequester f17598c;

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/MlkitTextExtractor$Companion;", "", "<init>", "()V", "TAG", "", "SOLUTION", "DEFAULT_LINE_CONFIDENCE_THRESHOLD", "", "RECOGNITION_CONFIDENCE_THRESHOLD", "TIMEOUT", "", "unSupportLanguage", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/MlkitTextExtractor$TextRecognizerType;", "", "KOREAN", "JAPANESE", "CHINESE", "DEVANAGARI", "DEFAULT", "UNSUPPORTED", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class TextRecognizerType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TextRecognizerType[] $VALUES;
        public static final TextRecognizerType CHINESE;
        public static final TextRecognizerType DEFAULT;
        public static final TextRecognizerType DEVANAGARI;
        public static final TextRecognizerType JAPANESE;
        public static final TextRecognizerType KOREAN;
        public static final TextRecognizerType UNSUPPORTED;

        static {
            TextRecognizerType textRecognizerType = new TextRecognizerType("KOREAN", 0);
            KOREAN = textRecognizerType;
            TextRecognizerType textRecognizerType2 = new TextRecognizerType("JAPANESE", 1);
            JAPANESE = textRecognizerType2;
            TextRecognizerType textRecognizerType3 = new TextRecognizerType("CHINESE", 2);
            CHINESE = textRecognizerType3;
            TextRecognizerType textRecognizerType4 = new TextRecognizerType("DEVANAGARI", 3);
            DEVANAGARI = textRecognizerType4;
            TextRecognizerType textRecognizerType5 = new TextRecognizerType("DEFAULT", 4);
            DEFAULT = textRecognizerType5;
            TextRecognizerType textRecognizerType6 = new TextRecognizerType("UNSUPPORTED", 5);
            UNSUPPORTED = textRecognizerType6;
            TextRecognizerType[] textRecognizerTypeArr = {textRecognizerType, textRecognizerType2, textRecognizerType3, textRecognizerType4, textRecognizerType5, textRecognizerType6};
            $VALUES = textRecognizerTypeArr;
            $ENTRIES = AbstractC11664aa.m20951a(textRecognizerTypeArr);
        }

        public static TextRecognizerType valueOf(String str) {
            return (TextRecognizerType) Enum.valueOf(TextRecognizerType.class, str);
        }

        public static TextRecognizerType[] values() {
            return (TextRecognizerType[]) $VALUES.clone();
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17599a;

        static {
            int[] iArr = new int[TextRecognizerType.values().length];
            try {
                iArr[TextRecognizerType.KOREAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextRecognizerType.JAPANESE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextRecognizerType.CHINESE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextRecognizerType.DEVANAGARI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TextRecognizerType.UNSUPPORTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f17599a = iArr;
        }
    }

    static {
        new Companion(0);
        f17595d = AbstractC7333p.m15780j("und-Latn", "am");
    }

    public MlkitTextExtractor() {
        Logger.f13199a.getClass();
        this.f17596a = Logger.Companion.m6513b("MlkitTextExtractor");
        this.f17597b = new BlockGrouper();
        this.f17598c = new MlkitModelDownloadRequester();
    }

    /* JADX INFO: renamed from: f */
    public static C13126d m8258f(TextRecognizerType textRecognizerType) {
        int i11 = WhenMappings.f17599a[textRecognizerType.ordinal()];
        if (i11 == 1) {
            return AbstractC12326bc.m21857a(new C1129a());
        }
        if (i11 == 2) {
            return AbstractC12326bc.m21857a(new C0242a());
        }
        if (i11 == 3) {
            return AbstractC12326bc.m21857a(new C12017a());
        }
        if (i11 == 4) {
            return AbstractC12326bc.m21857a(new C12800a());
        }
        if (i11 != 5) {
            return AbstractC12326bc.m21857a(C1696a.f6717c);
        }
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) throws Exception {
        Bitmap.Config config;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE || (config = bitmap.getConfig()) == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCopy = bitmap.copy(config, false);
        if (bitmapCopy == null) {
            throw new Exception("Bitmap copy failed");
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C10373a c10373aM19629a = C10373a.m19629a(bitmapCopy);
            HashMap map = DeviceUtils.f12964a;
            if (FeatureUtils.m6379c()) {
                throw new Exception("Unsupported Region(China)");
            }
            List<TextRecognizerType> listM8261e = m8261e();
            if (listM8261e.isEmpty()) {
                throw new Exception("No recognizer types found for this device.");
            }
            for (TextRecognizerType textRecognizerType : listM8261e) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C13126d c13126dM8258f = m8258f(textRecognizerType);
                LoggerBase loggerBase = this.f17596a;
                if (c13126dM8258f != null) {
                    C1615m c1615mM20082d = c13126dM8258f.m20082d(c10373aM19629a);
                    C6099a c6099a = new C6099a(7, new C3363x(this, textRecognizerType, jCurrentTimeMillis2, 1));
                    c1615mM20082d.getClass();
                    ExecutorC1614l executorC1614l = AbstractC1611i.f6536a;
                    c1615mM20082d.m3457b(executorC1614l, c6099a);
                    c1615mM20082d.m3456a(executorC1614l, new C6099a(8, this));
                    AbstractC0878d0.m2349G(C8703g.f36530a, new MlkitTextExtractor$analyze$1$1$1(this, c1615mM20082d, null));
                    try {
                        Rect rect = screenAiContext.f16478a;
                        List listUnmodifiableList = Collections.unmodifiableList(((C11445e) c1615mM20082d.m3459d()).f44361a);
                        AbstractC6405j.m14277e(listUnmodifiableList, "getTextBlocks(...)");
                        Pair pairM8260d = m8260d(listUnmodifiableList, rect);
                        OcrData ocrData = (OcrData) pairM8260d.f28131a;
                        List list = (List) pairM8260d.f28132b;
                        OcrData ocrDataM8259c = m8259c(ocrData);
                        List<OcrData.BlockInfo> blockList = ocrDataM8259c.getBlockList();
                        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockList, 10));
                        Iterator<T> it = blockList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new TextEntity(ocrDataM8259c, (OcrData.BlockInfo) it.next(), list, "MLKIT"));
                        }
                        if (!bitmapCopy.isRecycled()) {
                            bitmapCopy.recycle();
                        }
                        return arrayList;
                    } catch (Exception e2) {
                        ScreenAiSubFeature screenAiSubFeature = screenAiOption.f16503b;
                        if (screenAiSubFeature != ScreenAiSubFeature.DEFAULT && screenAiSubFeature != ScreenAiSubFeature.MONOLINGUAL_MULTI) {
                            throw e2;
                        }
                        loggerBase.mo6509a("Recognize fails try fallback language recognizer", new Object[0]);
                        if (System.currentTimeMillis() - jCurrentTimeMillis >= 3000) {
                            throw new Exception("Time out reached");
                        }
                    }
                } else {
                    loggerBase.mo6509a("Not supported recognizer", new Object[0]);
                }
            }
            throw new Exception("Recognize fails");
        } catch (Throwable th2) {
            if (!bitmapCopy.isRecycled()) {
                bitmapCopy.recycle();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final OcrData m8259c(OcrData ocrData) {
        LoggerBase loggerBase = this.f17596a;
        try {
            loggerBase.mo6511c("Applying block grouping to " + ocrData.getBlockList().size() + " blocks", new Object[0]);
            List listM8256b = this.f17597b.m8256b(ocrData.getBlockList());
            if (listM8256b.size() == ocrData.getBlockList().size()) {
                loggerBase.mo6511c("No blocks were grouped", new Object[0]);
                return ocrData;
            }
            loggerBase.mo6511c("Block grouping applied: " + ocrData.getBlockList().size() + " -> " + listM8256b.size() + " blocks", new Object[0]);
            return new OcrData(null, listM8256b, null, null, 13, null);
        } catch (Exception e2) {
            loggerBase.mo6509a(AbstractC2834b.m8493j("Block grouping failed: ", e2.getMessage(), ", using original result"), new Object[0]);
            return ocrData;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX INFO: renamed from: d */
    public final Pair m8260d(List list, Rect rect) throws Exception {
        AbstractList<C11442b> abstractList;
        OcrData.BlockInfo blockInfo;
        float f11;
        Iterator it;
        OcrData.LineInfo lineInfo;
        AbstractList abstractList2;
        List list2;
        boolean zBooleanValue;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            Rect rect2 = (Rect) ((C11444d) obj).f18769b;
            if (rect2 == null) {
                zBooleanValue = true;
            } else {
                Boolean boolValueOf = rect != null ? Boolean.valueOf(Rect.intersects(rect, rect2)) : null;
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = true;
                }
            }
            if (zBooleanValue) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        int i11 = 0;
        int length = 0;
        while (it2.hasNext()) {
            C11444d c11444d = (C11444d) it2.next();
            synchronized (c11444d) {
                abstractList = c11444d.f44360e;
            }
            AbstractC6405j.m14277e(abstractList, "getLines(...)");
            ArrayList arrayList4 = new ArrayList();
            for (C11442b c11442b : abstractList) {
                length += c11442b.m10007e().length();
                String str = (String) c11442b.f18771d;
                AbstractC6405j.m14277e(str, "getRecognizedLanguage(...)");
                int iHashCode = str.hashCode();
                if (iHashCode != -501629327) {
                    if (iHashCode != 3428) {
                        if (iHashCode == 3886 && str.equals("zh")) {
                            f11 = 0.4f;
                        } else {
                            f11 = 0.73f;
                        }
                    } else if (str.equals("ko")) {
                        f11 = 0.35f;
                    } else {
                        f11 = 0.73f;
                    }
                } else if (str.equals("und-Latn")) {
                    f11 = 0.8f;
                } else {
                    f11 = 0.73f;
                }
                float f12 = c11442b.f44359f;
                if (f11 <= f12) {
                    this.f17596a.mo6511c("Identified language is " + ((String) c11442b.f18771d) + " by confidence " + f12 + " - " + ((Rect) c11442b.f18769b), new Object[0]);
                    int length2 = c11442b.m10007e().length() + i11;
                    arrayList.add(new Pair((String) c11442b.f18771d, Float.valueOf(c11442b.f44359f)));
                    synchronized (c11442b) {
                        abstractList2 = c11442b.f44358e;
                    }
                    AbstractC6405j.m14277e(abstractList2, "getElements(...)");
                    ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(abstractList2, 10));
                    Iterator it3 = abstractList2.iterator();
                    while (it3.hasNext()) {
                        C11441a c11441a = (C11441a) it3.next();
                        synchronized (c11441a) {
                            list2 = c11441a.f44357e;
                        }
                        AbstractC6405j.m14277e(list2, "getSymbols(...)");
                        Iterator it4 = it2;
                        ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(list2, 10));
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            C11443c c11443c = (C11443c) it5.next();
                            Iterator it6 = it5;
                            String strM10007e = c11443c.m10007e();
                            int i12 = length2;
                            Rect rect3 = (Rect) c11443c.f18769b;
                            if (rect3 == null) {
                                rect3 = new Rect();
                            }
                            Point[] pointArr = (Point[]) c11443c.f18770c;
                            Iterator it7 = it3;
                            if (pointArr == null) {
                                pointArr = new Point[0];
                            }
                            arrayList6.add(new OcrData.CharInfo(strM10007e, rect3, pointArr));
                            it5 = it6;
                            length2 = i12;
                            it3 = it7;
                        }
                        int i13 = length2;
                        Iterator it8 = it3;
                        Rect rect4 = (Rect) c11441a.f18769b;
                        if (rect4 == null) {
                            rect4 = new Rect();
                        }
                        Rect rect5 = rect4;
                        Point[] pointArr2 = (Point[]) c11441a.f18770c;
                        if (pointArr2 == null) {
                            pointArr2 = new Point[0];
                        }
                        arrayList5.add(new OcrData.WordInfo(arrayList6, rect5, pointArr2, null, 8, null));
                        it2 = it4;
                        length2 = i13;
                        it3 = it8;
                    }
                    it = it2;
                    int i14 = length2;
                    Rect rect6 = (Rect) c11442b.f18769b;
                    if (rect6 == null) {
                        rect6 = new Rect();
                    }
                    Rect rect7 = rect6;
                    Point[] pointArr3 = (Point[]) c11442b.f18770c;
                    if (pointArr3 == null) {
                        pointArr3 = new Point[0];
                    }
                    lineInfo = new OcrData.LineInfo(arrayList5, rect7, pointArr3, false, 8, null);
                    i11 = i14;
                } else {
                    it = it2;
                    this.f17596a.mo6509a("Filter out " + ((String) c11442b.f18771d) + " by confidence " + f12 + " - " + ((Rect) c11442b.f18769b), new Object[0]);
                    lineInfo = null;
                }
                if (lineInfo != null) {
                    arrayList4.add(lineInfo);
                }
                it2 = it;
            }
            Iterator it9 = it2;
            ArrayList arrayList7 = !arrayList4.isEmpty() ? arrayList4 : null;
            if (arrayList7 != null) {
                Rect rect8 = (Rect) c11444d.f18769b;
                if (rect8 == null) {
                    rect8 = new Rect();
                }
                Rect rect9 = rect8;
                Point[] pointArr4 = (Point[]) c11444d.f18770c;
                if (pointArr4 == null) {
                    pointArr4 = new Point[0];
                }
                blockInfo = new OcrData.BlockInfo(arrayList7, rect9, pointArr4, 0, 8, null);
            } else {
                blockInfo = null;
            }
            if (blockInfo != null) {
                arrayList3.add(blockInfo);
            }
            it2 = it9;
        }
        OcrData ocrData = new OcrData(null, arrayList3, null, null, 13, null);
        float f13 = i11 / length;
        this.f17596a.mo6511c("Detected rate - " + f13, new Object[0]);
        if (f13 < 0.83f) {
            throw new Exception("Recognition confidence is under the threshold");
        }
        List listM15754p0 = AbstractC7332o.m15754p0(arrayList, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor$convertToOcrData$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return AbstractC11726g0.m21021b((Float) ((Pair) obj3).f28132b, (Float) ((Pair) obj2).f28132b);
            }
        });
        ArrayList arrayList8 = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
        Iterator it10 = listM15754p0.iterator();
        while (it10.hasNext()) {
            arrayList8.add((String) ((Pair) it10.next()).f28131a);
        }
        List listM15712B = AbstractC7332o.m15712B(arrayList8);
        ArrayList arrayList9 = new ArrayList();
        for (Object obj2 : listM15712B) {
            if (!f17595d.contains((String) obj2)) {
                arrayList9.add(obj2);
            }
        }
        return new Pair(ocrData, arrayList9);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00df  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX INFO: renamed from: e */
    public final List m8261e() {
        TextRecognizerType textRecognizerType;
        LocaleList localeList = LocaleList.getDefault();
        AbstractC6405j.m14275c(localeList);
        ArrayList arrayList = new ArrayList();
        int size = localeList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            String languageTag = localeList.get(i11).toLanguageTag();
            AbstractC6405j.m14277e(languageTag, "toLanguageTag(...)");
            List listM21660O = AbstractC12165o.m21660O(languageTag, new char[]{'-'});
            Object obj = languageTag;
            if (listM21660O.size() > 0) {
                obj = listM21660O.get(0);
            }
            String str = (String) obj;
            this.f17596a.mo6511c(AbstractC2834b.m8492i("language sub tag : ", str), new Object[0]);
            int iHashCode = str.hashCode();
            if (iHashCode != 3121) {
                if (iHashCode != 3329) {
                    if (iHashCode != 3383) {
                        if (iHashCode != 3428) {
                            if (iHashCode != 3493) {
                                if (iHashCode != 3511) {
                                    if (iHashCode != 3651) {
                                        if (iHashCode != 3700) {
                                            if (iHashCode != 3734) {
                                                if (iHashCode == 3886 && str.equals("zh")) {
                                                    textRecognizerType = TextRecognizerType.CHINESE;
                                                }
                                            } else if (str.equals("uk")) {
                                                textRecognizerType = TextRecognizerType.UNSUPPORTED;
                                            }
                                        } else if (str.equals("th")) {
                                            textRecognizerType = TextRecognizerType.UNSUPPORTED;
                                        }
                                    } else if (str.equals("ru")) {
                                        textRecognizerType = TextRecognizerType.UNSUPPORTED;
                                    }
                                } else if (str.equals("ne")) {
                                    textRecognizerType = TextRecognizerType.DEVANAGARI;
                                }
                                textRecognizerType = TextRecognizerType.DEFAULT;
                            } else if (str.equals("mr")) {
                                textRecognizerType = TextRecognizerType.DEVANAGARI;
                            } else {
                                textRecognizerType = TextRecognizerType.DEFAULT;
                            }
                        } else if (str.equals("ko")) {
                            textRecognizerType = TextRecognizerType.KOREAN;
                        } else {
                            textRecognizerType = TextRecognizerType.DEFAULT;
                        }
                    } else if (str.equals("ja")) {
                        textRecognizerType = TextRecognizerType.JAPANESE;
                    } else {
                        textRecognizerType = TextRecognizerType.DEFAULT;
                    }
                } else if (str.equals("hi")) {
                    textRecognizerType = TextRecognizerType.DEVANAGARI;
                } else {
                    textRecognizerType = TextRecognizerType.DEFAULT;
                }
            } else if (str.equals("ar")) {
                textRecognizerType = TextRecognizerType.UNSUPPORTED;
            } else {
                textRecognizerType = TextRecognizerType.DEFAULT;
            }
            arrayList2.add(Boolean.valueOf(arrayList.add(textRecognizerType)));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((TextRecognizerType) obj2) != TextRecognizerType.UNSUPPORTED) {
                arrayList3.add(obj2);
            }
        }
        return AbstractC7332o.m15712B(arrayList3);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    public final void initialize(Context context) {
        Object objM20541a;
        LoggerBase loggerBase = this.f17596a;
        AbstractC6405j.m14278f(context, "context");
        HashMap map = DeviceUtils.f12964a;
        if (FeatureUtils.m6379c()) {
            loggerBase.mo6510b("Unsupported Region(China)", new Object[0]);
            return;
        }
        try {
            synchronized (C7253h.f30716b) {
                C7253h.m15605d(context, AbstractC1611i.f6536a);
            }
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(String.valueOf(thM14262a.getMessage()), new Object[0]);
        }
    }
}
