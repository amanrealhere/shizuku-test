package com.samsung.android.app.sdk.deepsky.textextraction.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0929u0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/SingleThreadCoroutineSwitcher;", "", "<init>", "()V", "threadContext", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "newChain", "Lcom/samsung/android/app/sdk/deepsky/textextraction/util/SingleThreadCoroutineSwitcher$Chain;", "", "Chain", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SingleThreadCoroutineSwitcher {
    public static final SingleThreadCoroutineSwitcher INSTANCE = new SingleThreadCoroutineSwitcher();
    private static final ExecutorCoroutineDispatcher threadContext;

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B%\u0012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\f\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\b2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0082@¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0000\"\u0004\b\u0001\u0010\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0000\"\u0004\b\u0001\u0010\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ=\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00032\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017R*\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/SingleThreadCoroutineSwitcher$Chain;", "Param", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "priorTask", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Return", "Lkotlin/coroutines/CoroutineContext;", "context", "task", "doTask", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onMain", "(Lkotlin/jvm/functions/Function1;)Lcom/samsung/android/app/sdk/deepsky/textextraction/util/SingleThreadCoroutineSwitcher$Chain;", "onBackground", "", "onSuccess", "", "onError", "Lkotlinx/coroutines/Job;", "start", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", "Lkotlin/jvm/functions/Function1;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Chain<Param> {
        private final Function1 priorTask;

        public Chain(Function1 priorTask) {
            AbstractC6405j.m14278f(priorTask, "priorTask");
            this.priorTask = priorTask;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
        
            if (p021ay.AbstractC0878d0.m2355M(r7, r2, r0) == r1) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <Return> Object doTask(CoroutineContext coroutineContext, Function1 function1, Continuation<? super Return> continuation) {
            SingleThreadCoroutineSwitcher$Chain$doTask$1 singleThreadCoroutineSwitcher$Chain$doTask$1;
            C6415t c6415t;
            if (continuation instanceof SingleThreadCoroutineSwitcher$Chain$doTask$1) {
                singleThreadCoroutineSwitcher$Chain$doTask$1 = (SingleThreadCoroutineSwitcher$Chain$doTask$1) continuation;
                int i11 = singleThreadCoroutineSwitcher$Chain$doTask$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    singleThreadCoroutineSwitcher$Chain$doTask$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    singleThreadCoroutineSwitcher$Chain$doTask$1 = new SingleThreadCoroutineSwitcher$Chain$doTask$1(this, continuation);
                }
            } else {
                singleThreadCoroutineSwitcher$Chain$doTask$1 = new SingleThreadCoroutineSwitcher$Chain$doTask$1(this, continuation);
            }
            Object obj = singleThreadCoroutineSwitcher$Chain$doTask$1.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = singleThreadCoroutineSwitcher$Chain$doTask$1.label;
            if (i12 != 0) {
                if (i12 == 1) {
                    c6415t = (C6415t) singleThreadCoroutineSwitcher$Chain$doTask$1.L$2;
                    function1 = (Function1) singleThreadCoroutineSwitcher$Chain$doTask$1.L$1;
                    coroutineContext = (CoroutineContext) singleThreadCoroutineSwitcher$Chain$doTask$1.L$0;
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6415t = (C6415t) singleThreadCoroutineSwitcher$Chain$doTask$1.L$0;
                    AbstractC11267qe.m20542b(obj);
                }
                return c6415t.f28155a;
            }
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            Function1 function2 = this.priorTask;
            singleThreadCoroutineSwitcher$Chain$doTask$1.L$0 = coroutineContext;
            singleThreadCoroutineSwitcher$Chain$doTask$1.L$1 = function1;
            singleThreadCoroutineSwitcher$Chain$doTask$1.L$2 = c6415t2;
            singleThreadCoroutineSwitcher$Chain$doTask$1.label = 1;
            Object objInvoke = function2.invoke(singleThreadCoroutineSwitcher$Chain$doTask$1);
            if (objInvoke != enumC9174a) {
                obj = objInvoke;
                c6415t = c6415t2;
            }
            return enumC9174a;
            SingleThreadCoroutineSwitcher$Chain$doTask$2 singleThreadCoroutineSwitcher$Chain$doTask$2 = new SingleThreadCoroutineSwitcher$Chain$doTask$2(c6415t, function1, obj, null);
            singleThreadCoroutineSwitcher$Chain$doTask$1.L$0 = c6415t;
            singleThreadCoroutineSwitcher$Chain$doTask$1.L$1 = null;
            singleThreadCoroutineSwitcher$Chain$doTask$1.L$2 = null;
            singleThreadCoroutineSwitcher$Chain$doTask$1.label = 2;
        }

        public static /* synthetic */ Job start$default(Chain chain, Function1 function1, Function1 function2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                function1 = null;
            }
            if ((i11 & 2) != 0) {
                function2 = null;
            }
            return chain.start(function1, function2);
        }

        public final <Return> Chain<Return> onBackground(Function1 task) {
            AbstractC6405j.m14278f(task, "task");
            return new Chain<>(new SingleThreadCoroutineSwitcher$Chain$onBackground$1(this, task, null));
        }

        public final <Return> Chain<Return> onMain(Function1 task) {
            AbstractC6405j.m14278f(task, "task");
            return new Chain<>(new SingleThreadCoroutineSwitcher$Chain$onMain$1(this, task, null));
        }

        public final Job start(Function1 onSuccess, Function1 onError) {
            C6237f c6237f = AbstractC0899k0.f3948a;
            return AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new SingleThreadCoroutineSwitcher$Chain$start$1(this, onSuccess, onError, null), 3);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher$newChain$1 */
    @Metadata(m14255d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", ""}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher$newChain$1", m18691f = "SingleThreadCoroutineSwitcher.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C22181 extends AbstractC9534h implements Function1 {
        int label;

        public C22181(Continuation<? super C22181> continuation) {
            super(1, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C22181(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C22181) create(continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        AbstractC6405j.m14277e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        threadContext = new C0929u0(executorServiceNewSingleThreadExecutor);
    }

    private SingleThreadCoroutineSwitcher() {
    }

    public final Chain<Unit> newChain() {
        return new Chain<>(new C22181(null));
    }
}
