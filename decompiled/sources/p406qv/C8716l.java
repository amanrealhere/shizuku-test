package p406qv;

import java.util.List;
import kotlin.jvm.functions.Function0;
import mu.AbstractC7333p;
import sv.AbstractC9539e;
import sv.C9541g;
import sv.C9543i;

/* JADX INFO: renamed from: qv.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C8716l implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36568a;

    /* JADX INFO: renamed from: b */
    public final C8720p f36569b;

    public /* synthetic */ C8716l(C8720p c8720p, int i11) {
        this.f36568a = i11;
        this.f36569b = c8720p;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f36568a;
        C8720p c8720p = this.f36569b;
        switch (i11) {
            case 0:
                List listM15779i = AbstractC7333p.m15779i(AbstractC9539e.m18698a(c8720p.f36573a.f41875e, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                return listM15779i.isEmpty() ? C9541g.f39176a : new C9543i(0, listM15779i);
            default:
                return c8720p.f36573a.f41875e.m17084e();
        }
    }
}
