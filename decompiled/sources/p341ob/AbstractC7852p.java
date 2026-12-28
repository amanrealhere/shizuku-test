package p341ob;

import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p306m8.C7238b;
import p475ub.AbstractC10347h;
import p475ub.C10345f;
import p475ub.C10354o;
import p475ub.C10358s;
import p501vb.AbstractC10746a;
import p578y9.AbstractC12333c1;

/* JADX INFO: renamed from: ob.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7852p {

    /* JADX INFO: renamed from: a */
    public static final String f32723a;

    static {
        C7843g c7843g = new C7843g("application/x-www-form-urlencoded");
        Charset charset = StandardCharsets.UTF_8;
        c7843g.m16590c("charset", charset == null ? null : charset.name());
        f32723a = c7843g.m16588a();
    }

    /* JADX INFO: renamed from: a */
    public static void m16603a(StringReader stringReader, C7839c c7839c, boolean z9) {
        C10345f c10345fM19605b = C10345f.m19605b(C7839c.class, false);
        List listAsList = Arrays.asList(C7839c.class);
        C10358s c10358s = C10358s.class.isAssignableFrom(C7839c.class) ? c7839c : null;
        Map map = Map.class.isAssignableFrom(C7839c.class) ? c7839c : null;
        C7238b c7238b = new C7238b(c7839c);
        StringWriter stringWriter = new StringWriter();
        StringWriter stringWriter2 = new StringWriter();
        boolean z11 = true;
        while (true) {
            int i11 = stringReader.read();
            if (i11 == -1 || i11 == 38) {
                String strM20079a = z9 ? AbstractC10746a.m20079a(stringWriter.toString()) : stringWriter.toString();
                if (strM20079a.length() != 0) {
                    String strM20079a2 = z9 ? AbstractC10746a.m20079a(stringWriter2.toString()) : stringWriter2.toString();
                    C10354o c10354oM19606a = c10345fM19605b.m19606a(strM20079a);
                    if (c10354oM19606a != null) {
                        Field field = c10354oM19606a.f41522b;
                        Type typeM19615i = AbstractC10347h.m19615i(listAsList, field.getGenericType());
                        if (AbstractC12333c1.m21866f(typeM19615i)) {
                            Class clsM21863c = AbstractC12333c1.m21863c(listAsList, AbstractC12333c1.m21862b(typeM19615i));
                            c7238b.m15544E(field, clsM21863c, AbstractC10347h.m19614h(strM20079a2, AbstractC10347h.m19615i(listAsList, clsM21863c)));
                        } else if (AbstractC12333c1.m21867g(AbstractC12333c1.m21863c(listAsList, typeM19615i), Iterable.class)) {
                            Collection collectionM19611e = (Collection) C10354o.m19619a(c7839c, field);
                            if (collectionM19611e == null) {
                                collectionM19611e = AbstractC10347h.m19611e(typeM19615i);
                                c10354oM19606a.m19623e(c7839c, collectionM19611e);
                            }
                            collectionM19611e.add(AbstractC10347h.m19614h(strM20079a2, AbstractC10347h.m19615i(listAsList, typeM19615i == Object.class ? null : AbstractC12333c1.m21861a(typeM19615i, Iterable.class, 0))));
                        } else {
                            c10354oM19606a.m19623e(c7839c, AbstractC10347h.m19614h(strM20079a2, AbstractC10347h.m19615i(listAsList, typeM19615i)));
                        }
                    } else if (map != null) {
                        ArrayList arrayList = (ArrayList) map.get(strM20079a);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            if (c10358s != null) {
                                c10358s.mo18237c(strM20079a, arrayList);
                            } else {
                                map.put(strM20079a, arrayList);
                            }
                        }
                        arrayList.add(strM20079a2);
                    }
                }
                StringWriter stringWriter3 = new StringWriter();
                StringWriter stringWriter4 = new StringWriter();
                if (i11 == -1) {
                    c7238b.m15551L();
                    return;
                } else {
                    stringWriter2 = stringWriter4;
                    z11 = true;
                    stringWriter = stringWriter3;
                }
            } else if (i11 != 61) {
                if (z11) {
                    stringWriter.write(i11);
                } else {
                    stringWriter2.write(i11);
                }
            } else if (z11) {
                z11 = false;
            } else {
                stringWriter2.write(i11);
            }
        }
    }
}
