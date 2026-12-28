package p580yb;

import androidx.fragment.app.C0468m0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import p499v8.C10725d;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: yb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12761a implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f47197a;

    /* JADX INFO: renamed from: b */
    public final Long f47198b;

    /* JADX INFO: renamed from: c */
    public final List f47199c;

    public C12761a(String str, Date date) {
        this.f47197a = str;
        this.f47198b = date == null ? null : Long.valueOf(date.getTime());
        this.f47199c = new ArrayList();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12761a)) {
            return false;
        }
        C12761a c12761a = (C12761a) obj;
        return Objects.equals(this.f47197a, c12761a.f47197a) && Objects.equals(this.f47198b, c12761a.f47198b) && Objects.equals(this.f47199c, c12761a.f47199c);
    }

    public final int hashCode() {
        return Objects.hash(this.f47197a, this.f47198b, this.f47199c);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f47197a, "tokenValue");
        c0468m0M22073b.m1372j(this.f47198b, "expirationTimeMillis");
        c0468m0M22073b.m1372j(this.f47199c, "scopes");
        return c0468m0M22073b.toString();
    }

    public C12761a(C10725d c10725d) {
        this.f47197a = (String) c10725d.f42839b;
        Date date = (Date) c10725d.f42840c;
        this.f47198b = date == null ? null : Long.valueOf(date.getTime());
        this.f47199c = (List) c10725d.f42841d;
    }
}
