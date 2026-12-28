package p187h7;

import androidx.sqlite.SQLiteConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10089d0;

/* JADX INFO: renamed from: h7.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5340i implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f24735b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f24736c;

    public /* synthetic */ C5340i(int i11, String str) {
        this.f24734a = 2;
        this.f24736c = i11;
        this.f24735b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        C5339h c5339h;
        switch (this.f24734a) {
            case 0:
                String str = this.f24735b;
                int i11 = this.f24736c;
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                try {
                    interfaceC4197aMo2099d0.mo2056u(1, str);
                    interfaceC4197aMo2099d0.bindLong(2, i11);
                    int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "work_spec_id");
                    int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "generation");
                    int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "system_id");
                    if (interfaceC4197aMo2099d0.step()) {
                        c5339h = new C5339h(interfaceC4197aMo2099d0.mo2055H(iM19342d), (int) interfaceC4197aMo2099d0.getLong(iM19342d2), (int) interfaceC4197aMo2099d0.getLong(iM19342d3));
                        break;
                    } else {
                        c5339h = null;
                    }
                    return c5339h;
                } finally {
                    interfaceC4197aMo2099d0.close();
                }
            case 1:
                String str2 = this.f24735b;
                int i12 = this.f24736c;
                SQLiteConnection _connection2 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection2, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d1 = _connection2.mo2099d0("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)");
                try {
                    interfaceC4197aMo2099d1.mo2056u(1, str2);
                    interfaceC4197aMo2099d1.bindLong(2, i12);
                    interfaceC4197aMo2099d1.step();
                } finally {
                    interfaceC4197aMo2099d1.close();
                }
                break;
            default:
                int i13 = this.f24736c;
                String str3 = this.f24735b;
                SQLiteConnection _connection3 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection3, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d2 = _connection3.mo2099d0("UPDATE workspec SET stop_reason=? WHERE id=?");
                try {
                    interfaceC4197aMo2099d2.bindLong(1, i13);
                    interfaceC4197aMo2099d2.mo2056u(2, str3);
                    interfaceC4197aMo2099d2.step();
                } finally {
                    interfaceC4197aMo2099d2.close();
                }
                break;
        }
        return Unit.f28134a;
    }

    public /* synthetic */ C5340i(String str, int i11, int i12) {
        this.f24734a = i12;
        this.f24735b = str;
        this.f24736c = i11;
    }
}
