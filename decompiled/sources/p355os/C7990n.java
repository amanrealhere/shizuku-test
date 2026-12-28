package p355os;

import aw.C0844q;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p031b8.AbstractC1084g;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: os.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C7990n extends AbstractC1084g implements InterfaceC8002z {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f33897c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7990n(int i11) {
        super(1);
        this.f33897c = i11;
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: U0 */
    public void mo2711U0(String name) {
        switch (this.f33897c) {
            case 0:
                AbstractC6405j.m14278f(name, "name");
                List list = AbstractC7994r.f33901a;
                int i11 = 0;
                int i12 = 0;
                while (i11 < name.length()) {
                    char cCharAt = name.charAt(i11);
                    int i13 = i12 + 1;
                    if (AbstractC6405j.m14279g(cCharAt, 32) <= 0 || AbstractC12165o.m21673t("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                        StringBuilder sbM8501r = AbstractC2834b.m8501r("Header name '", name, "' contains illegal character '");
                        sbM8501r.append(name.charAt(i12));
                        sbM8501r.append("' (code ");
                        throw new C0844q(AbstractC0073a.m166r(sbM8501r, name.charAt(i12) & 255, ')'));
                    }
                    i11++;
                    i12 = i13;
                }
                return;
            default:
                super.mo2711U0(name);
                return;
        }
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: V0 */
    public void mo2712V0(String value) {
        switch (this.f33897c) {
            case 0:
                AbstractC6405j.m14278f(value, "value");
                List list = AbstractC7994r.f33901a;
                int i11 = 0;
                int i12 = 0;
                while (i11 < value.length()) {
                    char cCharAt = value.charAt(i11);
                    int i13 = i12 + 1;
                    if (AbstractC6405j.m14279g(cCharAt, 32) < 0 && cCharAt != '\t') {
                        StringBuilder sbM8501r = AbstractC2834b.m8501r("Header value '", value, "' contains illegal character '");
                        sbM8501r.append(value.charAt(i12));
                        sbM8501r.append("' (code ");
                        throw new C0844q(AbstractC0073a.m166r(sbM8501r, value.charAt(i12) & 255, ')'));
                    }
                    i11++;
                    i12 = i13;
                }
                return;
            default:
                super.mo2712V0(value);
                return;
        }
    }

    /* JADX INFO: renamed from: X0 */
    public InterfaceC8001y m17053X0() {
        Map values = (Map) this.f4851b;
        AbstractC6405j.m14278f(values, "values");
        return new C7971a0(values);
    }
}
