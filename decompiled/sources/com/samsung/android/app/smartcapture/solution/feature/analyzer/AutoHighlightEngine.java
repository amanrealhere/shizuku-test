package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.HeroEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TranslatableTextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.SemanticScreenEngine;
import com.samsung.android.app.smartcapture.solution.solutionadapter.herorect.RuleBaseModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p425rk.C8952a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/AutoHighlightEngine;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AutoHighlightEngine implements Analyzer {

    /* JADX INFO: renamed from: a */
    public final Context f16416a;

    /* JADX INFO: renamed from: b */
    public final Configuration.ScreenAiEngineConfiguration f16417b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f16418c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/AutoHighlightEngine$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public AutoHighlightEngine(Context context, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f16416a = context;
        this.f16417b = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f16418c = Logger.Companion.m6513b("AutoHighlightEngine");
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) throws Throwable {
        LoggerBase loggerBase = this.f16418c;
        loggerBase.mo6511c("AutoHighlight analyze", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TranslatableTextEntity) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        List listM15779i = C7339v.f30921a;
        Unit unit = Unit.f28134a;
        if (!zIsEmpty) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((TranslatableTextEntity) it.next()).f16761c) {
                    loggerBase.mo6511c("Screen available for translation --> Emit AUTO_HIGHLIGHT skip", new Object[0]);
                    c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, listM15779i, null));
                    return unit;
                }
            }
        }
        RuleBaseModel ruleBaseModel = new RuleBaseModel();
        Context context = this.f16416a;
        ruleBaseModel.initialize(context);
        HeroEntity heroEntity = (HeroEntity) AbstractC7332o.m15722J(ruleBaseModel.mo8047b(this.f16416a, bitmap, list, screenAiOption, screenAiContext));
        if (heroEntity != null) {
            OnScreenEntity onScreenEntity = heroEntity.f16679c;
            HeroEntity heroEntity2 = ((onScreenEntity instanceof MultimodalEntity) || (onScreenEntity instanceof BarcodeEntity)) ? heroEntity : null;
            if (heroEntity2 != null) {
                c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, AbstractC7333p.m15779i(heroEntity2), null));
                return unit;
            }
        }
        if (screenAiOption.f16503b == ScreenAiSubFeature.SEMANTIC_HIGHLIGHT) {
            SemanticScreenEngine semanticScreenEngine = new SemanticScreenEngine(context, this.f16417b);
            semanticScreenEngine.initialize(context);
            List listMo8047b = semanticScreenEngine.mo8047b(this.f16416a, bitmap, list, screenAiOption, screenAiContext);
            semanticScreenEngine.mo8046a(context);
            HeroEntity heroEntity3 = (HeroEntity) AbstractC7332o.m15722J(listMo8047b);
            if (heroEntity3 != null) {
                c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, AbstractC7333p.m15779i(heroEntity3), null));
                return unit;
            }
        }
        PipelineState pipelineState = PipelineState.END;
        if (heroEntity != null) {
            listM15779i = AbstractC7333p.m15779i(heroEntity);
        }
        c8952a.invoke(new Snapshot(screenAiOption, pipelineState, listM15779i, null));
        return unit;
    }
}
