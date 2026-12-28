package com.samsung.android.app.smartcapture.aiassist.contextual;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditableEvent;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.MultiAddEventActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineErrorCode;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController$getDeepskyActionCapsule$1$1$1", m18691f = "ContextualActionController.kt", m18692l = {238, 240}, m18693m = "invokeSuspend", m18694v = 1)
final class ContextualActionController$getDeepskyActionCapsule$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f10232H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ MultimodalEntity f10233L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ActionManager f10234M;

    /* JADX INFO: renamed from: e */
    public int f10235e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ContextualActionController f10236f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ActionType f10237s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualActionController$getDeepskyActionCapsule$1$1$1(ContextualActionController contextualActionController, ActionType actionType, boolean z9, MultimodalEntity multimodalEntity, ActionManager actionManager, Continuation continuation) {
        super(2, continuation);
        this.f10236f = contextualActionController;
        this.f10237s = actionType;
        this.f10232H = z9;
        this.f10233L = multimodalEntity;
        this.f10234M = actionManager;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ContextualActionController$getDeepskyActionCapsule$1$1$1(this.f10236f, this.f10237s, this.f10232H, this.f10233L, this.f10234M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContextualActionController$getDeepskyActionCapsule$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        if (r13 == r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0133, code lost:
    
        if (r13 == r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0135, code lost:
    
        return r4;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM5545e;
        Classification classification;
        Object objM5545e2;
        ContextualActionController contextualActionController = this.f10236f;
        Context context = contextualActionController.f10223a;
        ScreenAiViewModel screenAiViewModel = contextualActionController.f10224b;
        LoggerBase loggerBase = contextualActionController.f10226d;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10235e;
        Unit unit = Unit.f28134a;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            StringBuilder sb2 = new StringBuilder("MultimodalEntityCapsule onClick ");
            sb2.append(this.f10237s);
            sb2.append(", lmmSupported: ");
            boolean z9 = this.f10232H;
            sb2.append(z9);
            loggerBase.mo6511c(sb2.toString(), new Object[0]);
            if (z9) {
                Rune.f13043a.getClass();
                boolean zM6384c = Rune.m6384c();
                MultimodalEntity multimodalEntity = this.f10233L;
                if (zM6384c && ((classification = multimodalEntity.f16688c) == Classification.EVENT || classification == Classification.RESERVATION)) {
                    this.f10235e = 1;
                    Bitmap bitmap = contextualActionController.f10229g;
                    AbstractC6405j.m14275c(bitmap);
                    Snapshot snapshotM5643r = screenAiViewModel.m5643r(bitmap, multimodalEntity);
                    EditableEvent.Companion companion = EditableEvent.INSTANCE;
                    List list = snapshotM5643r.data;
                    PipelineErrorCode pipelineErrorCode = snapshotM5643r.errorCode;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (obj2 instanceof MultimodalEntity) {
                            arrayList.add(obj2);
                        }
                    }
                    companion.getClass();
                    ArrayList arrayListM5574c = EditableEvent.Companion.m5574c(arrayList);
                    if (arrayListM5574c.isEmpty()) {
                        loggerBase.mo6511c("MultimodalEntity is not extracted, errorCode=" + pipelineErrorCode, new Object[0]);
                        objM5545e2 = contextualActionController.m5545e(pipelineErrorCode, this);
                        if (objM5545e2 != EnumC9174a.COROUTINE_SUSPENDED) {
                        }
                    } else {
                        loggerBase.mo6511c("MultimodalEntity is extracted", new Object[0]);
                        MultiAddEventActivity.f10294A2.getClass();
                        MultiAddEventActivity.Companion.m5581a(context, arrayListM5574c);
                    }
                    objM5545e2 = unit;
                } else {
                    this.f10235e = 2;
                    Bitmap bitmap2 = contextualActionController.f10229g;
                    AbstractC6405j.m14275c(bitmap2);
                    Snapshot snapshotM5643r2 = screenAiViewModel.m5643r(bitmap2, multimodalEntity);
                    List list2 = snapshotM5643r2.data;
                    PipelineErrorCode pipelineErrorCode2 = snapshotM5643r2.errorCode;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list2) {
                        if (obj3 instanceof MultimodalEntity) {
                            arrayList2.add(obj3);
                        }
                    }
                    MultimodalEntity multimodalEntity2 = (MultimodalEntity) AbstractC7332o.m15722J(arrayList2);
                    if (multimodalEntity2 != null) {
                        multimodalEntity = multimodalEntity2;
                    }
                    if (multimodalEntity.f16692g == null) {
                        loggerBase.mo6511c("MultimodalEntity is not extracted, errorCode=" + pipelineErrorCode2, new Object[0]);
                        objM5545e = contextualActionController.m5545e(pipelineErrorCode2, this);
                        if (objM5545e != EnumC9174a.COROUTINE_SUSPENDED) {
                        }
                    } else {
                        loggerBase.mo6511c("MultimodalEntity is extracted", new Object[0]);
                        new ActionManager(context, multimodalEntity.f16691f, ContextualActionController.m5541a(multimodalEntity)).runAction();
                    }
                    objM5545e = unit;
                }
            } else {
                this.f10234M.runAction();
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        contextualActionController.f10225c.invoke(Boolean.FALSE);
        return unit;
    }
}
