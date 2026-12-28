package sc;

import java.util.Collections;
import p581yc.InterfaceC12799a;

/* JADX INFO: renamed from: sc.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9437d implements InterfaceC12799a {

    /* JADX INFO: renamed from: b */
    public static final C9437d f38840b = new C9437d(0);

    /* JADX INFO: renamed from: c */
    public static final C9437d f38841c = new C9437d(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38842a;

    public /* synthetic */ C9437d(int i11) {
        this.f38842a = i11;
    }

    @Override // p581yc.InterfaceC12799a
    public final Object get() {
        switch (this.f38842a) {
            case 0:
                return Collections.EMPTY_SET;
            default:
                return null;
        }
    }
}
