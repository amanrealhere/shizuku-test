package p041c1;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p004a3.C0076d;

/* JADX INFO: renamed from: c1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1316a extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1317b f5427b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC1328m f5428c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC1325j f5429d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f5430e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f5431f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object[] f5432s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1316a(C1317b c1317b, InterfaceC1328m interfaceC1328m, InterfaceC1325j interfaceC1325j, String str, Object obj, Object[] objArr) {
        super(0);
        this.f5427b = c1317b;
        this.f5428c = interfaceC1328m;
        this.f5429d = interfaceC1325j;
        this.f5430e = str;
        this.f5431f = obj;
        this.f5432s = objArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z9;
        C1317b c1317b = this.f5427b;
        InterfaceC1325j interfaceC1325j = c1317b.f5434b;
        InterfaceC1325j interfaceC1325j2 = this.f5429d;
        boolean z11 = true;
        if (interfaceC1325j != interfaceC1325j2) {
            c1317b.f5434b = interfaceC1325j2;
            z9 = true;
        } else {
            z9 = false;
        }
        String str = c1317b.f5435c;
        String str2 = this.f5430e;
        if (AbstractC6405j.m14274b(str, str2)) {
            z11 = z9;
        } else {
            c1317b.f5435c = str2;
        }
        c1317b.f5433a = this.f5428c;
        c1317b.f5436d = this.f5431f;
        c1317b.f5437e = this.f5432s;
        C0076d c0076d = c1317b.f5438f;
        if (c0076d != null && z11) {
            c0076d.m205L();
            c1317b.f5438f = null;
            c1317b.m3033a();
        }
        return Unit.f28134a;
    }
}
