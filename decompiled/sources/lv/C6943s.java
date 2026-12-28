package lv;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9208k0;

/* JADX INFO: renamed from: lv.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C6943s implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29985a;

    /* JADX INFO: renamed from: b */
    public final int f29986b;

    /* JADX INFO: renamed from: c */
    public final Object f29987c;

    public /* synthetic */ C6943s(int i11, int i12, Object obj) {
        this.f29985a = i12;
        this.f29987c = obj;
        this.f29986b = i11;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29985a) {
            case 0:
                InterfaceC9190d interfaceC9190d = (InterfaceC9190d) this.f29987c;
                Object obj = interfaceC9190d.mo16231Q().get(this.f29986b);
                AbstractC6405j.m14277e(obj, "get(...)");
                return (InterfaceC9208k0) obj;
            default:
                return (InterfaceC9208k0) this.f29987c.get(this.f29986b);
        }
    }
}
