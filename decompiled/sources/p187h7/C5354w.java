package p187h7;

import ai.C0261d;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import cg.C1700b;
import com.sec.spac.core.data.local.p075db.dao.C3364y;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10067b0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10111f0;
import p474u9.AbstractC10319z;
import p578y9.AbstractC12365df;
import p600z.C12927a;
import p600z.C12929b;
import p600z.C12935e;
import p606z6.C13038h;
import p606z6.EnumC13047l0;

/* JADX INFO: renamed from: h7.w */
/* JADX INFO: loaded from: classes.dex */
public final class C5354w {

    /* JADX INFO: renamed from: a */
    public final RoomDatabase f24803a;

    /* JADX INFO: renamed from: b */
    public final C5333b f24804b = new C5333b(5);

    /* JADX INFO: renamed from: c */
    public final C5353v f24805c = new C5353v();

    public C5354w(RoomDatabase roomDatabase) {
        this.f24803a = roomDatabase;
    }

    /* JADX INFO: renamed from: a */
    public final void m12824a(SQLiteConnection sQLiteConnection, C12935e c12935e) {
        C12929b c12929b = (C12929b) c12935e.keySet();
        C12935e c12935e2 = c12929b.f47840a;
        if (c12935e2.isEmpty()) {
            return;
        }
        if (c12935e.f47858c > 999) {
            AbstractC10067b0.m19327a(c12935e, new C5352u(this, sQLiteConnection, 0));
            return;
        }
        StringBuilder sbM170v = AbstractC0073a.m170v("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        AbstractC10111f0.m19353a(c12935e2.f47858c, sbM170v);
        sbM170v.append(")");
        String string = sbM170v.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0(string);
        Iterator it = c12929b.iterator();
        int i11 = 1;
        while (true) {
            C12927a c12927a = (C12927a) it;
            if (!c12927a.hasNext()) {
                try {
                    break;
                } catch (Throwable th2) {
                    interfaceC4197aMo2099d0.close();
                    throw th2;
                }
            }
            interfaceC4197aMo2099d0.mo2056u(i11, (String) c12927a.next());
            i11++;
        }
        int iM19341c = AbstractC10089d0.m19341c(interfaceC4197aMo2099d0, "work_spec_id");
        if (iM19341c == -1) {
            interfaceC4197aMo2099d0.close();
            return;
        }
        while (interfaceC4197aMo2099d0.step()) {
            List list = (List) c12935e.get(interfaceC4197aMo2099d0.mo2055H(iM19341c));
            if (list != null) {
                byte[] blob = interfaceC4197aMo2099d0.getBlob(0);
                C13038h c13038h = C13038h.f48185b;
                list.add(AbstractC12365df.m21890a(blob));
            }
        }
        interfaceC4197aMo2099d0.close();
    }

    /* JADX INFO: renamed from: b */
    public final void m12825b(SQLiteConnection sQLiteConnection, C12935e c12935e) {
        C12929b c12929b = (C12929b) c12935e.keySet();
        C12935e c12935e2 = c12929b.f47840a;
        if (c12935e2.isEmpty()) {
            return;
        }
        if (c12935e.f47858c > 999) {
            AbstractC10067b0.m19327a(c12935e, new C5352u(this, sQLiteConnection, 1));
            return;
        }
        StringBuilder sbM170v = AbstractC0073a.m170v("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        AbstractC10111f0.m19353a(c12935e2.f47858c, sbM170v);
        sbM170v.append(")");
        String string = sbM170v.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0(string);
        Iterator it = c12929b.iterator();
        int i11 = 1;
        while (true) {
            C12927a c12927a = (C12927a) it;
            if (!c12927a.hasNext()) {
                try {
                    break;
                } catch (Throwable th2) {
                    interfaceC4197aMo2099d0.close();
                    throw th2;
                }
            }
            interfaceC4197aMo2099d0.mo2056u(i11, (String) c12927a.next());
            i11++;
        }
        int iM19341c = AbstractC10089d0.m19341c(interfaceC4197aMo2099d0, "work_spec_id");
        if (iM19341c == -1) {
            interfaceC4197aMo2099d0.close();
            return;
        }
        while (interfaceC4197aMo2099d0.step()) {
            List list = (List) c12935e.get(interfaceC4197aMo2099d0.mo2055H(iM19341c));
            if (list != null) {
                list.add(interfaceC4197aMo2099d0.mo2055H(0));
            }
        }
        interfaceC4197aMo2099d0.close();
    }

    /* JADX INFO: renamed from: c */
    public final void m12826c(String id2) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC10319z.m19575c(this.f24803a, false, true, new C5351t(id2, 3));
    }

    /* JADX INFO: renamed from: d */
    public final EnumC13047l0 m12827d(String id2) {
        AbstractC6405j.m14278f(id2, "id");
        return (EnumC13047l0) AbstractC10319z.m19575c(this.f24803a, true, false, new C1700b(id2, 25));
    }

    /* JADX INFO: renamed from: e */
    public final C5349r m12828e(String id2) {
        AbstractC6405j.m14278f(id2, "id");
        return (C5349r) AbstractC10319z.m19575c(this.f24803a, true, false, new C1700b(id2, 24));
    }

    /* JADX INFO: renamed from: f */
    public final List m12829f(String name) {
        AbstractC6405j.m14278f(name, "name");
        return (List) AbstractC10319z.m19575c(this.f24803a, true, false, new C5351t(name, 4));
    }

    /* JADX INFO: renamed from: g */
    public final int m12830g(long j11, String id2) {
        AbstractC6405j.m14278f(id2, "id");
        return ((Number) AbstractC10319z.m19575c(this.f24803a, false, true, new C3364y(1, j11, id2))).intValue();
    }

    /* JADX INFO: renamed from: h */
    public final void m12831h(int i11, String id2) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC10319z.m19575c(this.f24803a, false, true, new C5340i(id2, i11, 1));
    }

    /* JADX INFO: renamed from: i */
    public final void m12832i(long j11, String id2) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC10319z.m19575c(this.f24803a, false, true, new C3364y(2, j11, id2));
    }

    /* JADX INFO: renamed from: j */
    public final int m12833j(EnumC13047l0 state, String id2) {
        AbstractC6405j.m14278f(state, "state");
        AbstractC6405j.m14278f(id2, "id");
        return ((Number) AbstractC10319z.m19575c(this.f24803a, false, true, new C0261d(19, state, id2))).intValue();
    }

    /* JADX INFO: renamed from: k */
    public final void m12834k(int i11, String id2) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC10319z.m19575c(this.f24803a, false, true, new C5340i(i11, id2));
    }
}
