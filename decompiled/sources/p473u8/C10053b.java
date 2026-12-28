package p473u8;

import java.util.concurrent.Executor;
import p269ku.InterfaceC6439a;
import p389q8.C8549j;
import p418r8.C8921f;
import p443s8.InterfaceC9427b;
import p499v8.C10725d;
import p521w8.InterfaceC10941c;
import p544x8.InterfaceC11652c;

/* JADX INFO: renamed from: u8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10053b implements InterfaceC9427b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6439a f41100a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6439a f41101b;

    /* JADX INFO: renamed from: c */
    public final C8549j f41102c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6439a f41103d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC6439a f41104e;

    public C10053b(InterfaceC6439a interfaceC6439a, InterfaceC6439a interfaceC6439a2, C8549j c8549j, InterfaceC6439a interfaceC6439a3, InterfaceC6439a interfaceC6439a4) {
        this.f41100a = interfaceC6439a;
        this.f41101b = interfaceC6439a2;
        this.f41102c = c8549j;
        this.f41103d = interfaceC6439a3;
        this.f41104e = interfaceC6439a4;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        return new C10052a((Executor) this.f41100a.get(), (C8921f) this.f41101b.get(), (C10725d) this.f41102c.get(), (InterfaceC10941c) this.f41103d.get(), (InterfaceC11652c) this.f41104e.get());
    }
}
