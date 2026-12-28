package r50;

import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: renamed from: r50.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8853b0 extends AbstractC8887s0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f36937d;

    /* JADX INFO: renamed from: e */
    public final Method f36938e;

    /* JADX INFO: renamed from: f */
    public final int f36939f;

    /* JADX INFO: renamed from: g */
    public final boolean f36940g;

    public /* synthetic */ C8853b0(int i11, int i12, Method method, boolean z9) {
        this.f36937d = i12;
        this.f36938e = method;
        this.f36939f = i11;
        this.f36940g = z9;
    }

    @Override // r50.AbstractC8887s0
    /* JADX INFO: renamed from: a */
    public final void mo18134a(C8873l0 c8873l0, Object obj) {
        switch (this.f36937d) {
            case 0:
                Map map = (Map) obj;
                int i11 = this.f36939f;
                Method method = this.f36938e;
                if (map == null) {
                    throw AbstractC8887s0.m18167n(method, i11, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw AbstractC8887s0.m18167n(method, i11, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw AbstractC8887s0.m18167n(method, i11, AbstractC2834b.m8493j("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String string = value.toString();
                    if (string == null) {
                        throw AbstractC8887s0.m18167n(method, i11, "Field map value '" + value + "' converted to null by " + C8850a.class.getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    c8873l0.m18141a(str, string, this.f36940g);
                }
                return;
            case 1:
                Map map2 = (Map) obj;
                int i12 = this.f36939f;
                Method method2 = this.f36938e;
                if (map2 == null) {
                    throw AbstractC8887s0.m18167n(method2, i12, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    if (str2 == null) {
                        throw AbstractC8887s0.m18167n(method2, i12, "Header map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw AbstractC8887s0.m18167n(method2, i12, AbstractC2834b.m8493j("Header map contained null value for key '", str2, "'."), new Object[0]);
                    }
                    c8873l0.m18142b(str2, value2.toString(), this.f36940g);
                }
                return;
            default:
                Map map3 = (Map) obj;
                int i13 = this.f36939f;
                Method method3 = this.f36938e;
                if (map3 == null) {
                    throw AbstractC8887s0.m18167n(method3, i13, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry3 : map3.entrySet()) {
                    String str3 = (String) entry3.getKey();
                    if (str3 == null) {
                        throw AbstractC8887s0.m18167n(method3, i13, "Query map contained null key.", new Object[0]);
                    }
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        throw AbstractC8887s0.m18167n(method3, i13, AbstractC2834b.m8493j("Query map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    String string2 = value3.toString();
                    if (string2 == null) {
                        throw AbstractC8887s0.m18167n(method3, i13, "Query map value '" + value3 + "' converted to null by " + C8850a.class.getName() + " for key '" + str3 + "'.", new Object[0]);
                    }
                    c8873l0.m18144d(str3, string2, this.f36940g);
                }
                return;
        }
    }
}
