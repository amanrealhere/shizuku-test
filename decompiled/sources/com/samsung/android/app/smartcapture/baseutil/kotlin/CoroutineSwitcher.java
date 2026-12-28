package com.samsung.android.app.smartcapture.baseutil.kotlin;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p203hy.C5518c;
import p522w9.AbstractC11267qe;
import p554xk.C12033a;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/kotlin/CoroutineSwitcher;", "", "<init>", "()V", "Chain", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CoroutineSwitcher {

    /* JADX INFO: renamed from: a */
    public static final CoroutineSwitcher f13150a = new CoroutineSwitcher();

    /* JADX INFO: renamed from: b */
    public static final String f13151b = "PenSketcher:CoroutineSwitcher";

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/kotlin/CoroutineSwitcher$Chain;", "Param", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Chain<Param> {

        /* JADX INFO: renamed from: a */
        public final DispatcherProvider f13152a;

        /* JADX INFO: renamed from: b */
        public final AbstractC9534h f13153b;

        /* JADX WARN: Multi-variable type inference failed */
        public Chain(DispatcherProvider dispatcherProvider, Function1 function1) {
            this.f13152a = dispatcherProvider;
            this.f13153b = (AbstractC9534h) function1;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
        
            if (p021ay.AbstractC0878d0.m2355M(r7, r2, r0) == r1) goto L22;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v1, types: [kotlin.jvm.functions.Function1, su.h] */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final Object m6488a(Chain chain, CoroutineContext coroutineContext, Function2 function2, AbstractC9529c abstractC9529c) {
            CoroutineSwitcher$Chain$doTask$1 coroutineSwitcher$Chain$doTask$1;
            C6415t c6415t;
            Function2 function3;
            if (abstractC9529c instanceof CoroutineSwitcher$Chain$doTask$1) {
                coroutineSwitcher$Chain$doTask$1 = (CoroutineSwitcher$Chain$doTask$1) abstractC9529c;
                int i11 = coroutineSwitcher$Chain$doTask$1.f13156M;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    coroutineSwitcher$Chain$doTask$1.f13156M = i11 - Integer.MIN_VALUE;
                } else {
                    coroutineSwitcher$Chain$doTask$1 = new CoroutineSwitcher$Chain$doTask$1(chain, abstractC9529c);
                }
            } else {
                coroutineSwitcher$Chain$doTask$1 = new CoroutineSwitcher$Chain$doTask$1(chain, abstractC9529c);
            }
            Object obj = coroutineSwitcher$Chain$doTask$1.f13154H;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = coroutineSwitcher$Chain$doTask$1.f13156M;
            if (i12 != 0) {
                if (i12 == 1) {
                    c6415t = coroutineSwitcher$Chain$doTask$1.f13159s;
                    Function2 function4 = (Function2) coroutineSwitcher$Chain$doTask$1.f13158f;
                    coroutineContext = coroutineSwitcher$Chain$doTask$1.f13157e;
                    AbstractC11267qe.m20542b(obj);
                    function3 = function4;
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6415t = coroutineSwitcher$Chain$doTask$1.f13159s;
                    AbstractC11267qe.m20542b(obj);
                }
                Object obj2 = c6415t.f28155a;
                AbstractC6405j.m14275c(obj2);
                return obj2;
            }
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            ?? r11 = chain.f13153b;
            coroutineSwitcher$Chain$doTask$1.f13157e = coroutineContext;
            coroutineSwitcher$Chain$doTask$1.f13158f = (AbstractC9534h) function2;
            coroutineSwitcher$Chain$doTask$1.f13159s = c6415t2;
            coroutineSwitcher$Chain$doTask$1.f13156M = 1;
            Object objInvoke = r11.invoke(coroutineSwitcher$Chain$doTask$1);
            if (objInvoke != enumC9174a) {
                obj = objInvoke;
                c6415t = c6415t2;
                function3 = function2;
            }
            return enumC9174a;
            CoroutineSwitcher$Chain$doTask$2 coroutineSwitcher$Chain$doTask$2 = new CoroutineSwitcher$Chain$doTask$2(c6415t, function3, obj, null);
            coroutineSwitcher$Chain$doTask$1.f13157e = null;
            coroutineSwitcher$Chain$doTask$1.f13158f = null;
            coroutineSwitcher$Chain$doTask$1.f13159s = c6415t;
            coroutineSwitcher$Chain$doTask$1.f13156M = 2;
        }

        /* JADX INFO: renamed from: e */
        public static C0915p1 m6489e(Chain chain, C12033a c12033a, Function1 function1, int i11) {
            C5518c c5518cM2361c = AbstractC0878d0.m2361c(DefaultDispatcherProvider.f13180b);
            if ((i11 & 2) != 0) {
                c12033a = null;
            }
            if ((i11 & 8) != 0) {
                function1 = null;
            }
            return AbstractC0878d0.m2345C(c5518cM2361c, null, null, new CoroutineSwitcher$Chain$start$1(chain, function1, c12033a, null), 3);
        }

        /* JADX INFO: renamed from: b */
        public final Chain m6490b(Function2 function2) {
            return new Chain(this.f13152a, new CoroutineSwitcher$Chain$onDefault$1(this, function2, null));
        }

        /* JADX INFO: renamed from: c */
        public final Chain m6491c(Function2 function2) {
            return new Chain(this.f13152a, new CoroutineSwitcher$Chain$onIO$1(this, function2, null));
        }

        /* JADX INFO: renamed from: d */
        public final Chain m6492d(Function2 function2) {
            return new Chain(this.f13152a, new CoroutineSwitcher$Chain$onMain$1(this, function2, null));
        }
    }

    private CoroutineSwitcher() {
    }

    /* JADX INFO: renamed from: a */
    public static Chain m6487a(CoroutineSwitcher coroutineSwitcher) {
        DefaultDispatcherProvider dispatcherProvider = DefaultDispatcherProvider.f13179a;
        coroutineSwitcher.getClass();
        AbstractC6405j.m14278f(dispatcherProvider, "dispatcherProvider");
        return new Chain(dispatcherProvider, new CoroutineSwitcher$newChain$1(1, null));
    }
}
