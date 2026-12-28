package p545x9;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p355os.C7998v;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: x9.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11953z {
    /* JADX INFO: renamed from: a */
    public static C7998v m21363a(CharSequence value) {
        AbstractC6405j.m14278f(value, "value");
        List listM21661P = AbstractC12165o.m21661P(value, new String[]{"/", "."}, 6);
        if (listM21661P.size() != 3) {
            throw new IllegalStateException(("Failed to parse HttpProtocolVersion. Expected format: protocol/major.minor, but actual: " + ((Object) value)).toString());
        }
        String name = (String) listM21661P.get(0);
        String str = (String) listM21661P.get(1);
        String str2 = (String) listM21661P.get(2);
        int i11 = Integer.parseInt(str);
        int i12 = Integer.parseInt(str2);
        AbstractC6405j.m14278f(name, "name");
        if (name.equals("HTTP") && i11 == 1 && i12 == 0) {
            return C7998v.f33909f;
        }
        if (name.equals("HTTP") && i11 == 1 && i12 == 1) {
            return C7998v.f33908e;
        }
        return (name.equals("HTTP") && i11 == 2 && i12 == 0) ? C7998v.f33907d : new C7998v(name, i11, i12);
    }
}
