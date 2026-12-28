package com.samsung.android.app.smartcapture.solution.solutionadapter.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.fragment.app.C0436e0;
import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.IconEntity;
import com.samsung.android.app.smartcapture.solution.model.IconLabel;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import com.samsung.android.vexfwk.extensions.RectKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import ne.C7540a;
import nl.C7562a;
import p545x9.AbstractC11664aa;
import p545x9.AbstractC11726g0;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/SocialEntityExtractor;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "IdCollector", "IdScanMode", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SocialEntityExtractor implements SolutionAdapter {

    /* JADX INFO: renamed from: b */
    public static final C12163m f17607b;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17608a;

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/SocialEntityExtractor$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "INSTAGRAM_PACKAGE_NAME", "TYPE_INSTAGRAM_ID", "", "MAX_ID_LENGTH", "I", "", "BASE_CONFIDENCE", "F", "KEYWORD_BOOST", "ICON_GAP_THRESHOLD_RATIO", "Lxx/m;", "SOCIAL_REGEX", "Lxx/m;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/SocialEntityExtractor$IdCollector;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class IdCollector {

        /* JADX INFO: renamed from: a */
        public final C0731e f17609a;

        /* JADX INFO: renamed from: b */
        public final C7562a f17610b;

        /* JADX INFO: renamed from: c */
        public final StringBuilder f17611c = new StringBuilder();

        /* JADX INFO: renamed from: d */
        public final ArrayList f17612d = new ArrayList();

        /* JADX INFO: renamed from: e */
        public boolean f17613e;

        /* JADX INFO: renamed from: f */
        public Character f17614f;

        public IdCollector(C0731e c0731e, C7540a c7540a, C7562a c7562a) {
            this.f17609a = c0731e;
            this.f17610b = c7562a;
        }

        /* JADX INFO: renamed from: a */
        public final void m8267a(boolean z9) {
            String str;
            StringBuilder sb2 = this.f17611c;
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            C12163m c12163m = SocialEntityExtractor.f17607b;
            boolean zBooleanValue = Boolean.TRUE.booleanValue();
            boolean z11 = z9 && zBooleanValue;
            if (string.length() > 1 && !z11) {
                if (z9) {
                    str = !zBooleanValue ? "charBefore not allowed" : ModelDownloader.MODEL_FEATURE_UNKNOWN;
                } else {
                    str = "valid=false";
                }
                this.f17610b.invoke(string, this.f17614f, str);
            }
            ArrayList arrayList = this.f17612d;
            if (z11) {
                this.f17609a.invoke(string, AbstractC7332o.m15762v0(arrayList));
            }
            sb2.setLength(0);
            arrayList.clear();
            this.f17613e = false;
            this.f17614f = null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m8268b() {
            return this.f17611c.length() > 0;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/SocialEntityExtractor$IdScanMode;", "", "SINGLE_LINE", "MULTI_LINE", "BOTH", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class IdScanMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IdScanMode[] $VALUES;
        public static final IdScanMode BOTH;
        public static final IdScanMode MULTI_LINE;
        public static final IdScanMode SINGLE_LINE;

        static {
            IdScanMode idScanMode = new IdScanMode("SINGLE_LINE", 0);
            SINGLE_LINE = idScanMode;
            IdScanMode idScanMode2 = new IdScanMode("MULTI_LINE", 1);
            MULTI_LINE = idScanMode2;
            IdScanMode idScanMode3 = new IdScanMode("BOTH", 2);
            BOTH = idScanMode3;
            IdScanMode[] idScanModeArr = {idScanMode, idScanMode2, idScanMode3};
            $VALUES = idScanModeArr;
            $ENTRIES = AbstractC11664aa.m20951a(idScanModeArr);
        }

        public static IdScanMode valueOf(String str) {
            return (IdScanMode) Enum.valueOf(IdScanMode.class, str);
        }

        public static IdScanMode[] values() {
            return (IdScanMode[]) $VALUES.clone();
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17615a;

        static {
            int[] iArr = new int[IdScanMode.values().length];
            try {
                iArr[IdScanMode.SINGLE_LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdScanMode.MULTI_LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IdScanMode.BOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17615a = iArr;
        }
    }

    static {
        new Companion(0);
        f17607b = new C12163m("(insta|인스타|инста|इंस्टाग्राम|อินสตาแกรม|インスタ|إنستغرام)", EnumC12164n.IGNORE_CASE);
    }

    public SocialEntityExtractor() {
        Logger.f13199a.getClass();
        this.f17608a = Logger.Companion.m6513b("SocialEntityExtractor");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8262d(char c11) {
        if ('a' <= c11 && c11 < '{') {
            return true;
        }
        if ('A' > c11 || c11 >= '[') {
            return ('0' <= c11 && c11 < ':') || c11 == '_' || c11 == '.';
        }
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        OcrData ocrData;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        return (textEntity == null || (ocrData = textEntity.f16755b) == null) ? C7339v.f30921a : m8263c(context, ocrData, null, AbstractC7332o.m15744f0(collectedOnScreenEntityList, screenAiContext.f16480c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractor] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v3, types: [android.graphics.Rect[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Iterable] */
    /* JADX INFO: renamed from: c */
    public final List m8263c(Context context, OcrData ocrData, Rect rect, ArrayList arrayList) {
        ?? blockList;
        ArrayList<Pair> arrayListM8266g;
        ?? r31;
        ArrayList arrayList2;
        IdScanMode idScanMode;
        ?? arrayList3;
        ?? r32;
        ArrayList arrayList4;
        IdScanMode idScanMode2;
        ?? arrayList5;
        SocialEntityExtractor socialEntityExtractor = this;
        Rect rect2 = rect;
        C7339v c7339v = C7339v.f30921a;
        LoggerBase loggerBase = socialEntityExtractor.f17608a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(ocrData, "ocrData");
        int i11 = 0;
        try {
            context.getPackageManager().getPackageInfo("com.instagram.android", PackageManager.PackageInfoFlags.of(0L));
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof NamedTextEntity) {
                    arrayList6.add(obj);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : arrayList6) {
                if (((NamedTextEntity) obj2).mo7868b().equals("email")) {
                    arrayList7.add(obj2);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (obj3 instanceof IconEntity) {
                    arrayList8.add(obj3);
                }
            }
            ArrayList arrayList9 = new ArrayList();
            for (Object obj4 : arrayList8) {
                if (((IconEntity) obj4).f16684c == IconLabel.THREAD) {
                    arrayList9.add(obj4);
                }
            }
            ArrayList arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList9, 10));
            Iterator it = arrayList9.iterator();
            while (it.hasNext()) {
                arrayList10.add(((IconEntity) it.next()).f16682a);
            }
            if (rect2 != null) {
                List<OcrData.BlockInfo> blockList2 = ocrData.getBlockList();
                blockList = new ArrayList();
                for (Object obj5 : blockList2) {
                    if (Rect.intersects(rect2, ((OcrData.BlockInfo) obj5).getRect())) {
                        blockList.add(obj5);
                    }
                }
            } else {
                blockList = ocrData.getBlockList();
            }
            IdScanMode idScanMode3 = rect2 == null ? IdScanMode.SINGLE_LINE : IdScanMode.MULTI_LINE;
            ArrayList arrayList11 = new ArrayList();
            SocialEntityExtractor socialEntityExtractor2 = socialEntityExtractor;
            ?? r5 = c7339v;
            for (OcrData.BlockInfo blockInfo : blockList) {
                boolean zM21640a = f17607b.m21640a(AbstractC7332o.m15727O(blockInfo.getLineList(), " ", null, null, new C7540a(7), 30));
                if (zM21640a) {
                    int i12 = WhenMappings.f17615a[idScanMode3.ordinal()];
                    int i13 = 1;
                    if (i12 == 1) {
                        arrayListM8266g = socialEntityExtractor2.m8266g(blockInfo, i11, arrayList10, rect2);
                    } else if (i12 == 2) {
                        arrayListM8266g = socialEntityExtractor2.m8266g(blockInfo, true, arrayList10, rect2);
                    } else {
                        if (i12 != 3) {
                            throw new C0436e0(7);
                        }
                        ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(socialEntityExtractor2.m8266g(blockInfo, i11, arrayList10, rect2), socialEntityExtractor2.m8266g(blockInfo, true, arrayList10, rect2));
                        HashSet hashSet = new HashSet();
                        arrayListM8266g = new ArrayList();
                        for (Object obj6 : arrayListM15744f0) {
                            if (hashSet.add((String) ((Pair) obj6).f28131a)) {
                                arrayListM8266g.add(obj6);
                            }
                        }
                    }
                    ArrayList arrayList12 = new ArrayList(AbstractC7333p.m15774d(arrayListM8266g, 10));
                    ?? r1 = socialEntityExtractor2;
                    ?? r11 = r5;
                    for (Pair pair : arrayListM8266g) {
                        String str = (String) pair.f28131a;
                        List list = (List) pair.f28132b;
                        if (list.isEmpty()) {
                            arrayList5 = r11;
                            r32 = arrayList5;
                            arrayList4 = arrayList10;
                            idScanMode2 = idScanMode3;
                        } else {
                            List listM15754p0 = AbstractC7332o.m15754p0(list, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractor$mergeRectsByLine$$inlined$sortedBy$1
                                @Override // java.util.Comparator
                                public final int compare(Object obj7, Object obj8) {
                                    return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) obj7).top), Integer.valueOf(((Rect) obj8).top));
                                }
                            });
                            ArrayList arrayList13 = new ArrayList();
                            ?? r15 = new Rect[i13];
                            r15[0] = AbstractC7332o.m15720H(listM15754p0);
                            ArrayList arrayListM15782l = AbstractC7333p.m15782l(r15);
                            int size = listM15754p0.size();
                            int i14 = 1;
                            ?? r12 = r11;
                            while (i14 < size) {
                                int i15 = i14;
                                Rect rect3 = (Rect) listM15754p0.get(i14);
                                ?? r33 = r12;
                                Rect rect4 = (Rect) AbstractC7332o.m15729Q(arrayListM15782l);
                                ArrayList arrayList14 = arrayList10;
                                IdScanMode idScanMode4 = idScanMode3;
                                int iMax = Math.max(rect4.height(), rect3.height());
                                if (iMax < 1) {
                                    iMax = 1;
                                }
                                int i16 = (int) (iMax * 0.1f);
                                if (i16 < 1) {
                                    i16 = 1;
                                }
                                if (rect3.top - rect4.top <= i16) {
                                    arrayListM15782l.add(rect3);
                                } else {
                                    arrayList13.add(arrayListM15782l);
                                    arrayListM15782l = AbstractC7333p.m15782l(rect3);
                                }
                                i14 = i15 + 1;
                                arrayList10 = arrayList14;
                                r12 = r33;
                                idScanMode3 = idScanMode4;
                            }
                            r32 = r12;
                            arrayList4 = arrayList10;
                            idScanMode2 = idScanMode3;
                            arrayList13.add(arrayListM15782l);
                            arrayList5 = new ArrayList(AbstractC7333p.m15774d(arrayList13, 10));
                            Iterator it2 = arrayList13.iterator();
                            while (it2.hasNext()) {
                                arrayList5.add(r1.m8264e((List) it2.next()));
                            }
                        }
                        Rect rectM8264e = r1.m8264e(arrayList5);
                        float f11 = zM21640a ? 0.95f : 0.75f;
                        ArrayList arrayList15 = new ArrayList(AbstractC7333p.m15774d(arrayList5, 10));
                        Iterator it3 = arrayList5.iterator();
                        while (it3.hasNext()) {
                            arrayList15.add(RectKt.toArrayOfPoints((Rect) it3.next()));
                        }
                        ArrayList arrayList16 = new ArrayList(AbstractC7333p.m15774d(arrayList5, 10));
                        ?? r13 = arrayList5;
                        for (Rect rect5 : arrayList5) {
                            arrayList16.add(new EntityData.UnderlineInfo(new PointF(rect5.left, rect5.bottom), new PointF(rect5.right, rect5.bottom)));
                            r13 = r13;
                        }
                        arrayList12.add(new NamedTextEntity(rectM8264e, f11, new EntityData.EntityInfo(str, "instagram_id", r13, arrayList15, arrayList16, f11, null, null, 0, 0, 960, null)));
                        r1 = this;
                        arrayList10 = arrayList4;
                        r11 = r32;
                        idScanMode3 = idScanMode2;
                        i13 = 1;
                    }
                    r31 = r11;
                    arrayList2 = arrayList10;
                    idScanMode = idScanMode3;
                    arrayList3 = new ArrayList();
                    for (Object obj7 : arrayList12) {
                        NamedTextEntity namedTextEntity = (NamedTextEntity) obj7;
                        if (!arrayList7.isEmpty()) {
                            Iterator it4 = arrayList7.iterator();
                            do {
                                if (it4.hasNext()) {
                                }
                            } while (!Rect.intersects(((NamedTextEntity) it4.next()).f16695a, namedTextEntity.f16695a));
                        }
                        arrayList3.add(obj7);
                    }
                } else {
                    loggerBase.mo6511c("no keyword in blocks", new Object[i11]);
                    arrayList3 = r5;
                    r31 = arrayList3;
                    arrayList2 = arrayList10;
                    idScanMode = idScanMode3;
                }
                AbstractC7337t.m15788r(arrayList11, arrayList3);
                socialEntityExtractor2 = this;
                rect2 = rect;
                arrayList10 = arrayList2;
                r5 = r31;
                idScanMode3 = idScanMode;
                i11 = 0;
            }
            loggerBase.mo6511c(arrayList11.size() + " social entity found.", new Object[0]);
            return arrayList11;
        } catch (Exception unused) {
            loggerBase.mo6511c("com.instagram.android is not found", new Object[0]);
            return c7339v;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Rect m8264e(List list) {
        if (list.isEmpty()) {
            return new Rect();
        }
        List listM15754p0 = AbstractC7332o.m15754p0(list, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractor$mergeRects$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) obj).left), Integer.valueOf(((Rect) obj2).left));
            }
        });
        Iterator it = listM15754p0.iterator();
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            i12 += ((Rect) it.next()).top;
        }
        int size = i12 / listM15754p0.size();
        Iterator it2 = listM15754p0.iterator();
        while (it2.hasNext()) {
            i11 += ((Rect) it2.next()).bottom;
        }
        int size2 = i11 / listM15754p0.size();
        this.f17608a.mo6511c("first rect:", ((Rect) AbstractC7332o.m15720H(listM15754p0)).toString(), "last rect:", ((Rect) AbstractC7332o.m15729Q(listM15754p0)).toString());
        return new Rect(((Rect) AbstractC7332o.m15720H(listM15754p0)).left, size, ((Rect) AbstractC7332o.m15729Q(listM15754p0)).right, size2);
    }

    /* JADX INFO: renamed from: f */
    public final void m8265f(char c11, Rect rect, Character ch2, IdCollector idCollector) {
        ArrayList arrayList = idCollector.f17612d;
        StringBuilder sb2 = idCollector.f17611c;
        LoggerBase loggerBase = this.f17608a;
        if (c11 == '@') {
            if (idCollector.m8268b()) {
                loggerBase.mo6511c(AbstractC8471a.m17545f(sb2.length(), "[si_c] terminate, "), new Object[0]);
                idCollector.m8267a(true);
            }
            loggerBase.mo6511c("[si_c] start", new Object[0]);
            AbstractC6405j.m14278f(rect, "rect");
            sb2.append(c11);
            arrayList.add(rect);
            idCollector.f17613e = false;
            idCollector.f17614f = ch2;
            return;
        }
        if (idCollector.m8268b() && c11 == '.') {
            if (!idCollector.f17613e) {
                AbstractC6405j.m14278f(rect, "rect");
                sb2.append(c11);
                arrayList.add(rect);
                idCollector.f17613e = true;
                return;
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            if (string.length() > 1) {
                idCollector.f17610b.invoke(string, idCollector.f17614f, "'..' appears");
            }
            sb2.setLength(0);
            arrayList.clear();
            idCollector.f17613e = false;
            idCollector.f17614f = null;
            return;
        }
        if (idCollector.m8268b() && (c11 == ' ' || c11 == '\n' || c11 == '\r' || (!m8262d(c11) && c11 != '.'))) {
            loggerBase.mo6511c("[si_c] terminate:'" + c11 + "', " + sb2.length(), new Object[0]);
            idCollector.m8267a(true);
            return;
        }
        if (idCollector.m8268b() && m8262d(c11) && sb2.length() <= 31) {
            AbstractC6405j.m14278f(rect, "rect");
            sb2.append(c11);
            arrayList.add(rect);
            idCollector.f17613e = false;
            return;
        }
        if (idCollector.m8268b()) {
            loggerBase.mo6511c(AbstractC8471a.m17545f(sb2.length(), "[si_c] terminate:max_length, "), new Object[0]);
            idCollector.m8267a(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0116  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:48:0x0132  */
    /* JADX WARN: Code duplicated, block: B:51:0x013b  */
    /* JADX WARN: Code duplicated, block: B:92:0x013e A[EDGE_INSN: B:92:0x013e->B:53:0x013e BREAK  A[LOOP:3: B:29:0x00cc->B:54:0x0141], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0141 A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final ArrayList m8266g(OcrData.BlockInfo blockInfo, boolean z9, ArrayList arrayList, Rect rect) {
        LoggerBase loggerBase;
        StringBuilder sb2;
        Character ch2;
        ArrayList arrayList2;
        Iterator<OcrData.LineInfo> it;
        OcrData.LineInfo lineInfo;
        Iterator it2;
        int iCenterX;
        int i11;
        int i12;
        int iMax;
        int i13;
        Character ch3 = ' ';
        ArrayList arrayList3 = new ArrayList();
        IdCollector idCollector = new IdCollector(new C0731e(5, arrayList3), new C7540a(6), new C7562a(0));
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList);
        Iterator<OcrData.LineInfo> it3 = blockInfo.getLineList().iterator();
        Character ch4 = null;
        while (true) {
            boolean zHasNext = it3.hasNext();
            loggerBase = this.f17608a;
            sb2 = idCollector.f17611c;
            if (!zHasNext) {
                break;
            }
            OcrData.LineInfo next = it3.next();
            int size = next.getWordList().size();
            int i14 = 0;
            while (i14 < size) {
                OcrData.WordInfo wordInfo = next.getWordList().get(i14);
                if (!idCollector.m8268b()) {
                    ch4 = ch3;
                }
                for (OcrData.CharInfo charInfo : wordInfo.getCharList()) {
                    String string = charInfo.toString();
                    AbstractC6405j.m14278f(string, "<this>");
                    Character ch5 = ch3;
                    Character chValueOf = string.length() == 1 ? Character.valueOf(string.charAt(0)) : null;
                    if (chValueOf != null) {
                        char cCharValue = chValueOf.charValue();
                        if (rect == null || rect.contains(charInfo.getRect())) {
                            if (idCollector.m8268b()) {
                                ch2 = chValueOf;
                                arrayList2 = arrayList3;
                                it = it3;
                                lineInfo = next;
                            } else {
                                Iterator it4 = arrayListM15766x0.iterator();
                                int i15 = 0;
                                while (true) {
                                    if (!it4.hasNext()) {
                                        ch2 = chValueOf;
                                        arrayList2 = arrayList3;
                                        it = it3;
                                        lineInfo = next;
                                        i15 = -1;
                                        break;
                                    }
                                    Rect rect2 = (Rect) it4.next();
                                    ch2 = chValueOf;
                                    Rect rect3 = charInfo.getRect();
                                    if (rect2.isEmpty() || rect3.isEmpty()) {
                                        arrayList2 = arrayList3;
                                        it = it3;
                                        lineInfo = next;
                                        it2 = it4;
                                    } else {
                                        arrayList2 = arrayList3;
                                        int iCenterY = rect2.centerY();
                                        it = it3;
                                        int iCenterY2 = rect3.centerY();
                                        lineInfo = next;
                                        int i16 = rect2.top;
                                        it2 = it4;
                                        if (iCenterY2 > rect2.bottom || i16 > iCenterY2) {
                                            int i17 = rect3.top;
                                            if (iCenterY <= rect3.bottom && i17 <= iCenterY) {
                                                iCenterX = rect2.centerX();
                                                i11 = rect3.left;
                                                if (iCenterX > i11) {
                                                    i12 = i11 - rect2.right;
                                                    iMax = Math.max(rect2.height(), rect3.height());
                                                    if (iMax < 1) {
                                                        iMax = 1;
                                                    }
                                                    i13 = (int) (iMax * 0.4f);
                                                    if (i13 < 1) {
                                                        i13 = 1;
                                                    }
                                                    if (i12 <= i13) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            iCenterX = rect2.centerX();
                                            i11 = rect3.left;
                                            if (iCenterX > i11) {
                                                i12 = i11 - rect2.right;
                                                iMax = Math.max(rect2.height(), rect3.height());
                                                if (iMax < 1) {
                                                    iMax = 1;
                                                }
                                                i13 = (int) (iMax * 0.4f);
                                                if (i13 < 1) {
                                                    i13 = 1;
                                                }
                                                if (i12 <= i13) {
                                                    break;
                                                    break;
                                                }
                                            }
                                        }
                                        i15++;
                                        chValueOf = ch2;
                                        arrayList3 = arrayList2;
                                        it3 = it;
                                        next = lineInfo;
                                        it4 = it2;
                                    }
                                    i15++;
                                    chValueOf = ch2;
                                    arrayList3 = arrayList2;
                                    it3 = it;
                                    next = lineInfo;
                                    it4 = it2;
                                }
                                int i18 = i15;
                                if (i18 >= 0) {
                                    m8265f('@', (Rect) arrayListM15766x0.remove(i18), ch4, idCollector);
                                    ch4 = '@';
                                }
                            }
                            m8265f(cCharValue, charInfo.getRect(), ch4, idCollector);
                            rect = rect;
                            ch3 = ch5;
                            ch4 = ch2;
                            arrayList3 = arrayList2;
                            it3 = it;
                            next = lineInfo;
                        } else {
                            if (idCollector.m8268b()) {
                                loggerBase.mo6511c(AbstractC8471a.m17545f(sb2.length(), "[si_c] terminate:out-of-validRect, "), new Object[0]);
                                idCollector.m8267a(true);
                            }
                            ch3 = ch5;
                            ch4 = ch3;
                        }
                    } else {
                        rect = rect;
                        ch3 = ch5;
                    }
                }
                Character ch6 = ch3;
                ArrayList arrayList4 = arrayList3;
                Iterator<OcrData.LineInfo> it5 = it3;
                OcrData.LineInfo lineInfo2 = next;
                boolean z11 = i14 == AbstractC7333p.m15778h(lineInfo2.getWordList());
                if (!z9 || !z11) {
                    if (idCollector.m8268b()) {
                        loggerBase.mo6511c(AbstractC8471a.m17545f(sb2.length(), "[si_c] terminate:word-end, "), new Object[0]);
                    }
                    idCollector.m8267a(idCollector.m8268b());
                }
                i14++;
                rect = rect;
                ch3 = ch6;
                arrayList3 = arrayList4;
                it3 = it5;
                next = lineInfo2;
            }
        }
        ArrayList arrayList5 = arrayList3;
        if (idCollector.m8268b()) {
            loggerBase.mo6511c(AbstractC8471a.m17545f(sb2.length(), "[si_c] terminate:scan-end, "), new Object[0]);
        }
        idCollector.m8267a(idCollector.m8268b());
        return arrayList5;
    }
}
