package p578y9;

import java.util.Arrays;
import p172g9.AbstractC5116s;
import r50.C8886s;

/* JADX INFO: renamed from: y9.ue */
/* JADX INFO: loaded from: classes.dex */
public final class C12669ue {

    /* JADX INFO: renamed from: a */
    public final EnumC12651te f47087a;

    public /* synthetic */ C12669ue(C8886s c8886s) {
        this.f47087a = (EnumC12651te) c8886s.f37036a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C12669ue) && AbstractC5116s.m12598h(this.f47087a, ((C12669ue) obj).f47087a) && AbstractC5116s.m12598h(null, null) && AbstractC5116s.m12598h(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f47087a, null, null});
    }
}
