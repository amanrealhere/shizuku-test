package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "", "filteredCapsuleList", "", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController$displayCapsules$2", m18691f = "CapsuleController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class CapsuleController$displayCapsules$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f10798e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ CapsuleController f10799f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f10800s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleController$displayCapsules$2(CapsuleController capsuleController, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f10799f = capsuleController;
        this.f10800s = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        CapsuleController$displayCapsules$2 capsuleController$displayCapsules$2 = new CapsuleController$displayCapsules$2(this.f10799f, this.f10800s, continuation);
        capsuleController$displayCapsules$2.f10798e = obj;
        return capsuleController$displayCapsules$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CapsuleController$displayCapsules$2 capsuleController$displayCapsules$2 = (CapsuleController$displayCapsules$2) create((List) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        capsuleController$displayCapsules$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CapsuleController capsuleController;
        List list = (List) this.f10798e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            capsuleController = this.f10799f;
            if (!zHasNext) {
                break;
            }
            capsuleController.m5672a((Capsule) it.next());
        }
        capsuleController.m5681k(true, this.f10800s);
        if (!list.isEmpty()) {
            capsuleController.f10780k.m5663d(capsuleController.f10790u);
        }
        return Unit.f28134a;
    }
}
