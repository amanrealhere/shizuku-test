package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.BoardingpassPostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.CouponPostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.EventPostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.MediaPostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.MembershipPostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.PlacePostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.PostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.PostClassifierFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.ReservationPostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.ShoppingPostClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.TransportPostClassifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/PostClassificationSolutionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PostClassificationSolutionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: a */
    public final Configuration.ScreenAiEngineConfiguration f17165a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17166b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/PostClassificationSolutionAdapter$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public PostClassificationSolutionAdapter(SolutionConfig solutionConfig, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        this.f17165a = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f17166b = Logger.Companion.m6513b("PostClassificationSolutionAdapter");
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        PostClassifier couponPostClassifier;
        ArrayList arrayList;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof MultimodalEntity) {
                arrayList2.add(obj);
            }
        }
        LoggerBase loggerBase = this.f17166b;
        loggerBase.m6514d("multimodalEntityList in: " + arrayList2, new Object[0]);
        if (this.f17165a.m6883A0()) {
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((MultimodalEntity) it.next()).f16688c);
            }
            List listM15712B = AbstractC7332o.m15712B(arrayList3);
            EnumEntries<Classification> enumEntriesM7871a = Classification.m7871a();
            ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(enumEntriesM7871a, 10));
            for (Classification classification : enumEntriesM7871a) {
                PostClassifierFactory.f17518a.getClass();
                AbstractC6405j.m14278f(classification, "classification");
                switch (PostClassifierFactory.WhenMappings.f17519a[classification.ordinal()]) {
                    case 1:
                        couponPostClassifier = new CouponPostClassifier();
                        break;
                    case 2:
                        couponPostClassifier = new BoardingpassPostClassifier();
                        break;
                    case 3:
                        couponPostClassifier = new PlacePostClassifier();
                        break;
                    case 4:
                        couponPostClassifier = new MediaPostClassifier();
                        break;
                    case 5:
                        couponPostClassifier = new EventPostClassifier();
                        break;
                    case 6:
                        couponPostClassifier = new ShoppingPostClassifier();
                        break;
                    case 7:
                        couponPostClassifier = new TransportPostClassifier();
                        break;
                    case 8:
                        couponPostClassifier = new MembershipPostClassifier();
                        break;
                    case 9:
                        couponPostClassifier = new ReservationPostClassifier();
                        break;
                    default:
                        couponPostClassifier = null;
                        break;
                }
                if (couponPostClassifier == null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (((MultimodalEntity) obj2).f16688c == classification) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        if (((MultimodalEntity) obj3).f16688c == classification) {
                            arrayList5.add(obj3);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj4 : arrayList5) {
                        if (couponPostClassifier.mo8234a(listM15712B)) {
                            arrayList6.add(obj4);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj5 : arrayList6) {
                        if (couponPostClassifier.mo8235b(context, (MultimodalEntity) obj5, collectedOnScreenEntityList)) {
                            arrayList7.add(obj5);
                        }
                    }
                    ArrayList arrayList8 = new ArrayList(AbstractC7333p.m15774d(arrayList7, 10));
                    Iterator it2 = arrayList7.iterator();
                    while (it2.hasNext()) {
                        arrayList8.add(couponPostClassifier.mo8236c(context, (MultimodalEntity) it2.next(), collectedOnScreenEntityList));
                    }
                    arrayList = arrayList8;
                }
                arrayList4.add(arrayList);
            }
            arrayList2 = AbstractC7333p.m15776f(arrayList4);
        }
        loggerBase.m6514d("multimodalEntityList out: " + arrayList2, new Object[0]);
        return arrayList2;
    }
}
