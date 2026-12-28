package com.samsung.android.vexfwk.extensions;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.C0918q1;
import p200hv.C5479h;
import p522w9.AbstractC11075gb;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000d\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010&\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010#\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a1\u0010\u0004\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\b\u001aH\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000b2\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0086@¢\u0006\u0002\u0010\u0011\u001aH\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00122\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0086@¢\u0006\u0002\u0010\u0013\u001aH\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0086@¢\u0006\u0002\u0010\u0014\u001a`\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\u0016*\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002H\u00160\u00172.\u0010\f\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002H\u00160\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0086@¢\u0006\u0002\u0010\u0019\u001aT\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\u001b0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u001c*\b\u0012\u0004\u0012\u0002H\u00020\u000b2\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0086@¢\u0006\u0002\u0010\u0011\u001al\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\u001b0\u0001\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\u0016\"\u0004\b\u0002\u0010\u001c*\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002H\u00160\u00172.\u0010\f\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002H\u00160\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0086@¢\u0006\u0002\u0010\u0019\u001a.\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u0002H\u00020\u0006\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\"¨\u0006#"}, m14256d2 = {"drain", "", "T", "", "removeFirstOrNull", "predicate", "Lkotlin/Function1;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "launchEach", "Lkotlinx/coroutines/Job;", "", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "V", "", "", "(Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asyncEach", "Lkotlinx/coroutines/Deferred;", "R", "repeatMap", "times", "", "transform", "", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class CollectionsKt {

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.extensions.CollectionsKt$asyncEach$2 */
    @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u0003*\u00020\u0004H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/Deferred;", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.extensions.CollectionsKt$asyncEach$2", m18691f = "Collections.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C31952 extends AbstractC9534h implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ Iterable<T> $this_asyncEach;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C31952(Iterable<? extends T> iterable, Function2 function2, Continuation<? super C31952> continuation) {
            super(2, continuation);
            this.$this_asyncEach = iterable;
            this.$block = function2;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C31952 c31952 = new C31952(this.$this_asyncEach, this.$block, continuation);
            c31952.L$0 = obj;
            return c31952;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Iterable<T> iterable = this.$this_asyncEach;
            Function2 function2 = this.$block;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC0878d0.m2365g(coroutineScope, null, null, new CollectionsKt$asyncEach$2$1$1(function2, it.next(), null), 3));
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Deferred>> continuation) {
            return ((C31952) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.extensions.CollectionsKt$launchEach$2 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.extensions.CollectionsKt$launchEach$2", m18691f = "Collections.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C31962 extends AbstractC9534h implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ Iterable<T> $this_launchEach;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C31962(Iterable<? extends T> iterable, Function2 function2, Continuation<? super C31962> continuation) {
            super(2, continuation);
            this.$this_launchEach = iterable;
            this.$block = function2;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C31962 c31962 = new C31962(this.$this_launchEach, this.$block, continuation);
            c31962.L$0 = obj;
            return c31962;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Iterable<T> iterable = this.$this_launchEach;
            Function2 function2 = this.$block;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC0878d0.m2345C(coroutineScope, null, null, new CollectionsKt$launchEach$2$1$1(function2, it.next(), null), 3));
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Job>> continuation) {
            return ((C31962) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public static final <T, R> Object asyncEach(Iterable<? extends T> iterable, Function2 function2, Continuation<? super List<? extends Deferred>> continuation) {
        C31952 c31952 = new C31952(iterable, function2, null);
        C0918q1 c0918q1 = new C0918q1(continuation.getContext(), continuation, 0);
        Object objM20388a = AbstractC11075gb.m20388a(c0918q1, c0918q1, c31952);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM20388a;
    }

    public static final <T> List<T> drain(List<T> list) {
        AbstractC6405j.m14278f(list, "<this>");
        List<T> listM15762v0 = AbstractC7332o.m15762v0(list);
        list.clear();
        return listM15762v0;
    }

    public static final <T> Object launchEach(Iterable<? extends T> iterable, Function2 function2, Continuation<? super List<? extends Job>> continuation) {
        C31962 c31962 = new C31962(iterable, function2, null);
        C0918q1 c0918q1 = new C0918q1(continuation.getContext(), continuation, 0);
        Object objM20388a = AbstractC11075gb.m20388a(c0918q1, c0918q1, c31962);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM20388a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032 A[RETURN] */
    public static final <T> T removeFirstOrNull(List<T> list, Function1 predicate) {
        AbstractC6405j.m14278f(list, "<this>");
        AbstractC6405j.m14278f(predicate, "predicate");
        Iterator<T> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue()) {
                if (i11 != -1) {
                    return list.remove(i11);
                }
                return null;
            }
            i11++;
        }
        i11 = -1;
        if (i11 != -1) {
            return list.remove(i11);
        }
        return null;
    }

    public static final <T> List<T> repeatMap(int i11, Function1 transform) {
        AbstractC6405j.m14278f(transform, "transform");
        C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, i11);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
        Iterator<T> it = c5479hM20600g.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    public static final <T> Set<T> drain(Set<T> set) {
        AbstractC6405j.m14278f(set, "<this>");
        Set<T> setM15711A0 = AbstractC7332o.m15711A0(set);
        set.clear();
        return setM15711A0;
    }

    public static final <K, V, R> Object asyncEach(Map<K, ? extends V> map, Function2 function2, Continuation<? super List<? extends Deferred>> continuation) {
        return asyncEach(map.entrySet(), function2, continuation);
    }

    public static final <T> Object launchEach(T[] tArr, Function2 function2, Continuation<? super List<? extends Job>> continuation) {
        return launchEach(AbstractC7329l.m15685b(tArr), function2, continuation);
    }

    public static final <T> Object launchEach(List<? extends T> list, Function2 function2, Continuation<? super List<? extends Job>> continuation) {
        return launchEach((Iterable) list, function2, continuation);
    }

    public static final <K, V> Object launchEach(Map<K, ? extends V> map, Function2 function2, Continuation<? super List<? extends Job>> continuation) {
        return launchEach(map.entrySet(), function2, continuation);
    }
}
