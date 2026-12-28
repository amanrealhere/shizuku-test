package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/OpenGraphSolutionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OpenGraphSolutionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17134a;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/OpenGraphSolutionAdapter$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public OpenGraphSolutionAdapter(SolutionConfig solutionConfig, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        Logger.f13199a.getClass();
        this.f17134a = Logger.Companion.m6513b("OpenGraphSolutionAdapter");
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) throws Throwable {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList<MultimodalEntity> arrayList = new ArrayList();
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new OpenGraphSolutionAdapter$getOpenGraphResults$1(screenAiContext, this, context, bitmap, collectedOnScreenEntityList, screenAiOption, arrayList, null));
        Uri uri = screenAiContext.f16479b;
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        for (MultimodalEntity multimodalEntity : arrayList) {
            AbstractC6405j.m14275c(uri);
            multimodalEntity.getClass();
            multimodalEntity.f16691f = uri;
            arrayList2.add(multimodalEntity);
        }
        return arrayList2;
    }
}
