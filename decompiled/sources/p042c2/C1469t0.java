package p042c2;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import p003a2.InterfaceC0037j0;

/* JADX INFO: renamed from: c2.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1469t0 implements InterfaceC0037j0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5930a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5931b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f5932c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function1 f5933d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC1475v0 f5934e;

    public C1469t0(int i11, int i12, Map map, Function1 function1, AbstractC1475v0 abstractC1475v0) {
        this.f5930a = i11;
        this.f5931b = i12;
        this.f5932c = map;
        this.f5933d = function1;
        this.f5934e = abstractC1475v0;
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: a */
    public final Map mo101a() {
        return this.f5932c;
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: b */
    public final void mo102b() {
        this.f5933d.invoke(this.f5934e.f5950L);
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: c */
    public final Function1 mo103c() {
        return null;
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getHeight() {
        return this.f5931b;
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getWidth() {
        return this.f5930a;
    }
}
