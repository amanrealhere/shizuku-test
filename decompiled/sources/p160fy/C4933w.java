package p160fy;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6403h;
import p131ey.InterfaceC4390k;

/* JADX INFO: renamed from: fy.w */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4933w extends AbstractC6403h implements Function3 {

    /* JADX INFO: renamed from: a */
    public static final C4933w f23420a = new C4933w(3, InterfaceC4390k.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((InterfaceC4390k) obj).mo2071h(obj2, (Continuation) obj3);
    }
}
