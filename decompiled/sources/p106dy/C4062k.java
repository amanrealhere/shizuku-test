package p106dy;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: dy.k */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4062k extends AbstractC6403h implements Function2 {

    /* JADX INFO: renamed from: a */
    public static final C4062k f20932a = new C4062k(2, AbstractC4063l.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        C4069r c4069r = (C4069r) obj2;
        C4069r c4069r2 = AbstractC4063l.f20933a;
        C4061j c4061j = c4069r.f20958e;
        AbstractC6405j.m14275c(c4061j);
        return new C4069r(jLongValue, c4069r, c4061j, 0);
    }
}
