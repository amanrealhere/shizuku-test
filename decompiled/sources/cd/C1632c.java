package cd;

import bd.InterfaceC1119o;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Collection;
import java.util.Iterator;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13100f0;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1632c extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6583a;

    /* JADX INFO: renamed from: b */
    public final Object f6584b;

    /* JADX INFO: renamed from: c */
    public final Object f6585c;

    public /* synthetic */ C1632c(int i11, Object obj, AbstractC13102g0 abstractC13102g0) {
        this.f6583a = i11;
        this.f6584b = abstractC13102g0;
        this.f6585c = obj;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        int i11 = this.f6583a;
        Collection collection = null;
        LocalDateTime localDateTime = null;
        Object obj = this.f6585c;
        Object obj2 = this.f6584b;
        switch (i11) {
            case 0:
                if (c5412a.mo3509g0() == EnumC5413b.NULL) {
                    c5412a.mo3505W();
                } else {
                    collection = (Collection) ((InterfaceC1119o) obj).mo571b();
                    c5412a.mo3506a();
                    while (c5412a.mo3522y()) {
                        collection.add(((C1662m) obj2).f6653c.mo2771b(c5412a));
                    }
                    c5412a.mo3510j();
                }
                return collection;
            case 1:
                c5412a.mo3508d();
                ZoneOffset zoneOffset = null;
                while (c5412a.mo3509g0() != EnumC5413b.END_OBJECT) {
                    String strMo3504T = c5412a.mo3504T();
                    strMo3504T.getClass();
                    if (strMo3504T.equals("offset")) {
                        zoneOffset = (ZoneOffset) ((AbstractC13102g0) obj).mo2771b(c5412a);
                    } else if (strMo3504T.equals("dateTime")) {
                        localDateTime = (LocalDateTime) ((C13100f0) obj2).mo2771b(c5412a);
                    } else {
                        c5412a.mo3512n0();
                    }
                }
                c5412a.mo3511l();
                C1659l.m3491a(localDateTime, "dateTime", c5412a);
                C1659l.m3491a(zoneOffset, "offset", c5412a);
                return OffsetDateTime.of(localDateTime, zoneOffset);
            default:
                Class cls = (Class) obj2;
                Object objMo2771b = ((C1646g1) obj).f6606c.mo2771b(c5412a);
                if (objMo2771b == null || cls.isInstance(objMo2771b)) {
                    return objMo2771b;
                }
                throw new C13117u("Expected a " + cls.getName() + " but was " + objMo2771b.getClass().getName() + "; at path " + c5412a.mo3520x());
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        switch (this.f6583a) {
            case 0:
                Collection collection = (Collection) obj;
                if (collection != null) {
                    c5414c.mo3531d();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((C1662m) this.f6584b).mo2772c(c5414c, it.next());
                    }
                    c5414c.mo3533j();
                } else {
                    c5414c.mo3536t();
                }
                break;
            case 1:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                c5414c.mo3532e();
                c5414c.mo3535r("dateTime");
                ((C13100f0) this.f6584b).mo2772c(c5414c, offsetDateTime.toLocalDateTime());
                c5414c.mo3535r("offset");
                ((AbstractC13102g0) this.f6585c).mo2772c(c5414c, offsetDateTime.getOffset());
                c5414c.mo3534l();
                break;
            default:
                ((C1646g1) this.f6585c).f6606c.mo2772c(c5414c, obj);
                break;
        }
    }

    public C1632c(C1646g1 c1646g1, Class cls) {
        this.f6583a = 2;
        this.f6585c = c1646g1;
        this.f6584b = cls;
    }
}
