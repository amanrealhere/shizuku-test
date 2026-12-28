package com.samsung.android.app.smartcapture.baseutil.kotlin;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher$Chain$doTask$2", m18691f = "CoroutineSwitcher.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER, Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER}, m18693m = "invokeSuspend", m18694v = 1)
final class CoroutineSwitcher$Chain$doTask$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6415t f13160H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Function2 f13161L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f13162M;

    /* JADX INFO: renamed from: e */
    public C6415t f13163e;

    /* JADX INFO: renamed from: f */
    public C6415t f13164f;

    /* JADX INFO: renamed from: s */
    public int f13165s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineSwitcher$Chain$doTask$2(C6415t c6415t, Function2 function2, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f13160H = c6415t;
        this.f13161L = function2;
        this.f13162M = obj;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoroutineSwitcher$Chain$doTask$2(this.f13160H, this.f13161L, this.f13162M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoroutineSwitcher$Chain$doTask$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C6415t c6415t;
        C6415t c6415t2;
        Object objInvoke;
        Object th2;
        C6415t c6415t3;
        Throwable th3;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f13165s;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6415t3 = this.f13163e;
                try {
                    AbstractC11267qe.m20542b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    c6415t3.f28155a = th2;
                }
                th3 = (Throwable) c6415t3.f28155a;
                if (th3 == null) {
                    return null;
                }
                throw th3;
            }
            c6415t2 = this.f13164f;
            C6415t c6415t4 = this.f13163e;
            try {
                AbstractC11267qe.m20542b(obj);
                objInvoke = obj;
                c6415t = c6415t4;
            } catch (Throwable th5) {
                th2 = th5;
                c6415t3 = c6415t4;
                c6415t3.f28155a = th2;
            }
            c6415t3.f28155a = th2;
            th3 = (Throwable) c6415t3.f28155a;
            if (th3 == null) {
                return null;
            }
            throw th3;
        }
        AbstractC11267qe.m20542b(obj);
        c6415t = new C6415t();
        try {
            c6415t2 = this.f13160H;
            Function2 function2 = this.f13161L;
            Object obj2 = this.f13162M;
            this.f13163e = c6415t;
            this.f13164f = c6415t2;
            this.f13165s = 1;
            objInvoke = function2.invoke(obj2, this);
            if (objInvoke == enumC9174a) {
            }
            return enumC9174a;
        } catch (Throwable th6) {
            C6415t c6415t5 = c6415t;
            th2 = th6;
            c6415t3 = c6415t5;
            c6415t3.f28155a = th2;
        }
        c6415t2.f28155a = objInvoke;
        this.f13163e = c6415t;
        this.f13164f = null;
        this.f13165s = 2;
        if (AbstractC0878d0.m2358P(this) != enumC9174a) {
            c6415t3 = c6415t;
            th3 = (Throwable) c6415t3.f28155a;
            if (th3 == null) {
                return null;
            }
            throw th3;
        }
        return enumC9174a;
    }
}
