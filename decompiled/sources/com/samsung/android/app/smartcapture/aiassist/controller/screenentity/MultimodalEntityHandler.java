package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleType;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.DelayedSALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.MultimodalEntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import mu.AbstractC7332o;
import p426rm.C8956d;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/MultimodalEntityHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityProcessable;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MultimodalEntityHandler implements ScreenEntityProcessable {

    /* JADX INFO: renamed from: a */
    public final Context f11543a;

    /* JADX INFO: renamed from: b */
    public final DataCollector f11544b;

    /* JADX INFO: renamed from: c */
    public final ScreenAiFeature f11545c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f11546d;

    /* JADX INFO: renamed from: e */
    public AiSelectMainLayoutBinding f11547e;

    /* JADX INFO: renamed from: f */
    public ContextualActionController f11548f;

    public MultimodalEntityHandler(Context context, DataCollector dataCollector) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        this.f11543a = context;
        this.f11544b = dataCollector;
        this.f11545c = ScreenAiFeature.MULTIMODAL_INFERENCE;
        Logger.f13199a.getClass();
        this.f11546d = Logger.Companion.m6513b("MultimodalEntityHandler");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ScreenAiFeature getF11575b() {
        return this.f11545c;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: b */
    public final void mo5877b(List list) {
        DataCollector dataCollector;
        boolean z9;
        MultimodalEntityCapsule multimodalEntityCapsuleM5544b;
        ContextualCapsuleAdaptor contextualCapsuleAdaptor;
        AbstractC6405j.m14278f(list, "list");
        if (this.f11547e == null || this.f11548f == null) {
            this.f11546d.mo6510b("MultimodalEntityHandler is not initialized", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MultimodalEntity) {
                arrayList.add(obj);
            }
        }
        ConfigurationRepository.f12930a.getClass();
        Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
        boolean z11 = aiSelectConfigurationM6774O != null && aiSelectConfigurationM6774O.m6803i0();
        ArrayList<MultimodalEntity> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            MultimodalEntity multimodalEntity = (MultimodalEntity) obj2;
            if (z11 || !multimodalEntity.f16689d) {
                arrayList2.add(obj2);
            }
        }
        for (MultimodalEntity entity : arrayList2) {
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f11547e;
            if (aiSelectMainLayoutBinding == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            PreInteractionView preInteractionView = aiSelectMainLayoutBinding.f11951r2;
            ContextualActionController contextualActionController = this.f11548f;
            if (contextualActionController == null) {
                AbstractC6405j.m14283k("contextualActionController");
                throw null;
            }
            Context context = contextualActionController.f10223a;
            AbstractC6405j.m14275c(preInteractionView);
            AbstractC6405j.m14278f(entity, "entity");
            Classification classification = entity.f16688c;
            int[] iArr = ContextualActionController.WhenMappings.f10231a;
            int i11 = iArr[classification.ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5) {
                Rune.f13043a.getClass();
                boolean zM6394m = Rune.m6394m();
                contextualActionController.f10224b.getClass();
                boolean zM5636q = ScreenAiViewModel.m5636q(context) & zM6394m;
                int i12 = iArr[classification.ordinal()];
                if (i12 == 1 || i12 == 2 || i12 == 3) {
                    z9 = false;
                    multimodalEntityCapsuleM5544b = contextualActionController.m5544b(entity, false);
                } else if ((i12 == 4 || i12 == 5) && zM5636q) {
                    multimodalEntityCapsuleM5544b = contextualActionController.m5544b(entity, true);
                    z9 = false;
                } else {
                    z9 = false;
                    multimodalEntityCapsuleM5544b = null;
                }
                if (multimodalEntityCapsuleM5544b != null) {
                    View viewInflate = contextualActionController.f10227e.inflate(R.layout.ai_select_capsule_contextual_capsule_view, preInteractionView, z9);
                    AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView");
                    ContextualCapsuleView contextualCapsuleView = (ContextualCapsuleView) viewInflate;
                    contextualCapsuleView.m5557b(multimodalEntityCapsuleM5544b, entity);
                    ContextualCapsuleType.INSTANCE.getClass();
                    contextualCapsuleAdaptor = new ContextualCapsuleAdaptor(context, new RunnableC2794a(12), new C8956d(23), contextualCapsuleView, ContextualCapsuleType.Companion.m5555a(classification));
                } else {
                    contextualCapsuleAdaptor = null;
                }
            } else {
                contextualCapsuleAdaptor = null;
            }
            if (contextualCapsuleAdaptor != null) {
                preInteractionView.m6161h(contextualCapsuleAdaptor);
                DelayedSALoggingHelper.f11966i.getClass();
                DelayedSALoggingHelper delayedSALoggingHelperM5960a = DelayedSALoggingHelper.Companion.m5960a(this.f11543a);
                String entityName = classification.getKey();
                String categoryName = contextualCapsuleAdaptor.f10241l.getContextualActionName();
                String str = (String) AbstractC7332o.m15722J(entity.f16693h);
                if (str == null) {
                    str = "";
                }
                String solution = entity.f16694i;
                ConcurrentHashMap concurrentHashMap = delayedSALoggingHelperM5960a.f11971d;
                AbstractC6405j.m14278f(entityName, "entityName");
                AbstractC6405j.m14278f(categoryName, "categoryName");
                AbstractC6405j.m14278f(solution, "solution");
                Handler handler = delayedSALoggingHelperM5960a.f11970c;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                LoggerBase loggerBase = delayedSALoggingHelperM5960a.f11969b;
                StringBuilder sbM17555p = AbstractC8471a.m17555p("Multimodal action information : ", entityName, " , ", str, " , ");
                sbM17555p.append(solution);
                loggerBase.mo6511c(sbM17555p.toString(), new Object[0]);
                concurrentHashMap.put("type", entityName);
                concurrentHashMap.put("action name", categoryName);
                concurrentHashMap.put("language", str);
                concurrentHashMap.put("solution", solution);
                Handler handler2 = delayedSALoggingHelperM5960a.f11970c;
                if (handler2 != null) {
                    handler2.postDelayed(delayedSALoggingHelperM5960a.f11975h, 2000L);
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            dataCollector = this.f11544b;
            if (!zHasNext) {
                break;
            }
            MultimodalEntity multimodalEntity2 = (MultimodalEntity) it.next();
            ArrayList arrayListM5991c = dataCollector.m5991c(multimodalEntity2.f16686a);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayListM5991c) {
                if (obj3 instanceof TextEntity) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                for (OcrData.LineInfo lineInfo : ((TextEntity) it2.next()).f16756c.getLineList()) {
                    if (Rect.intersects(multimodalEntity2.f16686a, lineInfo.getRect())) {
                        arrayList4.add(lineInfo.toString());
                    }
                }
            }
            if (arrayList4.isEmpty()) {
                TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList3);
                linkedHashMap.put(multimodalEntity2, String.valueOf(textEntity != null ? textEntity.f16756c : null));
            } else {
                linkedHashMap.put(multimodalEntity2, AbstractC7332o.m15727O(arrayList4, " ", null, null, null, 62));
            }
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = this.f11547e;
        if (aiSelectMainLayoutBinding2 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        aiSelectMainLayoutBinding2.f11951r2.m6174v(arrayList2, linkedHashMap);
        dataCollector.m5993e(AbstractC6416u.f28156a.mo14287b(MultimodalEntity.class));
        dataCollector.m5989a(arrayList2);
        dataCollector.m5994f();
    }
}
