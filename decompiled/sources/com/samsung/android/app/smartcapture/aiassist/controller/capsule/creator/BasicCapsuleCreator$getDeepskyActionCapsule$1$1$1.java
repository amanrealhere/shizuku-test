package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextClassificationWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.C7339v;
import p233j4.C6078q0;
import p522w9.AbstractC11267qe;
import p554xk.C12033a;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1", m18691f = "BasicCapsuleCreator.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f10926H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ MultimodalEntity f10927L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ActionManager f10928M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BasicCapsuleCreator f10929e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ActionType f10930f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f10931s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1(BasicCapsuleCreator basicCapsuleCreator, ActionType actionType, boolean z9, boolean z11, MultimodalEntity multimodalEntity, ActionManager actionManager, Continuation continuation) {
        super(2, continuation);
        this.f10929e = basicCapsuleCreator;
        this.f10930f = actionType;
        this.f10931s = z9;
        this.f10926H = z11;
        this.f10927L = multimodalEntity;
        this.f10928M = actionManager;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1(this.f10929e, this.f10930f, this.f10931s, this.f10926H, this.f10927L, this.f10928M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws PendingIntent.CanceledException {
        BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1 basicCapsuleCreator$getDeepskyActionCapsule$1$1$1 = (BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        basicCapsuleCreator$getDeepskyActionCapsule$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws PendingIntent.CanceledException {
        String string;
        Object next;
        String actionId;
        OcrData ocrData;
        List<OcrData.BlockInfo> blockList;
        String strM15727O;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        BasicCapsuleCreator basicCapsuleCreator = this.f10929e;
        Context context = basicCapsuleCreator.f10905a;
        LoggerBase loggerBase = basicCapsuleCreator.f10919j;
        loggerBase.m6514d("MultimodalEntityCapsule onClick " + this.f10930f, new Object[0]);
        boolean z9 = this.f10931s;
        ActionManager actionManager = this.f10928M;
        if (z9) {
            Bitmap bitmap = this.f10926H ? basicCapsuleCreator.f10906b : basicCapsuleCreator.m5737a();
            ScreenAiViewModel screenAiViewModel = basicCapsuleCreator.f10911g;
            screenAiViewModel.getClass();
            AbstractC6405j.m14278f(bitmap, "bitmap");
            MultimodalEntity multimodalEntity = this.f10927L;
            List list = screenAiViewModel.m5643r(bitmap, multimodalEntity).data;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof MultimodalEntity) {
                    arrayList.add(obj2);
                }
            }
            MultimodalEntity multimodalEntity2 = (MultimodalEntity) AbstractC7332o.m15722J(arrayList);
            if (multimodalEntity2 == null) {
                multimodalEntity2 = multimodalEntity;
            }
            if (multimodalEntity2.f16692g != null) {
                loggerBase.mo6511c("MultimodalEntity is extracted", new Object[0]);
                new ActionManager(context, multimodalEntity2.f16691f, BasicCapsuleCreator.m5738b(multimodalEntity2)).runAction();
            } else {
                loggerBase.mo6511c("MultimodalEntity is not extracted", new Object[0]);
                int i11 = BasicCapsuleCreator.WhenMappings.f10921a[multimodalEntity.f16688c.ordinal()];
                C6078q0 c6078q0 = null;
                if (i11 == 4 || i11 == 5) {
                    TextClassificationWrapper textClassificationWrapper = new TextClassificationWrapper(context);
                    TextData textData = basicCapsuleCreator.f10910f;
                    if (textData == null || (ocrData = textData.getOcrData()) == null || (blockList = ocrData.getBlockList()) == null || (strM15727O = AbstractC7332o.m15727O(blockList, "\n\n", null, null, new C12033a(14), 30)) == null || (string = AbstractC12165o.m21669X(strM15727O).toString()) == null) {
                        string = "";
                    }
                    TextClassification textClassificationM8270b = TextClassificationWrapper.m8270b(textClassificationWrapper, string, null, null, 14);
                    List<RemoteAction> actions = textClassificationM8270b.getActions();
                    if (actions == null) {
                        actions = C7339v.f30921a;
                    }
                    Iterator<T> it = actions.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        actionId = TextClassifierExtraUtils.getActionId(textClassificationM8270b, (RemoteAction) next);
                        AbstractC6405j.m14277e(actionId, "getActionId(...)");
                    } while (!actionId.equals("sec.actions.intent.CREATE_EVENT"));
                    RemoteAction remoteAction = (RemoteAction) next;
                    if (remoteAction != null) {
                        c6078q0 = new C6078q0(25, remoteAction);
                    }
                }
                if (c6078q0 != null) {
                    loggerBase.mo6511c("fallbackAction is extracted", new Object[0]);
                    c6078q0.invoke();
                } else {
                    loggerBase.mo6511c("fallbackAction is not extracted", new Object[0]);
                    actionManager.runAction();
                }
            }
        } else {
            actionManager.runAction();
        }
        basicCapsuleCreator.f10909e.invoke(Boolean.FALSE);
        return Unit.f28134a;
    }
}
