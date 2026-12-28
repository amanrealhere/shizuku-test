package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextLinks;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.NamedTextExtractor;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextBuilder;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextKt;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.DeepskyEngineLock;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextClassificationWrapper;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventParameter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p425rk.C8952a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/NamedTextExtractor;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class NamedTextExtractor implements Analyzer {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f16454e = 0;

    /* JADX INFO: renamed from: a */
    public final Context f16455a;

    /* JADX INFO: renamed from: b */
    public final DeepskyTextExtractor f16456b;

    /* JADX INFO: renamed from: c */
    public final SocialEntityExtractor f16457c;

    /* JADX INFO: renamed from: d */
    public final TextClassificationWrapper f16458d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/NamedTextExtractor$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public NamedTextExtractor(Context context, SolutionConfig solutionConfig, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f16455a = context;
        this.f16456b = new DeepskyTextExtractor(screenAiEngineConfiguration);
        this.f16457c = new SocialEntityExtractor();
        this.f16458d = new TextClassificationWrapper(context);
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, final List list, ScreenAiOption screenAiOption, final ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) {
        List listMo7833d;
        OcrData ocrData;
        Iterator it;
        OcrData ocrData2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Rect rect;
        ScreenAiSubFeature screenAiSubFeature = screenAiOption.f16503b;
        if (screenAiSubFeature == ScreenAiSubFeature.NAMED_TEXT_FULL) {
            final int i11 = 0;
            List entityList = mo7833d(screenAiOption, ScreenAiContextKt.m7841a(new Function1() { // from class: qk.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i12 = i11;
                    Unit unit = Unit.f28134a;
                    List list2 = list;
                    ScreenAiContext screenAiContext2 = screenAiContext;
                    ScreenAiContextBuilder screenAiContext3 = (ScreenAiContextBuilder) obj;
                    switch (i12) {
                        case 0:
                            int i13 = NamedTextExtractor.f16454e;
                            AbstractC6405j.m14278f(screenAiContext3, "$this$screenAiContext");
                            screenAiContext3.m7839a(screenAiContext2);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list2) {
                                if (obj2 instanceof TextEntity) {
                                    arrayList.add(obj2);
                                }
                            }
                            screenAiContext3.f16487c = arrayList;
                            break;
                        default:
                            int i14 = NamedTextExtractor.f16454e;
                            AbstractC6405j.m14278f(screenAiContext3, "$this$screenAiContext");
                            screenAiContext3.m7839a(screenAiContext2);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : list2) {
                                if (obj3 instanceof TextEntity) {
                                    arrayList2.add(obj3);
                                }
                            }
                            screenAiContext3.f16487c = arrayList2;
                            break;
                    }
                    return unit;
                }
            }));
            ScreenAiContextBuilder screenAiContextBuilder = new ScreenAiContextBuilder();
            screenAiContextBuilder.m7839a(screenAiContext);
            AbstractC6405j.m14278f(entityList, "entityList");
            screenAiContextBuilder.f16487c = entityList;
            listMo7833d = AbstractC7332o.m15744f0(entityList, this.f16457c.mo8047b(this.f16455a, bitmap, list, screenAiOption, new ScreenAiContext(screenAiContextBuilder.f16485a, screenAiContextBuilder.f16486b, screenAiContextBuilder.f16487c, screenAiContextBuilder.f16488d, screenAiContextBuilder.f16489e, screenAiContextBuilder.f16490f, screenAiContextBuilder.f16491g)));
        } else if (screenAiSubFeature == ScreenAiSubFeature.NAMED_TEXT_ESSENTIAL) {
            final int i12 = 1;
            listMo7833d = mo7833d(screenAiOption, ScreenAiContextKt.m7841a(new Function1() { // from class: qk.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i13 = i12;
                    Unit unit = Unit.f28134a;
                    List list2 = list;
                    ScreenAiContext screenAiContext2 = screenAiContext;
                    ScreenAiContextBuilder screenAiContext3 = (ScreenAiContextBuilder) obj;
                    switch (i13) {
                        case 0:
                            int i14 = NamedTextExtractor.f16454e;
                            AbstractC6405j.m14278f(screenAiContext3, "$this$screenAiContext");
                            screenAiContext3.m7839a(screenAiContext2);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list2) {
                                if (obj2 instanceof TextEntity) {
                                    arrayList.add(obj2);
                                }
                            }
                            screenAiContext3.f16487c = arrayList;
                            break;
                        default:
                            int i15 = NamedTextExtractor.f16454e;
                            AbstractC6405j.m14278f(screenAiContext3, "$this$screenAiContext");
                            screenAiContext3.m7839a(screenAiContext2);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : list2) {
                                if (obj3 instanceof TextEntity) {
                                    arrayList2.add(obj3);
                                }
                            }
                            screenAiContext3.f16487c = arrayList2;
                            break;
                    }
                    return unit;
                }
            }));
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof TextEntity) {
                    arrayList.add(obj);
                }
            }
            TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
            C7339v c7339v = C7339v.f30921a;
            if (textEntity == null || (ocrData = textEntity.f16755b) == null) {
                listMo7833d = c7339v;
            } else {
                TextClassificationWrapper textClassificationWrapper = this.f16458d;
                textClassificationWrapper.getClass();
                OcrDataUtils.f13439a.getClass();
                String str6 = " ";
                int i13 = 0;
                String strM21691l = AbstractC12172v.m21691l(OcrDataUtils.m6708b(ocrData), "\n", " ", false);
                ArrayList arrayList2 = new ArrayList();
                TextClassifier textClassifier = textClassificationWrapper.f17617a;
                String str7 = IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME;
                String str8 = "address";
                Collection<TextLinks.TextLink> links = textClassifier.generateLinks(TextClassificationWrapper.m8269a(strM21691l, AbstractC7333p.m15780j(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME, "address"))).getLinks();
                AbstractC6405j.m14277e(links, "getLinks(...)");
                Iterator it2 = AbstractC7332o.m15718F(links).iterator();
                while (it2.hasNext()) {
                    TextLinks.TextLink textLink = (TextLinks.TextLink) it2.next();
                    String entity = textLink.getEntity(i13);
                    int iHashCode = entity.hashCode();
                    if (iHashCode == -1147692044) {
                        it = it2;
                        ocrData2 = ocrData;
                        String str9 = strM21691l;
                        String str10 = str6;
                        str = str7;
                        str2 = str8;
                        if (entity.equals(str2)) {
                            String str11 = str9;
                            String strSubstring = str11.substring(textLink.getStart(), textLink.getEnd());
                            AbstractC6405j.m14277e(strSubstring, "substring(...)");
                            String input = AbstractC12165o.m21669X(strSubstring).toString();
                            Pattern patternCompile = Pattern.compile("\\s+");
                            AbstractC6405j.m14277e(patternCompile, "compile(...)");
                            AbstractC6405j.m14278f(input, "input");
                            Matcher matcher = patternCompile.matcher(input);
                            String str12 = str10;
                            String strReplaceAll = matcher.replaceAll(str12);
                            AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
                            ArrayList arrayList3 = new ArrayList();
                            Iterator<OcrData.BlockInfo> it3 = ocrData2.getBlockList().iterator();
                            while (it3.hasNext()) {
                                Iterator<OcrData.LineInfo> it4 = it3.next().getLineList().iterator();
                                while (it4.hasNext()) {
                                    for (OcrData.WordInfo wordInfo : it4.next().getWordList()) {
                                        arrayList3.add(new Pair(wordInfo.toString(), wordInfo.getRect()));
                                    }
                                }
                            }
                            List listM21661P = AbstractC12165o.m21661P(strReplaceAll, new String[]{str12}, 6);
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj2 : listM21661P) {
                                if (((String) obj2).length() > 0) {
                                    arrayList4.add(obj2);
                                }
                            }
                            if (arrayList4.isEmpty()) {
                                rect = new Rect(0, 0, 0, 0);
                                str3 = str11;
                                str4 = str12;
                                str5 = strSubstring;
                            } else {
                                int size = arrayList3.size();
                                List list2 = c7339v;
                                int i14 = 0;
                                int size2 = 0;
                                while (true) {
                                    if (i14 >= size) {
                                        str3 = str11;
                                        str4 = str12;
                                        str5 = strSubstring;
                                        break;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    int i15 = size;
                                    int i16 = i14;
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 >= arrayList4.size() || i16 >= arrayList3.size()) {
                                            str3 = str11;
                                            str4 = str12;
                                            str5 = strSubstring;
                                            break;
                                        }
                                        Pair pair = (Pair) arrayList3.get(i16);
                                        str3 = str11;
                                        String str13 = (String) pair.f28131a;
                                        Rect rect2 = (Rect) pair.f28132b;
                                        str4 = str12;
                                        String str14 = (String) arrayList4.get(i17);
                                        str5 = strSubstring;
                                        if (!AbstractC12165o.m21672s(str13, str14, true) && !AbstractC12165o.m21672s(str14, str13, true)) {
                                            if (!arrayList5.isEmpty()) {
                                                break;
                                            }
                                        } else {
                                            arrayList5.add(rect2);
                                            i17++;
                                        }
                                        i16++;
                                        strSubstring = str5;
                                        str11 = str3;
                                        str12 = str4;
                                    }
                                    if (arrayList5.size() > size2) {
                                        size2 = arrayList5.size();
                                        list2 = arrayList5;
                                    }
                                    if (i17 == arrayList4.size()) {
                                        break;
                                    }
                                    i14++;
                                    size = i15;
                                    strSubstring = str5;
                                    str11 = str3;
                                    str12 = str4;
                                }
                                if (list2.isEmpty()) {
                                    rect = new Rect(0, 0, 0, 0);
                                } else {
                                    rect = new Rect((Rect) list2.get(0));
                                    Iterator it5 = list2.iterator();
                                    while (it5.hasNext()) {
                                        rect.union((Rect) it5.next());
                                    }
                                }
                                arrayList2.add(new NamedTextEntity(rect, r26.getConfidenceScore(str2), new EntityData.EntityInfo(str5, "address", c7339v, c7339v, c7339v, textLink.getConfidenceScore(str2), null, null, 0, 0, 960, null)));
                            }
                            arrayList2.add(new NamedTextEntity(rect, r26.getConfidenceScore(str2), new EntityData.EntityInfo(str5, "address", c7339v, c7339v, c7339v, textLink.getConfidenceScore(str2), null, null, 0, 0, 960, null)));
                        } else {
                            str3 = str9;
                            str4 = str10;
                        }
                    } else if (iHashCode == 1793702779 && entity.equals(str7)) {
                        Iterator it6 = AbstractC7329l.m15704u(new String[]{textLink.getExtras().getString(EventParameter.FIELD_START_DATE), textLink.getExtras().getString(EventParameter.FIELD_END_DATE)}).iterator();
                        while (it6.hasNext()) {
                            arrayList2.add(new NamedTextEntity(new Rect(i13, i13, i13, i13), textLink.getConfidenceScore(str7), new EntityData.EntityInfo((String) it6.next(), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME, c7339v, c7339v, c7339v, textLink.getConfidenceScore(str7), null, null, 0, 0, 960, null)));
                            it2 = it2;
                            str8 = str8;
                            ocrData = ocrData;
                            str7 = str7;
                            textLink = textLink;
                            str6 = str6;
                            i13 = 0;
                            strM21691l = strM21691l;
                        }
                        it = it2;
                        ocrData2 = ocrData;
                        String str15 = strM21691l;
                        str = str7;
                        str2 = str8;
                        str3 = str15;
                        str4 = str6;
                    } else {
                        it = it2;
                        ocrData2 = ocrData;
                        str3 = strM21691l;
                        str4 = str6;
                        str = str7;
                        str2 = str8;
                    }
                    it2 = it;
                    str8 = str2;
                    strM21691l = str3;
                    ocrData = ocrData2;
                    str7 = str;
                    str6 = str4;
                    i13 = 0;
                }
                listMo7833d = arrayList2;
            }
        }
        c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, listMo7833d, null));
        return Unit.f28134a;
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: d */
    public final List mo7833d(ScreenAiOption screenAiOption, final ScreenAiContext screenAiContext) {
        final DeepskyTextExtractor deepskyTextExtractor = this.f16456b;
        deepskyTextExtractor.getClass();
        final Context context = this.f16455a;
        AbstractC6405j.m14278f(context, "context");
        DeepskyEngineLock deepskyEngineLock = DeepskyEngineLock.f16967a;
        DeepskyEngineLock.Engine engine = DeepskyEngineLock.Engine.ENTITY_EXTRACTION;
        Function0 function0 = new Function0() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                OcrData ocrData;
                DeepskyTextExtractor.Companion companion = DeepskyTextExtractor.f17572b;
                ArrayList arrayList = new ArrayList();
                ScreenAiContext screenAiContext2 = screenAiContext;
                List list = screenAiContext2.f16480c;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof TextEntity) {
                        arrayList2.add(obj);
                    }
                }
                TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList2);
                if (textEntity != null && (ocrData = textEntity.f16755b) != null) {
                    Rect rect = screenAiContext2.f16478a;
                    Context context2 = context;
                    if (rect == null) {
                        context2.getDisplay().getDisplayId();
                        Point pointM6350y = DeviceUtils.m6350y(context2);
                        rect = new Rect(0, 0, pointM6350y.x, pointM6350y.y);
                    }
                    List<OcrData.BlockInfo> blockList = ocrData.getBlockList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : blockList) {
                        if (Rect.intersects(rect, ((OcrData.BlockInfo) obj2).getRect())) {
                            arrayList3.add(obj2);
                        }
                    }
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new DeepskyTextExtractor$analyze$2$1(arrayList3, deepskyTextExtractor, context2, ocrData, arrayList, null));
                }
                return arrayList;
            }
        };
        deepskyEngineLock.getClass();
        return (List) DeepskyEngineLock.m8044a(engine, "DeepskyTextExtractor", function0);
    }
}
