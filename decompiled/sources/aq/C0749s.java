package aq;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import je.C6146a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: aq.s */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0749s implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ AtomicBoolean f3627H;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f3628a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6146a f3629b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function2 f3630c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0726b0 f3631d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f3632e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicBoolean f3633f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AtomicBoolean f3634s;

    public /* synthetic */ C0749s(AtomicReference atomicReference, C6146a c6146a, Function2 function2, C0726b0 c0726b0, String str, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicBoolean atomicBoolean3) {
        this.f3628a = atomicReference;
        this.f3629b = c6146a;
        this.f3630c = function2;
        this.f3631d = c0726b0;
        this.f3632e = str;
        this.f3633f = atomicBoolean;
        this.f3634s = atomicBoolean2;
        this.f3627H = atomicBoolean3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String reason = (String) obj;
        AbstractC6405j.m14278f(reason, "reason");
        C0745o c0745o = (C0745o) this.f3628a.get();
        if (c0745o != null) {
            c0745o.m2276i(reason);
        }
        C0726b0.m2214A(this.f3631d, this.f3632e, this.f3633f, this.f3634s, this.f3627H, this.f3629b, this.f3630c);
        return Unit.f28134a;
    }
}
