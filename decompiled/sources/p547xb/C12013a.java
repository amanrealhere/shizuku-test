package p547xb;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import p341ob.C7839c;
import p341ob.C7842f;
import p341ob.C7844h;
import p341ob.C7845i;
import p341ob.InterfaceC7849m;
import p523wb.AbstractC11434a;

/* JADX INFO: renamed from: xb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12013a implements InterfaceC7849m {

    /* JADX INFO: renamed from: b */
    public static final Logger f45784b = Logger.getLogger(C12013a.class.getName());

    /* JADX INFO: renamed from: c */
    public static final Pattern f45785c = Pattern.compile("\\s*error\\s*=\\s*\"?invalid_token\"?");

    /* JADX INFO: renamed from: a */
    public final AbstractC11434a f45786a;

    public C12013a(AbstractC11434a abstractC11434a) {
        abstractC11434a.getClass();
        this.f45786a = abstractC11434a;
    }

    @Override // p341ob.InterfaceC7849m
    /* JADX INFO: renamed from: a */
    public final boolean mo14350a(C7844h c7844h, C7845i c7845i, boolean z9) {
        boolean zFind;
        boolean z11;
        List listM16576g = c7845i.f32704g.f32681b.m16576g();
        if (listM16576g == null) {
            zFind = false;
            z11 = false;
            break;
        }
        Iterator it = listM16576g.iterator();
        while (true) {
            if (!it.hasNext()) {
                zFind = false;
                z11 = false;
                break;
            }
            String str = (String) it.next();
            if (str.startsWith("Bearer ")) {
                zFind = f45785c.matcher(str).find();
                z11 = true;
                break;
            }
        }
        if (!z11) {
            zFind = c7845i.f32702e == 401;
        }
        if (zFind) {
            try {
                this.f45786a.mo20694b();
                m21464b(c7844h);
                return true;
            } catch (IOException e2) {
                f45784b.log(Level.SEVERE, "unable to refresh token", (Throwable) e2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m21464b(C7844h c7844h) {
        URI uri;
        c7844h.f32692m = this;
        AbstractC11434a abstractC11434a = this.f45786a;
        abstractC11434a.getClass();
        C7842f c7842f = c7844h.f32680a;
        C7839c c7839c = c7844h.f32689j;
        if (c7839c != null) {
            try {
                uri = new URI(c7839c.m16571f());
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            uri = null;
        }
        Map mapMo20693a = abstractC11434a.mo20693a(uri);
        if (mapMo20693a == null) {
            return;
        }
        for (Map.Entry entry : mapMo20693a.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((Collection) entry.getValue());
            c7842f.put(arrayList, str);
        }
    }
}
