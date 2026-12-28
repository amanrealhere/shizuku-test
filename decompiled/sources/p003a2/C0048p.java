package p003a2;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: a2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0048p implements InterfaceC0037j0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f94a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f95b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f96c;

    public C0048p(Map map, int i11, int i12) {
        this.f94a = i11;
        this.f95b = i12;
        this.f96c = map;
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: a */
    public final Map mo101a() {
        return this.f96c;
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: b */
    public final void mo102b() {
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: c */
    public final Function1 mo103c() {
        return null;
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getHeight() {
        return this.f95b;
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getWidth() {
        return this.f94a;
    }
}
