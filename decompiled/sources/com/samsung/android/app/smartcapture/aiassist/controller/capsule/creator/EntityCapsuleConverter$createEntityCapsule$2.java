package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "", "entityList", "", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/EntityCapsule;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter$createEntityCapsule$2", m18691f = "EntityCapsuleConverter.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class EntityCapsuleConverter$createEntityCapsule$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f10968e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function2 f10969f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f10970s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityCapsuleConverter$createEntityCapsule$2(Function2 function2, long j11, Continuation continuation) {
        super(2, continuation);
        this.f10969f = function2;
        this.f10970s = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        EntityCapsuleConverter$createEntityCapsule$2 entityCapsuleConverter$createEntityCapsule$2 = new EntityCapsuleConverter$createEntityCapsule$2(this.f10969f, this.f10970s, continuation);
        entityCapsuleConverter$createEntityCapsule$2.f10968e = obj;
        return entityCapsuleConverter$createEntityCapsule$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EntityCapsuleConverter$createEntityCapsule$2 entityCapsuleConverter$createEntityCapsule$2 = (EntityCapsuleConverter$createEntityCapsule$2) create((List) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        entityCapsuleConverter$createEntityCapsule$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.f10968e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f10969f.invoke(list, new Long(this.f10970s));
        return Unit.f28134a;
    }
}
