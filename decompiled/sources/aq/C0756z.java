package aq;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6404i;

/* JADX INFO: renamed from: aq.z */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0756z extends AbstractC6403h implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0726b0 f3672a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f3673b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AtomicBoolean f3674c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0756z(C0726b0 c0726b0, String str, AtomicBoolean atomicBoolean) {
        super(2, AbstractC6404i.class, "markReportFailed", "invoke$markReportFailed(Lcom/sec/spac/core/infra/invocation/SecureInvocationClient;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/lang/Integer;)V", 0);
        this.f3672a = c0726b0;
        this.f3673b = str;
        this.f3674c = atomicBoolean;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f3673b;
        AtomicBoolean atomicBoolean = this.f3674c;
        C0726b0.m2217I(this.f3672a, str, atomicBoolean, (String) obj, (Integer) obj2);
        return Unit.f28134a;
    }
}
