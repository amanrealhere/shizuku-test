package p187h7;

import ai.C0261d;
import androidx.sqlite.SQLiteConnection;
import androidx.work.impl.WorkDatabase;
import com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.UriBarcodeAdapterFactory;
import com.sec.spac.core.infra.storage.C3409f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p112e5.C4193a;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10319z;
import p522w9.AbstractC11121j1;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12365df;
import p606z6.C13038h;
import p606z6.EnumC13047l0;

/* JADX INFO: renamed from: h7.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5351t implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24798a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f24799b;

    public /* synthetic */ C5351t(String str, int i11) {
        this.f24798a = i11;
        this.f24799b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i11 = this.f24798a;
        Unit unit = Unit.f28134a;
        String name = this.f24799b;
        switch (i11) {
            case 0:
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("UPDATE workspec SET period_count=period_count+1 WHERE id=?");
                try {
                    interfaceC4197aMo2099d0.mo2056u(1, name);
                    interfaceC4197aMo2099d0.step();
                    return unit;
                } finally {
                    interfaceC4197aMo2099d0.close();
                }
            case 1:
                SQLiteConnection _connection2 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection2, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d1 = _connection2.mo2099d0("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                try {
                    interfaceC4197aMo2099d1.mo2056u(1, name);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC4197aMo2099d1.step()) {
                        byte[] blob = interfaceC4197aMo2099d1.getBlob(0);
                        C13038h c13038h = C13038h.f48185b;
                        arrayList.add(AbstractC12365df.m21890a(blob));
                    }
                    interfaceC4197aMo2099d1.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC4197aMo2099d1.close();
                    throw th2;
                }
            case 2:
                SQLiteConnection _connection3 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection3, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d2 = _connection3.mo2099d0("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?");
                try {
                    interfaceC4197aMo2099d2.mo2056u(1, name);
                    interfaceC4197aMo2099d2.step();
                    return Integer.valueOf(AbstractC10078c0.m19333b(_connection3));
                } finally {
                    interfaceC4197aMo2099d2.close();
                }
            case 3:
                SQLiteConnection _connection4 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection4, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d3 = _connection4.mo2099d0("DELETE FROM workspec WHERE id=?");
                try {
                    interfaceC4197aMo2099d3.mo2056u(1, name);
                    interfaceC4197aMo2099d3.step();
                    return unit;
                } finally {
                    interfaceC4197aMo2099d3.close();
                }
            case 4:
                SQLiteConnection _connection5 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection5, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d4 = _connection5.mo2099d0("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    interfaceC4197aMo2099d4.mo2056u(1, name);
                    ArrayList arrayList2 = new ArrayList();
                    while (interfaceC4197aMo2099d4.step()) {
                        String id2 = interfaceC4197aMo2099d4.mo2055H(0);
                        EnumC13047l0 state = AbstractC11121j1.m20421g((int) interfaceC4197aMo2099d4.getLong(1));
                        AbstractC6405j.m14278f(id2, "id");
                        AbstractC6405j.m14278f(state, "state");
                        C5347p c5347p = new C5347p();
                        c5347p.f24749a = id2;
                        c5347p.f24750b = state;
                        arrayList2.add(c5347p);
                    }
                    interfaceC4197aMo2099d4.close();
                    return arrayList2;
                } catch (Throwable th3) {
                    interfaceC4197aMo2099d4.close();
                    throw th3;
                }
            case 5:
                SQLiteConnection _connection6 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection6, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d5 = _connection6.mo2099d0("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                try {
                    interfaceC4197aMo2099d5.mo2056u(1, name);
                    ArrayList arrayList3 = new ArrayList();
                    while (interfaceC4197aMo2099d5.step()) {
                        arrayList3.add(interfaceC4197aMo2099d5.mo2055H(0));
                    }
                    interfaceC4197aMo2099d5.close();
                    return arrayList3;
                } catch (Throwable th4) {
                    interfaceC4197aMo2099d5.close();
                    throw th4;
                }
            case 6:
                SQLiteConnection _connection7 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection7, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d6 = _connection7.mo2099d0("DELETE FROM worktag WHERE work_spec_id=?");
                try {
                    interfaceC4197aMo2099d6.mo2056u(1, name);
                    interfaceC4197aMo2099d6.step();
                    return unit;
                } finally {
                    interfaceC4197aMo2099d6.close();
                }
            case 7:
                WorkDatabase db2 = (WorkDatabase) obj;
                AbstractC6405j.m14278f(db2, "db");
                C4193a c4193a = C5349r.f24768A;
                C5354w c5354wMo2143h = db2.mo2143h();
                c5354wMo2143h.getClass();
                AbstractC6405j.m14278f(name, "name");
                Object objApply = c4193a.apply((List) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, true, true, new C0261d(21, name, c5354wMo2143h)));
                AbstractC6405j.m14277e(objApply, "apply(...)");
                return (List) objApply;
            case 8:
                return Boolean.valueOf(UriBarcodeAdapterFactory.isQuickShareUri$lambda$4(name, (String) obj));
            case 9:
                return Boolean.valueOf(UriBarcodeAdapterFactory.isSamsungAccountUri$lambda$6(name, (String) obj));
            case 10:
                return Boolean.valueOf(UriBarcodeAdapterFactory.isGalaxyStoreUri$lambda$2(name, (String) obj));
            case 11:
                return Boolean.valueOf(UriBarcodeAdapterFactory.isPlayStoreUri$lambda$0(name, (String) obj));
            case 12:
                C3409f editSuspend = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend, "$this$editSuspend");
                editSuspend.m10390c("app_id", name);
                return unit;
            case 13:
                C3409f editSuspend2 = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend2, "$this$editSuspend");
                editSuspend2.m10390c("last_successful_policy_endpoint", name);
                return unit;
            default:
                String it = (String) obj;
                AbstractC6405j.m14278f(it, "it");
                if (AbstractC12165o.m21648C(it)) {
                    return it.length() < name.length() ? name : it;
                }
                return AbstractC10177l0.m19441g(name, it);
        }
    }
}
