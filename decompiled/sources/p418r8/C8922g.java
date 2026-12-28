package p418r8;

import android.content.Context;
import p306m8.C7238b;
import p443s8.InterfaceC9427b;

/* JADX INFO: renamed from: r8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8922g implements InterfaceC9427b {

    /* JADX INFO: renamed from: a */
    public final C8920e f37122a;

    /* JADX INFO: renamed from: b */
    public final C8920e f37123b;

    public C8922g(C8920e c8920e, C8920e c8920e2) {
        this.f37122a = c8920e;
        this.f37123b = c8920e2;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        return new C8921f((Context) this.f37122a.f37118b, (C7238b) this.f37123b.get());
    }
}
