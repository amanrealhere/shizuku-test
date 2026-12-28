package p474u9;

import androidx.sqlite.SQLiteConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.C7340w;
import nu.C7657g;
import nu.C7660j;
import p046c6.C1568h;
import p046c6.C1569i;
import p046c6.C1570j;
import p046c6.C1571k;
import p046c6.C1572l;
import p113e6.InterfaceC4197a;
import p578y9.AbstractC12489ke;

/* JADX INFO: renamed from: u9.g0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10122g0 {
    /* JADX INFO: renamed from: a */
    public static C1572l m19365a(String str, SQLiteConnection connection) {
        Map mapM16186b;
        C7660j c7660j;
        AbstractC6405j.m14278f(connection, "connection");
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0("PRAGMA table_info(`" + str + "`)");
        try {
            long j11 = 0;
            if (interfaceC4197aMo2099d0.step()) {
                int iM19339a = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "name");
                int iM19339a2 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "type");
                int iM19339a3 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "notnull");
                int iM19339a4 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "pk");
                int iM19339a5 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "dflt_value");
                C7657g c7657g = new C7657g();
                do {
                    String strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19339a);
                    c7657g.put(strMo2055H, new C1569i(strMo2055H, interfaceC4197aMo2099d0.mo2055H(iM19339a2), interfaceC4197aMo2099d0.getLong(iM19339a3) != 0, (int) interfaceC4197aMo2099d0.getLong(iM19339a4), interfaceC4197aMo2099d0.isNull(iM19339a5) ? null : interfaceC4197aMo2099d0.mo2055H(iM19339a5), 2));
                } while (interfaceC4197aMo2099d0.step());
                mapM16186b = c7657g.m16186b();
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            } else {
                mapM16186b = C7340w.f30922a;
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            }
            InterfaceC4197a interfaceC4197aMo2099d1 = connection.mo2099d0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iM19339a6 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d1, "id");
                int iM19339a7 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d1, "seq");
                int iM19339a8 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d1, "table");
                int iM19339a9 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d1, "on_delete");
                int iM19339a10 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d1, "on_update");
                List listM19347a = AbstractC10100e0.m19347a(interfaceC4197aMo2099d1);
                interfaceC4197aMo2099d1.reset();
                C7660j c7660j2 = new C7660j();
                while (interfaceC4197aMo2099d1.step()) {
                    if (interfaceC4197aMo2099d1.getLong(iM19339a7) == j11) {
                        int i11 = (int) interfaceC4197aMo2099d1.getLong(iM19339a6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i12 = iM19339a6;
                        ArrayList<C1568h> arrayList3 = new ArrayList();
                        for (Object obj : listM19347a) {
                            int i13 = iM19339a7;
                            List list = listM19347a;
                            if (((C1568h) obj).f6412a == i11) {
                                arrayList3.add(obj);
                            }
                            iM19339a7 = i13;
                            listM19347a = list;
                        }
                        int i14 = iM19339a7;
                        List list2 = listM19347a;
                        for (C1568h c1568h : arrayList3) {
                            arrayList.add(c1568h.f6414c);
                            arrayList2.add(c1568h.f6415d);
                        }
                        c7660j2.add(new C1570j(interfaceC4197aMo2099d1.mo2055H(iM19339a8), interfaceC4197aMo2099d1.mo2055H(iM19339a9), interfaceC4197aMo2099d1.mo2055H(iM19339a10), arrayList, arrayList2));
                        iM19339a6 = i12;
                        iM19339a7 = i14;
                        listM19347a = list2;
                        j11 = 0;
                    }
                }
                C7660j c7660jM15653a = AbstractC7325h0.m15653a(c7660j2);
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d1, null);
                InterfaceC4197a interfaceC4197aMo2099d2 = connection.mo2099d0("PRAGMA index_list(`" + str + "`)");
                try {
                    int iM19339a11 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d2, "name");
                    int iM19339a12 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d2, "origin");
                    int iM19339a13 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d2, "unique");
                    if (iM19339a11 == -1 || iM19339a12 == -1 || iM19339a13 == -1) {
                        AbstractC12489ke.m21999a(interfaceC4197aMo2099d2, null);
                        c7660j = null;
                    } else {
                        C7660j c7660j3 = new C7660j();
                        while (interfaceC4197aMo2099d2.step()) {
                            if ("c".equals(interfaceC4197aMo2099d2.mo2055H(iM19339a12))) {
                                C1571k c1571kM19348b = AbstractC10100e0.m19348b(connection, interfaceC4197aMo2099d2.mo2055H(iM19339a11), interfaceC4197aMo2099d2.getLong(iM19339a13) == 1);
                                if (c1571kM19348b == null) {
                                    AbstractC12489ke.m21999a(interfaceC4197aMo2099d2, null);
                                    c7660j = null;
                                } else {
                                    c7660j3.add(c1571kM19348b);
                                }
                            }
                        }
                        C7660j c7660jM15653a2 = AbstractC7325h0.m15653a(c7660j3);
                        AbstractC12489ke.m21999a(interfaceC4197aMo2099d2, null);
                        c7660j = c7660jM15653a2;
                    }
                    return new C1572l(str, mapM16186b, c7660jM15653a, c7660j);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12489ke.m21999a(interfaceC4197aMo2099d2, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC12489ke.m21999a(interfaceC4197aMo2099d1, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th6);
                throw th7;
            }
        }
    }
}
