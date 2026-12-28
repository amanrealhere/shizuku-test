package p106dy;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6403h;

/* JADX INFO: renamed from: dy.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4058g extends AbstractC6403h implements Function3 {

    /* JADX INFO: renamed from: a */
    public static final C4058g f20915a = new C4058g(3, C4061j.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C4061j c4061j = (C4061j) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = C4061j.f20925b;
        c4061j.getClass();
        if (obj3 == AbstractC4063l.f20944l) {
            obj3 = new C4066o(c4061j.m11498q());
        }
        return new C4068q(obj3);
    }
}
