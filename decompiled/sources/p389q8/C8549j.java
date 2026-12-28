package p389q8;

import android.content.Context;
import bw.C1219i;
import p191hb.C5374f;
import p263kd.C6359a;
import p269ku.InterfaceC6439a;
import p443s8.InterfaceC9427b;
import p473u8.C10053b;
import p473u8.InterfaceC10054c;
import p474u9.C10205n6;
import p499v8.C10723b;
import p499v8.C10725d;
import p499v8.C10727f;
import p499v8.C10728g;
import p521w8.InterfaceC10941c;

/* JADX INFO: renamed from: q8.j */
/* JADX INFO: loaded from: classes.dex */
public final class C8549j implements InterfaceC9427b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36149a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6439a f36150b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6439a f36151c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC9427b f36152d;

    public /* synthetic */ C8549j(InterfaceC6439a interfaceC6439a, InterfaceC6439a interfaceC6439a2, InterfaceC9427b interfaceC9427b, int i11) {
        this.f36149a = i11;
        this.f36150b = interfaceC6439a;
        this.f36151c = interfaceC6439a2;
        this.f36152d = interfaceC9427b;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        switch (this.f36149a) {
            case 0:
                return new C8548i(new C6359a(21), new C5374f(21), (InterfaceC10054c) ((C10053b) this.f36150b).get(), (C1219i) ((C10727f) this.f36151c).get(), (C10205n6) ((C10728g) this.f36152d).get());
            default:
                return new C10725d((Context) this.f36150b.get(), (InterfaceC10941c) this.f36151c.get(), (C10723b) ((C8546g) this.f36152d).get(), 0);
        }
    }
}
