package p246js;

import p076cs.InterfaceC3532f;

/* JADX INFO: renamed from: js.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6189a implements InterfaceC3532f {

    /* JADX INFO: renamed from: b */
    public static final C6189a f27529b = new C6189a(0);

    /* JADX INFO: renamed from: c */
    public static final C6189a f27530c = new C6189a(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27531a;

    public /* synthetic */ C6189a(int i11) {
        this.f27531a = i11;
    }

    public final String toString() {
        switch (this.f27531a) {
            case 0:
                return "WebSocketCapability";
            default:
                return "WebSocketExtensionsCapability";
        }
    }
}
