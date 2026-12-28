package gs;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p355os.AbstractC7974c;
import p355os.C7978e;
import p355os.InterfaceC7980f;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: gs.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5158j implements InterfaceC7980f {

    /* JADX INFO: renamed from: a */
    public static final C5158j f24140a = new C5158j();

    @Override // p355os.InterfaceC7980f
    /* JADX INFO: renamed from: a */
    public final boolean mo32a(C7978e contentType) {
        AbstractC6405j.m14278f(contentType, "contentType");
        if (contentType.m17051z(AbstractC7974c.f33859a)) {
            return true;
        }
        if (!((List) contentType.f19915c).isEmpty()) {
            contentType = new C7978e(contentType.f33868d, contentType.f33869e, C7339v.f30921a);
        }
        String string = contentType.toString();
        return AbstractC12172v.m21694o(string, "application/", false) && AbstractC12172v.m21686g(string, "+json", false);
    }
}
