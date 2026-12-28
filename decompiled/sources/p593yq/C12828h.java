package p593yq;

import android.content.Context;
import ar.C0768l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p035bp.C1187d;
import p035bp.C1189f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: yq.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C12828h extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f47433e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f47434f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C1187d f47435s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12828h(boolean z9, C1187d c1187d, Continuation continuation) {
        super(2, continuation);
        this.f47434f = z9;
        this.f47435s = c1187d;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C12828h(this.f47434f, this.f47435s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12828h) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f47433e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            Context context = C12832l.f47467e;
            if (context == null) {
                AbstractC6405j.m14283k("applicationContext");
                throw null;
            }
            C0768l c0768l = new C0768l(context);
            if (!this.f47434f) {
                return new C1189f(100, 0L, false);
            }
            this.f47433e = 1;
            obj = c0768l.m2291d(this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return (C1189f) obj;
    }
}
