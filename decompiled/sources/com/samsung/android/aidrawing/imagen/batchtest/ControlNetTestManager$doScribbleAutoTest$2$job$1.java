package com.samsung.android.aidrawing.imagen.batchtest;

import android.content.Context;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.prompt.PromptGenerator;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6414s;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0884f0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doScribbleAutoTest$2$job$1", m18691f = "ControlNetTestManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ControlNetTestManager$doScribbleAutoTest$2$job$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9063H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9064L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6414s f9065M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ CopyOnWriteArrayList f9066Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ String f9067V1;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ CopyOnWriteArrayList f9068X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ CopyOnWriteArrayList f9069Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ int f9070Z;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f9071e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ControlNetTestManager f9072f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f9073s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doScribbleAutoTest$2$job$1(ControlNetTestManager controlNetTestManager, int i11, String str, String str2, C6414s c6414s, CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList copyOnWriteArrayList2, CopyOnWriteArrayList copyOnWriteArrayList3, int i12, String str3, Continuation continuation) {
        super(2, continuation);
        this.f9072f = controlNetTestManager;
        this.f9073s = i11;
        this.f9063H = str;
        this.f9064L = str2;
        this.f9065M = c6414s;
        this.f9066Q = copyOnWriteArrayList;
        this.f9068X = copyOnWriteArrayList2;
        this.f9069Y = copyOnWriteArrayList3;
        this.f9070Z = i12;
        this.f9067V1 = str3;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ControlNetTestManager$doScribbleAutoTest$2$job$1 controlNetTestManager$doScribbleAutoTest$2$job$1 = new ControlNetTestManager$doScribbleAutoTest$2$job$1(this.f9072f, this.f9073s, this.f9063H, this.f9064L, this.f9065M, this.f9066Q, this.f9068X, this.f9069Y, this.f9070Z, this.f9067V1, continuation);
        controlNetTestManager$doScribbleAutoTest$2$job$1.f9071e = obj;
        return controlNetTestManager$doScribbleAutoTest$2$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        ControlNetTestManager$doScribbleAutoTest$2$job$1 controlNetTestManager$doScribbleAutoTest$2$job$1 = (ControlNetTestManager$doScribbleAutoTest$2$job$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        controlNetTestManager$doScribbleAutoTest$2$job$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineScope coroutineScope = (CoroutineScope) this.f9071e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ControlNetTestManager controlNetTestManager = this.f9072f;
        String str = controlNetTestManager.f9052f[this.f9073s];
        AbstractC6405j.m14277e(str, "get(...)");
        float f11 = Float.parseFloat(str);
        LoggerBase loggerBase = controlNetTestManager.f9053g;
        StringBuilder sb2 = new StringBuilder("image style = ");
        String str2 = this.f9063H;
        sb2.append(str2);
        sb2.append(", weight = ");
        sb2.append(f11);
        loggerBase.m4850a(sb2.toString(), new Object[0]);
        PromptGenerator.Companion companion = PromptGenerator.f9301b;
        Context context = controlNetTestManager.f9047a;
        companion.getClass();
        PromptGenerator promptGeneratorM4972a = PromptGenerator.Companion.m4972a(context);
        AbstractC6405j.m14275c(str2);
        String strM4970c = promptGeneratorM4972a.m4970c(this.f9064L, str2);
        String strM4969b = PromptGenerator.Companion.m4972a(context).m4969b(str2);
        this.f9065M.f28154a = System.currentTimeMillis();
        C6237f c6237f = AbstractC0899k0.f3948a;
        C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, ExecutorC6236e.f27668c, null, new ControlNetTestManager$doScribbleAutoTest$2$job$1$deferred$1(controlNetTestManager, this.f9070Z, this.f9067V1, strM4970c, strM4969b, f11, null), 2);
        this.f9066Q.add(new Float(f11));
        this.f9068X.add(str2);
        this.f9069Y.add(c0884f0M2365g);
        return Unit.f28134a;
    }
}
