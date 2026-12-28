package r50;

import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import p513vy.AbstractC10855c;
import p513vy.AbstractC10860e0;
import p513vy.C10880s;

/* JADX INFO: renamed from: r50.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8857d0 extends AbstractC8887s0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f36944d = 1;

    /* JADX INFO: renamed from: e */
    public final Method f36945e;

    /* JADX INFO: renamed from: f */
    public final int f36946f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC8870k f36947g;

    /* JADX INFO: renamed from: h */
    public final Object f36948h;

    public C8857d0(Method method, int i11, InterfaceC8870k interfaceC8870k, String str) {
        this.f36945e = method;
        this.f36946f = i11;
        this.f36947g = interfaceC8870k;
        this.f36948h = str;
    }

    @Override // r50.AbstractC8887s0
    /* JADX INFO: renamed from: a */
    public final void mo18134a(C8873l0 c8873l0, Object obj) {
        switch (this.f36944d) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    c8873l0.m18143c((C10880s) this.f36948h, (AbstractC10860e0) this.f36947g.mo17158n(obj));
                    return;
                } catch (IOException e2) {
                    throw AbstractC8887s0.m18167n(this.f36945e, this.f36946f, "Unable to convert " + obj + " to RequestBody", e2);
                }
            default:
                Map map = (Map) obj;
                int i11 = this.f36946f;
                Method method = this.f36945e;
                if (map == null) {
                    throw AbstractC8887s0.m18167n(method, i11, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw AbstractC8887s0.m18167n(method, i11, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw AbstractC8887s0.m18167n(method, i11, AbstractC2834b.m8493j("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    c8873l0.m18143c(AbstractC10855c.m20241g("Content-Disposition", AbstractC2834b.m8493j("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) this.f36948h), (AbstractC10860e0) this.f36947g.mo17158n(value));
                }
                return;
        }
    }

    public C8857d0(Method method, int i11, C10880s c10880s, InterfaceC8870k interfaceC8870k) {
        this.f36945e = method;
        this.f36946f = i11;
        this.f36948h = c10880s;
        this.f36947g = interfaceC8870k;
    }
}
