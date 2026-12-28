package p341ob;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p475ub.AbstractC10347h;
import p475ub.C10354o;
import p475ub.C10358s;
import p501vb.AbstractC10746a;
import p578y9.AbstractC12333c1;

/* JADX INFO: renamed from: ob.o */
/* JADX INFO: loaded from: classes.dex */
public final class C7851o extends AbstractC7837a {

    /* JADX INFO: renamed from: c */
    public final C10358s f32722c;

    public C7851o(C10358s c10358s) {
        super(AbstractC7852p.f32723a);
        this.f32722c = c10358s;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16602a(boolean z9, BufferedWriter bufferedWriter, String str, Object obj) throws IOException {
        if (obj != null && !AbstractC10347h.m19609c(obj)) {
            if (z9) {
                z9 = false;
            } else {
                bufferedWriter.write("&");
            }
            bufferedWriter.write(str);
            String strM20080a = AbstractC10746a.f42885a.m20080a(obj instanceof Enum ? C10354o.m19620b((Enum) obj).f41524d : obj.toString());
            if (strM20080a.length() != 0) {
                bufferedWriter.write("=");
                bufferedWriter.write(strM20080a);
            }
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[LOOP:1: B:28:0x006e->B:30:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0034 A[SYNTHETIC] */
    @Override // p475ub.InterfaceC10364y
    /* JADX INFO: renamed from: c */
    public final void mo532c(OutputStream outputStream) throws IOException {
        boolean zM16602a;
        Object value;
        String strM20080a;
        Iterator it;
        C7843g c7843g = this.f32658a;
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, (c7843g == null || c7843g.m16589b() == null) ? StandardCharsets.ISO_8859_1 : c7843g.m16589b()));
        Map map = this.f32722c;
        if (map != null) {
            if (AbstractC10347h.m19609c(map)) {
            }
            zM16602a = true;
            for (Map.Entry entry : map.entrySet()) {
                value = entry.getValue();
                if (value != null) {
                    strM20080a = AbstractC10746a.f42885a.m20080a((String) entry.getKey());
                    Class<?> cls = value.getClass();
                    if (!(value instanceof Iterable) || cls.isArray()) {
                        it = AbstractC12333c1.m21868h(value).iterator();
                        while (it.hasNext()) {
                            zM16602a = m16602a(zM16602a, bufferedWriter, strM20080a, it.next());
                        }
                    } else {
                        zM16602a = m16602a(zM16602a, bufferedWriter, strM20080a, value);
                    }
                }
            }
            bufferedWriter.flush();
        }
        ConcurrentHashMap concurrentHashMap = AbstractC10347h.f41495a;
        map = Collections.EMPTY_MAP;
        zM16602a = true;
        while (r5.hasNext()) {
            value = entry.getValue();
            if (value != null) {
                strM20080a = AbstractC10746a.f42885a.m20080a((String) entry.getKey());
                Class<?> cls2 = value.getClass();
                if (value instanceof Iterable) {
                }
                it = AbstractC12333c1.m21868h(value).iterator();
                while (it.hasNext()) {
                    zM16602a = m16602a(zM16602a, bufferedWriter, strM20080a, it.next());
                }
            }
        }
        bufferedWriter.flush();
    }
}
