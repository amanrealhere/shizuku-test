package p041c1;

import p003a2.C0069z0;
import p004a3.C0076d;
import p080d1.InterfaceC3710p;
import p450t0.C9664o0;
import p450t0.InterfaceC9656l1;
import p474u9.AbstractC10289w;

/* JADX INFO: renamed from: c1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1317b implements InterfaceC9656l1 {

    /* JADX INFO: renamed from: a */
    public InterfaceC1328m f5433a;

    /* JADX INFO: renamed from: b */
    public InterfaceC1325j f5434b;

    /* JADX INFO: renamed from: c */
    public String f5435c;

    /* JADX INFO: renamed from: d */
    public Object f5436d;

    /* JADX INFO: renamed from: e */
    public Object[] f5437e;

    /* JADX INFO: renamed from: f */
    public C0076d f5438f;

    /* JADX INFO: renamed from: s */
    public final C0069z0 f5439s = new C0069z0(3, this);

    public C1317b(InterfaceC1328m interfaceC1328m, InterfaceC1325j interfaceC1325j, String str, Object obj, Object[] objArr) {
        this.f5433a = interfaceC1328m;
        this.f5434b = interfaceC1325j;
        this.f5435c = str;
        this.f5436d = obj;
        this.f5437e = objArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m3033a() throws NoSuchMethodException, ClassNotFoundException {
        String strM19552a;
        InterfaceC1325j interfaceC1325j = this.f5434b;
        if (this.f5438f != null) {
            throw new IllegalArgumentException(("entry(" + this.f5438f + ") is not null").toString());
        }
        if (interfaceC1325j != null) {
            C0069z0 c0069z0 = this.f5439s;
            Object objInvoke = c0069z0.invoke();
            if (objInvoke == null || interfaceC1325j.mo3040b(objInvoke)) {
                this.f5438f = interfaceC1325j.mo3039a(this.f5435c, c0069z0);
                return;
            }
            if (objInvoke instanceof InterfaceC3710p) {
                InterfaceC3710p interfaceC3710p = (InterfaceC3710p) objInvoke;
                if (interfaceC3710p.mo10983a() == C9664o0.f39921c || interfaceC3710p.mo10983a() == C9664o0.f39924f || interfaceC3710p.mo10983a() == C9664o0.f39922d) {
                    strM19552a = "MutableState containing " + interfaceC3710p.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strM19552a = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strM19552a = AbstractC10289w.m19552a(objInvoke);
            }
            throw new IllegalArgumentException(strM19552a);
        }
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: b */
    public final void mo3034b() {
        C0076d c0076d = this.f5438f;
        if (c0076d != null) {
            c0076d.m205L();
        }
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: c */
    public final void mo3035c() {
        C0076d c0076d = this.f5438f;
        if (c0076d != null) {
            c0076d.m205L();
        }
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: d */
    public final void mo3036d() throws NoSuchMethodException, ClassNotFoundException {
        m3033a();
    }
}
