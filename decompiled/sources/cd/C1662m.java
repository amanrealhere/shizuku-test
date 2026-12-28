package cd;

import bd.InterfaceC1119o;
import gd.C5130a;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Iterator;
import java.util.Map;
import p004a3.AbstractC0073a;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p321nd.C7539a;
import p610zc.AbstractC13102g0;
import p610zc.C13100f0;
import p610zc.C13107k;
import p610zc.C13115s;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1662m extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6651a;

    /* JADX INFO: renamed from: b */
    public final Object f6652b;

    /* JADX INFO: renamed from: c */
    public final AbstractC13102g0 f6653c;

    /* JADX INFO: renamed from: d */
    public final Object f6654d;

    public /* synthetic */ C1662m(Object obj, AbstractC13102g0 abstractC13102g0, Object obj2, int i11) {
        this.f6651a = i11;
        this.f6652b = obj;
        this.f6653c = abstractC13102g0;
        this.f6654d = obj2;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        LocalDateTime localDateTime = null;
        Map map = null;
        switch (this.f6651a) {
            case 0:
                c5412a.mo3508d();
                ZoneOffset zoneOffset = null;
                ZoneId zoneId = null;
                while (c5412a.mo3509g0() != EnumC5413b.END_OBJECT) {
                    String strMo3504T = c5412a.mo3504T();
                    strMo3504T.getClass();
                    switch (strMo3504T) {
                        case "offset":
                            zoneOffset = (ZoneOffset) this.f6653c.mo2771b(c5412a);
                            break;
                        case "zone":
                            zoneId = (ZoneId) ((AbstractC13102g0) this.f6654d).mo2771b(c5412a);
                            break;
                        case "dateTime":
                            localDateTime = (LocalDateTime) ((C13100f0) this.f6652b).mo2771b(c5412a);
                            break;
                        default:
                            c5412a.mo3512n0();
                            break;
                    }
                }
                c5412a.mo3511l();
                C1659l.m3491a(localDateTime, "dateTime", c5412a);
                C1659l.m3491a(zoneOffset, "offset", c5412a);
                C1659l.m3491a(zoneId, "zone", c5412a);
                return ZonedDateTime.ofInstant(localDateTime, zoneOffset, zoneId);
            case 1:
                EnumC5413b enumC5413bMo3509g0 = c5412a.mo3509g0();
                if (enumC5413bMo3509g0 == EnumC5413b.NULL) {
                    c5412a.mo3505W();
                } else {
                    map = (Map) ((InterfaceC1119o) this.f6654d).mo571b();
                    if (enumC5413bMo3509g0 == EnumC5413b.BEGIN_ARRAY) {
                        c5412a.mo3506a();
                        while (c5412a.mo3522y()) {
                            c5412a.mo3506a();
                            Object objMo2771b = ((C1662m) this.f6652b).f6653c.mo2771b(c5412a);
                            Object objMo2771b2 = ((C1662m) this.f6653c).f6653c.mo2771b(c5412a);
                            if (map.containsKey(objMo2771b)) {
                                throw new C13117u(AbstractC0073a.m158j(objMo2771b, "duplicate key: "));
                            }
                            map.put(objMo2771b, objMo2771b2);
                            c5412a.mo3510j();
                        }
                        c5412a.mo3510j();
                    } else {
                        c5412a.mo3508d();
                        while (c5412a.mo3522y()) {
                            C7539a.f31619b.getClass();
                            if (c5412a instanceof C1684u) {
                                C1684u c1684u = (C1684u) c5412a;
                                c1684u.m3513r0(EnumC5413b.NAME);
                                Map.Entry entry = (Map.Entry) ((Iterator) c1684u.m3518v0()).next();
                                c1684u.m3521x0(entry.getValue());
                                c1684u.m3521x0(new C13115s((String) entry.getKey()));
                            } else {
                                int iM12939h = c5412a.f25077H;
                                if (iM12939h == 0) {
                                    iM12939h = c5412a.m12939h();
                                }
                                if (iM12939h == 13) {
                                    c5412a.f25077H = 9;
                                } else if (iM12939h == 12) {
                                    c5412a.f25077H = 8;
                                } else {
                                    if (iM12939h != 14) {
                                        throw c5412a.m12947p0("a name");
                                    }
                                    c5412a.f25077H = 10;
                                }
                            }
                            Object objMo2771b3 = ((C1662m) this.f6652b).f6653c.mo2771b(c5412a);
                            Object objMo2771b4 = ((C1662m) this.f6653c).f6653c.mo2771b(c5412a);
                            if (map.containsKey(objMo2771b3)) {
                                throw new C13117u(AbstractC0073a.m158j(objMo2771b3, "duplicate key: "));
                            }
                            map.put(objMo2771b3, objMo2771b4);
                        }
                        c5412a.mo3511l();
                    }
                }
                return map;
            default:
                return this.f6653c.mo2771b(c5412a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) {
        AbstractC13102g0 abstractC13102g0Mo3490d;
        switch (this.f6651a) {
            case 0:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                if (zonedDateTime == null) {
                    c5414c.mo3536t();
                } else {
                    c5414c.mo3532e();
                    c5414c.mo3535r("dateTime");
                    ((C13100f0) this.f6652b).mo2772c(c5414c, zonedDateTime.toLocalDateTime());
                    c5414c.mo3535r("offset");
                    this.f6653c.mo2772c(c5414c, zonedDateTime.getOffset());
                    c5414c.mo3535r("zone");
                    ((AbstractC13102g0) this.f6654d).mo2772c(c5414c, zonedDateTime.getZone());
                    c5414c.mo3534l();
                }
                break;
            case 1:
                Map map = (Map) obj;
                if (map == null) {
                    c5414c.mo3536t();
                } else {
                    c5414c.mo3532e();
                    for (Map.Entry entry : map.entrySet()) {
                        c5414c.mo3535r(String.valueOf(entry.getKey()));
                        ((C1662m) this.f6653c).mo2772c(c5414c, entry.getValue());
                    }
                    c5414c.mo3534l();
                }
                break;
            default:
                Type type = (Type) this.f6654d;
                Type type2 = (obj == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : obj.getClass();
                AbstractC13102g0 abstractC13102g0 = this.f6653c;
                if (type2 != type) {
                    AbstractC13102g0 abstractC13102g0M22573f = ((C13107k) this.f6652b).m22573f(C5130a.get(type2));
                    if (abstractC13102g0M22573f instanceof AbstractC1639e0) {
                        AbstractC13102g0 abstractC13102g1 = abstractC13102g0;
                        while ((abstractC13102g1 instanceof AbstractC1654j0) && (abstractC13102g0Mo3490d = ((AbstractC1654j0) abstractC13102g1).mo3490d()) != abstractC13102g1) {
                            abstractC13102g1 = abstractC13102g0Mo3490d;
                        }
                        if (abstractC13102g1 instanceof AbstractC1639e0) {
                            abstractC13102g0 = abstractC13102g0M22573f;
                        }
                    } else {
                        abstractC13102g0 = abstractC13102g0M22573f;
                    }
                }
                abstractC13102g0.mo2772c(c5414c, obj);
                break;
        }
    }

    public C1662m(C1635d c1635d, C1662m c1662m, C1662m c1662m2, InterfaceC1119o interfaceC1119o) {
        this.f6651a = 1;
        this.f6652b = c1662m;
        this.f6653c = c1662m2;
        this.f6654d = interfaceC1119o;
    }
}
