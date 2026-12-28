package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import ag.C0255a;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.ClassificationMethod;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.voteresolver.RuleBasedVoteResolver;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.voteresolver.VisionTextBasedVoteResolver;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.voteresolver.VoteResolver;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.voteresolver.VoteResolverFactory;
import com.samsung.android.app.smartcapture.solution.util.HomeScreenDetector;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/ClassificationSolutionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ClassificationSolutionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f17067d = 0;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17068a;

    /* JADX INFO: renamed from: b */
    public final Configuration.ScreenAiEngineConfiguration f17069b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f17070c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/ClassificationSolutionAdapter$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17071a;

        static {
            int[] iArr = new int[Configuration.SmallVisionLanguageModel.values().length];
            try {
                iArr[Configuration.SmallVisionLanguageModel.TINY_CLIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Configuration.SmallVisionLanguageModel.CLIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Configuration.SmallVisionLanguageModel.TINYVIT_MINILM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17071a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public ClassificationSolutionAdapter(SolutionConfig solutionConfig, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        this.f17068a = solutionConfig;
        this.f17069b = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f17070c = Logger.Companion.m6513b("ClassificationSolutionAdapter");
    }

    /* JADX INFO: renamed from: c */
    public static final ArrayList m8104c(ClassificationSolutionAdapter classificationSolutionAdapter, List list, String str) {
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MultimodalEntity multimodalEntity = (MultimodalEntity) it.next();
            multimodalEntity.getClass();
            multimodalEntity.f16694i = str;
            arrayList.add(multimodalEntity);
        }
        return arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: a */
    public final void mo8046a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f17070c.mo6511c("release", new Object[0]);
        Classifier classifierM8105d = m8105d();
        if (classifierM8105d != null) {
            classifierM8105d.release();
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        Pair pair;
        VoteResolver visionTextBasedVoteResolver;
        List list;
        List listMo8238a;
        List list2;
        Uri EMPTY;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        Map map = screenAiContext.f16483f;
        Uri uri = screenAiContext.f16479b;
        LoggerBase loggerBase = this.f17070c;
        loggerBase.mo6511c("analyze", new Object[0]);
        ArrayList<BarcodeEntity> arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof BarcodeEntity) {
                arrayList.add(obj);
            }
        }
        for (BarcodeEntity barcodeEntity : arrayList) {
            loggerBase.mo6511c("BarcodeEntity found: " + barcodeEntity.f16651e, new Object[0]);
            C13113q c13113q = new C13113q();
            c13113q.m22593y("Classification", "BarcodeQR");
            C13113q c13113q2 = new C13113q();
            c13113q2.m22593y("QrCodeValue", barcodeEntity.f16650d);
            c13113q2.m22593y("QrCodeType", barcodeEntity.f16651e.name());
            c13113q.m22590v("BarcodeQR", c13113q2);
            barcodeEntity.f16652f = c13113q;
            if (uri == null) {
                EMPTY = Uri.EMPTY;
                AbstractC6405j.m14277e(EMPTY, "EMPTY");
            } else {
                EMPTY = uri;
            }
            barcodeEntity.f16653g = EMPTY;
        }
        HomeScreenDetector.f17633a.getClass();
        boolean zM8294a = HomeScreenDetector.m8294a(context, bitmap, collectedOnScreenEntityList, screenAiContext);
        C7339v c7339v = C7339v.f30921a;
        if (zM8294a) {
            loggerBase.mo6511c("skip classification on the home screen", new Object[0]);
            return c7339v;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof TextEntity) {
                arrayList2.add(obj2);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList2);
        List list3 = (textEntity == null || (list2 = textEntity.f16757d) == null) ? c7339v : list2;
        loggerBase.mo6511c("Detected languages: " + list3, new Object[0]);
        if (this.f17069b.m6884B0()) {
            C6237f c6237f = AbstractC0899k0.f3948a;
            pair = (Pair) AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new ClassificationSolutionAdapter$analyze$2(context, bitmap, screenAiContext, screenAiOption, this, collectedOnScreenEntityList, null));
        } else {
            pair = new Pair(c7339v, c7339v);
        }
        List list4 = (List) pair.f28131a;
        List list5 = (List) pair.f28132b;
        EnumEntries<Classification> enumEntriesM7871a = Classification.m7871a();
        ArrayList arrayList3 = new ArrayList();
        for (Classification classification : enumEntriesM7871a) {
            VoteResolverFactory.f17521a.getClass();
            AbstractC6405j.m14278f(classification, "classification");
            switch (VoteResolverFactory.WhenMappings.f17522a[classification.ordinal()]) {
                case 1:
                    visionTextBasedVoteResolver = new VisionTextBasedVoteResolver();
                    break;
                case 2:
                    visionTextBasedVoteResolver = new RuleBasedVoteResolver();
                    break;
                case 3:
                    visionTextBasedVoteResolver = new VisionTextBasedVoteResolver();
                    break;
                case 4:
                    visionTextBasedVoteResolver = new RuleBasedVoteResolver();
                    break;
                case 5:
                    visionTextBasedVoteResolver = new VisionTextBasedVoteResolver();
                    break;
                case 6:
                    visionTextBasedVoteResolver = new VisionTextBasedVoteResolver();
                    break;
                case 7:
                    visionTextBasedVoteResolver = new VisionTextBasedVoteResolver();
                    break;
                case 8:
                    visionTextBasedVoteResolver = new RuleBasedVoteResolver();
                    break;
                case 9:
                    visionTextBasedVoteResolver = new VisionTextBasedVoteResolver();
                    break;
                default:
                    visionTextBasedVoteResolver = null;
                    break;
            }
            if (visionTextBasedVoteResolver != null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list4) {
                    if (((MultimodalEntity) obj3).f16688c == classification) {
                        arrayList4.add(obj3);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : list5) {
                    List list6 = list5;
                    if (((MultimodalEntity) obj4).f16688c == classification) {
                        arrayList5.add(obj4);
                    }
                    list5 = list6;
                }
                list = list5;
                List list7 = arrayList5;
                if (map.get(classification) != ClassificationMethod.RULE_AND_SMALL_MODEL) {
                    list7 = null;
                }
                if (list7 == null) {
                    list7 = c7339v;
                }
                listMo8238a = visionTextBasedVoteResolver.mo8238a(collectedOnScreenEntityList, arrayList4, list7);
            } else {
                list = list5;
                listMo8238a = null;
            }
            if (listMo8238a == null) {
                listMo8238a = c7339v;
            }
            AbstractC7337t.m15788r(arrayList3, listMo8238a);
            list5 = list;
        }
        ArrayList<MultimodalEntity> arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList3);
        loggerBase.mo6511c(AbstractC2834b.m8492i("results: ", AbstractC7332o.m15727O(arrayListM15766x0, null, null, null, new C0255a(2), 31)), new Object[0]);
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        ArrayList<MultimodalEntity> arrayList6 = new ArrayList(AbstractC7333p.m15774d(arrayListM15766x0, 10));
        for (MultimodalEntity multimodalEntity : arrayListM15766x0) {
            AbstractC6405j.m14275c(uri);
            multimodalEntity.getClass();
            multimodalEntity.f16691f = uri;
            arrayList6.add(multimodalEntity);
        }
        ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(arrayList6, 10));
        for (MultimodalEntity multimodalEntity2 : arrayList6) {
            multimodalEntity2.getClass();
            multimodalEntity2.f16693h = list3;
            arrayList7.add(multimodalEntity2);
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : arrayList7) {
            if (map.containsKey(((MultimodalEntity) obj5).f16688c)) {
                arrayList8.add(obj5);
            }
        }
        return arrayList8;
    }

    /* JADX INFO: renamed from: d */
    public final Classifier m8105d() {
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f17069b;
        Configuration.SmallVisionLanguageModel smallVisionLanguageModelM6895M0 = screenAiEngineConfiguration.m6895M0();
        int i11 = smallVisionLanguageModelM6895M0 == null ? -1 : WhenMappings.f17071a[smallVisionLanguageModelM6895M0.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return new ClipMultimodalClassifier(screenAiEngineConfiguration);
        }
        if (i11 != 3) {
            return null;
        }
        return new TinyVitMiniLmClassifier(this.f17068a);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    public final void initialize(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f17070c.mo6511c(ScpmApiContract.Method.INITIALIZE, new Object[0]);
        Classifier classifierM8105d = m8105d();
        if (classifierM8105d != null) {
            classifierM8105d.initialize(context);
        }
    }
}
