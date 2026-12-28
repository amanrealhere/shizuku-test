package py;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: renamed from: py.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8348a {

    /* JADX INFO: renamed from: a */
    public final String f35372a;

    /* JADX INFO: renamed from: b */
    public List f35373b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f35374c;

    /* JADX INFO: renamed from: d */
    public final HashSet f35375d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f35376e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f35377f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f35378g;

    public C8348a(String serialName) {
        AbstractC6405j.m14278f(serialName, "serialName");
        this.f35372a = serialName;
        this.f35373b = C7339v.f30921a;
        this.f35374c = new ArrayList();
        this.f35375d = new HashSet();
        this.f35376e = new ArrayList();
        this.f35377f = new ArrayList();
        this.f35378g = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static void m17471a(C8348a c8348a, String elementName, InterfaceC8354g descriptor) {
        c8348a.getClass();
        AbstractC6405j.m14278f(elementName, "elementName");
        AbstractC6405j.m14278f(descriptor, "descriptor");
        if (!c8348a.f35375d.add(elementName)) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Element with name '", elementName, "' is already registered in ");
            sbM8501r.append(c8348a.f35372a);
            throw new IllegalArgumentException(sbM8501r.toString().toString());
        }
        c8348a.f35374c.add(elementName);
        c8348a.f35376e.add(descriptor);
        c8348a.f35377f.add(C7339v.f30921a);
        c8348a.f35378g.add(false);
    }
}
