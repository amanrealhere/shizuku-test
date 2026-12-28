package com.samsung.android.vexfwk.extensions;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import p021ay.AbstractC0878d0;
import p106dy.C4067p;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aA\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u0000*\u00020\b2\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14256d2 = {"T", "Lkotlinx/coroutines/channels/Channel;", "Ldy/q;", "tryReceiveLast", "(Lkotlinx/coroutines/channels/Channel;)Ljava/lang/Object;", "", "drain", "(Lkotlinx/coroutines/channels/Channel;)Ljava/util/List;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "Lkotlin/Result;", "asyncAndAwait", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class CoroutinesKt {
    public static final <T> Object asyncAndAwait(CoroutineScope coroutineScope, Function2 block) {
        AbstractC6405j.m14278f(coroutineScope, "<this>");
        AbstractC6405j.m14278f(block, "block");
        try {
            return AbstractC0878d0.m2349G(C8703g.f36530a, new CoroutinesKt$asyncAndAwait$1$1(block, null));
        } catch (Throwable th2) {
            return AbstractC11267qe.m20541a(th2);
        }
    }

    public static final <T> List<T> drain(Channel channel) {
        boolean z9;
        AbstractC6405j.m14278f(channel, "<this>");
        ArrayList arrayList = new ArrayList();
        do {
            Object objMo11471i = channel.mo11471i();
            z9 = objMo11471i instanceof C4067p;
            if (!z9) {
                arrayList.add(objMo11471i);
            }
        } while (!z9);
        return arrayList;
    }

    public static final <T> Object tryReceiveLast(Channel channel) {
        AbstractC6405j.m14278f(channel, "<this>");
        Object objMo11471i = channel.mo11471i();
        if (objMo11471i instanceof C4067p) {
            return objMo11471i;
        }
        while (true) {
            Object objMo11471i2 = channel.mo11471i();
            if (objMo11471i2 instanceof C4067p) {
                return objMo11471i;
            }
            objMo11471i = objMo11471i2;
        }
    }
}
