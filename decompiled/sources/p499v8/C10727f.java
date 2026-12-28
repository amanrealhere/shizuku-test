package p499v8;

import android.content.Context;
import bw.C1219i;
import java.util.concurrent.Executor;
import p263kd.C6359a;
import p269ku.InterfaceC6439a;
import p389q8.C8549j;
import p418r8.C8921f;
import p443s8.InterfaceC9427b;
import p521w8.InterfaceC10941c;
import p544x8.InterfaceC11652c;

/* JADX INFO: renamed from: v8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10727f implements InterfaceC9427b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6439a f42842a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6439a f42843b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6439a f42844c;

    /* JADX INFO: renamed from: d */
    public final C8549j f42845d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC6439a f42846e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC6439a f42847f;

    public C10727f(InterfaceC6439a interfaceC6439a, InterfaceC6439a interfaceC6439a2, InterfaceC6439a interfaceC6439a3, C8549j c8549j, InterfaceC6439a interfaceC6439a4, InterfaceC6439a interfaceC6439a5) {
        this.f42842a = interfaceC6439a;
        this.f42843b = interfaceC6439a2;
        this.f42844c = interfaceC6439a3;
        this.f42845d = c8549j;
        this.f42846e = interfaceC6439a4;
        this.f42847f = interfaceC6439a5;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        return new C1219i((Context) this.f42842a.get(), (C8921f) this.f42843b.get(), (InterfaceC10941c) this.f42844c.get(), (C10725d) this.f42845d.get(), (Executor) this.f42846e.get(), (InterfaceC11652c) this.f42847f.get(), new C6359a(21));
    }
}
