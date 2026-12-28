package p499v8;

import java.util.concurrent.Executor;
import p269ku.InterfaceC6439a;
import p389q8.C8549j;
import p443s8.InterfaceC9427b;
import p474u9.C10205n6;
import p521w8.InterfaceC10941c;
import p544x8.InterfaceC11652c;

/* JADX INFO: renamed from: v8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10728g implements InterfaceC9427b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6439a f42848a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6439a f42849b;

    /* JADX INFO: renamed from: c */
    public final C8549j f42850c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6439a f42851d;

    public C10728g(InterfaceC6439a interfaceC6439a, InterfaceC6439a interfaceC6439a2, C8549j c8549j, InterfaceC6439a interfaceC6439a3) {
        this.f42848a = interfaceC6439a;
        this.f42849b = interfaceC6439a2;
        this.f42850c = c8549j;
        this.f42851d = interfaceC6439a3;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        return new C10205n6((Executor) this.f42848a.get(), (InterfaceC10941c) this.f42849b.get(), (C10725d) this.f42850c.get(), (InterfaceC11652c) this.f42851d.get());
    }
}
