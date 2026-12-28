package p187h7;

import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10067b0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10111f0;
import p578y9.AbstractC12365df;
import p600z.C12927a;
import p600z.C12929b;
import p600z.C12935e;
import p606z6.C13038h;

/* JADX INFO: renamed from: h7.g */
/* JADX INFO: loaded from: classes.dex */
public final class C5338g {

    /* JADX INFO: renamed from: a */
    public final RoomDatabase f24730a;

    public C5338g(RoomDatabase roomDatabase) {
        this.f24730a = roomDatabase;
    }

    /* JADX INFO: renamed from: a */
    public final void m12817a(SQLiteConnection sQLiteConnection, C12935e c12935e) {
        C12929b c12929b = (C12929b) c12935e.keySet();
        C12935e c12935e2 = c12929b.f47840a;
        if (c12935e2.isEmpty()) {
            return;
        }
        if (c12935e.f47858c > 999) {
            AbstractC10067b0.m19327a(c12935e, new C5337f(this, sQLiteConnection, 0));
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
    public final void m12818b(SQLiteConnection sQLiteConnection, C12935e c12935e) {
        C12929b c12929b = (C12929b) c12935e.keySet();
        C12935e c12935e2 = c12929b.f47840a;
        if (c12935e2.isEmpty()) {
            return;
        }
        if (c12935e.f47858c > 999) {
            AbstractC10067b0.m19327a(c12935e, new C5337f(this, sQLiteConnection, 1));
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
}
