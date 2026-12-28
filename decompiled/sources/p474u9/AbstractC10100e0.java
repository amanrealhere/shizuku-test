package p474u9;

import androidx.sqlite.SQLiteConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import nu.C7654d;
import p004a3.C0079g;
import p046c6.C1568h;
import p046c6.C1571k;
import p113e6.InterfaceC4197a;
import p578y9.AbstractC12489ke;

/* JADX INFO: renamed from: u9.e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10100e0 {
    /* JADX INFO: renamed from: a */
    public static final List m19347a(InterfaceC4197a interfaceC4197a) {
        int iM19339a = AbstractC10089d0.m19339a(interfaceC4197a, "id");
        int iM19339a2 = AbstractC10089d0.m19339a(interfaceC4197a, "seq");
        int iM19339a3 = AbstractC10089d0.m19339a(interfaceC4197a, "from");
        int iM19339a4 = AbstractC10089d0.m19339a(interfaceC4197a, "to");
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        while (interfaceC4197a.step()) {
            c7654dM15775e.add(new C1568h((int) interfaceC4197a.getLong(iM19339a), (int) interfaceC4197a.getLong(iM19339a2), interfaceC4197a.mo2055H(iM19339a3), interfaceC4197a.mo2055H(iM19339a4)));
        }
        return AbstractC7332o.m15753o0(AbstractC7333p.m15773c(c7654dM15775e));
    }

    /* JADX INFO: renamed from: b */
    public static final C1571k m19348b(SQLiteConnection sQLiteConnection, String str, boolean z9) {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iM19339a = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "seqno");
            int iM19339a2 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "cid");
            int iM19339a3 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "name");
            int iM19339a4 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "desc");
            if (iM19339a != -1 && iM19339a2 != -1 && iM19339a3 != -1 && iM19339a4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (interfaceC4197aMo2099d0.step()) {
                    if (((int) interfaceC4197aMo2099d0.getLong(iM19339a2)) >= 0) {
                        int i11 = (int) interfaceC4197aMo2099d0.getLong(iM19339a);
                        String strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19339a3);
                        String str2 = interfaceC4197aMo2099d0.getLong(iM19339a4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i11), strMo2055H);
                        linkedHashMap2.put(Integer.valueOf(i11), str2);
                    }
                }
                List listM15754p0 = AbstractC7332o.m15754p0(linkedHashMap.entrySet(), new C0079g(2));
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
                Iterator it = listM15754p0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listM15762v0 = AbstractC7332o.m15762v0(arrayList);
                List listM15754p1 = AbstractC7332o.m15754p0(linkedHashMap2.entrySet(), new C0079g(3));
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(listM15754p1, 10));
                Iterator it2 = listM15754p1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                C1571k c1571k = new C1571k(str, z9, listM15762v0, AbstractC7332o.m15762v0(arrayList2));
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
                return c1571k;
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }
}
