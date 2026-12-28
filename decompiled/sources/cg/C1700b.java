package cg;

import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.sec.spac.core.data.local.p075db.dao.AttestationDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.KeyDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.PolicyDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao_Impl;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p187h7.C5349r;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p522w9.AbstractC11121j1;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12365df;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.EnumC13024a;
import p606z6.EnumC13039h0;
import p606z6.EnumC13047l0;

/* JADX INFO: renamed from: cg.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1700b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6727a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6728b;

    public /* synthetic */ C1700b(String str, int i11) {
        this.f6727a = i11;
        this.f6728b = str;
    }

    /* JADX WARN: Code duplicated, block: B:227:0x0512  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z9;
        boolean z11;
        boolean z12;
        Long lValueOf;
        C5349r c5349r;
        EnumC13047l0 enumC13047l0M20421g;
        int i11 = this.f6727a;
        Unit unit = Unit.f28134a;
        String str = this.f6728b;
        switch (i11) {
            case 0:
                return OcrData.toBlockStringList$lambda$5$lambda$4$lambda$3(str, (OcrData.WordInfo) obj);
            case 1:
                return OcrData.joinToStringWithSeparator$lambda$9$lambda$8$lambda$7(str, (OcrData.WordInfo) obj);
            case 2:
                File file = (File) obj;
                if (file.isFile()) {
                    String name = file.getName();
                    AbstractC6405j.m14277e(name, "getName(...)");
                    if (AbstractC12172v.m21686g(name, str, true)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 3:
                return AttestationDao_Impl.lambda$deleteByModel$16(str, (SQLiteConnection) obj);
            case 4:
                return AttestationDao_Impl.lambda$getByModel$6(str, (SQLiteConnection) obj);
            case 5:
                return AttestationDao_Impl.lambda$deleteByNodeId$12(str, (SQLiteConnection) obj);
            case 6:
                return AttestationDao_Impl.lambda$deleteByCheckpointDigest$14(str, (SQLiteConnection) obj);
            case 7:
                return KeyDao_Impl.lambda$getByKeyId$6(str, (SQLiteConnection) obj);
            case 8:
                return KeyDao_Impl.lambda$deleteByKeyId$8(str, (SQLiteConnection) obj);
            case 9:
                return PolicyDao_Impl.lambda$getByPolicyId$6(str, (SQLiteConnection) obj);
            case 10:
                return PolicyDao_Impl.lambda$getByServiceName$7(str, (SQLiteConnection) obj);
            case 11:
                return PolicyDao_Impl.lambda$deleteByPolicyId$9(str, (SQLiteConnection) obj);
            case 12:
                return TiledLogTileCacheDao_Impl.lambda$getTile$2(str, (SQLiteConnection) obj);
            case 13:
                return TokenValidationPolicyDao_Impl.lambda$getByTokenName$6(str, (SQLiteConnection) obj);
            case 14:
                return TokenValidationPolicyDao_Impl.lambda$deleteByTokenName$7(str, (SQLiteConnection) obj);
            case 15:
                ImageOverlayHelper it = (ImageOverlayHelper) obj;
                AbstractC6405j.m14278f(it, "it");
                it.setTargetLanguage(str);
                return unit;
            case 16:
                ImageOverlayHelper it2 = (ImageOverlayHelper) obj;
                AbstractC6405j.m14278f(it2, "it");
                it2.setSourceLanguage(str);
                return unit;
            case 17:
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                try {
                    interfaceC4197aMo2099d0.mo2056u(1, str);
                    if (interfaceC4197aMo2099d0.step()) {
                        z11 = false;
                        if (((int) interfaceC4197aMo2099d0.getLong(0)) != 0) {
                            z12 = true;
                        }
                        interfaceC4197aMo2099d0.close();
                        return Boolean.valueOf(z12);
                    }
                    z11 = false;
                    z12 = z11;
                    interfaceC4197aMo2099d0.close();
                    return Boolean.valueOf(z12);
                } catch (Throwable th2) {
                    interfaceC4197aMo2099d0.close();
                    throw th2;
                }
            case 18:
                SQLiteConnection _connection2 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection2, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d1 = _connection2.mo2099d0("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
                try {
                    interfaceC4197aMo2099d1.mo2056u(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC4197aMo2099d1.step()) {
                        arrayList.add(interfaceC4197aMo2099d1.mo2055H(0));
                    }
                    interfaceC4197aMo2099d1.close();
                    return arrayList;
                } catch (Throwable th3) {
                    interfaceC4197aMo2099d1.close();
                    throw th3;
                }
            case 19:
                SQLiteConnection _connection3 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection3, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d2 = _connection3.mo2099d0("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                try {
                    interfaceC4197aMo2099d2.mo2056u(1, str);
                    return Boolean.valueOf(interfaceC4197aMo2099d2.step() && ((int) interfaceC4197aMo2099d2.getLong(0)) != 0);
                } finally {
                    interfaceC4197aMo2099d2.close();
                }
            case 20:
                SQLiteConnection _connection4 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection4, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d3 = _connection4.mo2099d0("SELECT long_value FROM Preference where `key`=?");
                try {
                    interfaceC4197aMo2099d3.mo2056u(1, str);
                    if (interfaceC4197aMo2099d3.step() && !interfaceC4197aMo2099d3.isNull(0)) {
                        lValueOf = Long.valueOf(interfaceC4197aMo2099d3.getLong(0));
                        break;
                    } else {
                        lValueOf = null;
                    }
                    return lValueOf;
                } finally {
                    interfaceC4197aMo2099d3.close();
                }
            case 21:
                SQLiteConnection _connection5 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection5, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d4 = _connection5.mo2099d0("DELETE FROM SystemIdInfo where work_spec_id=?");
                try {
                    interfaceC4197aMo2099d4.mo2056u(1, str);
                    interfaceC4197aMo2099d4.step();
                    return unit;
                } finally {
                    interfaceC4197aMo2099d4.close();
                }
            case 22:
                SQLiteConnection _connection6 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection6, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d5 = _connection6.mo2099d0("SELECT name FROM workname WHERE work_spec_id=?");
                try {
                    interfaceC4197aMo2099d5.mo2056u(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (interfaceC4197aMo2099d5.step()) {
                        arrayList2.add(interfaceC4197aMo2099d5.mo2055H(0));
                    }
                    interfaceC4197aMo2099d5.close();
                    return arrayList2;
                } catch (Throwable th4) {
                    interfaceC4197aMo2099d5.close();
                    throw th4;
                }
            case 23:
                SQLiteConnection _connection7 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection7, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d6 = _connection7.mo2099d0("DELETE from WorkProgress where work_spec_id=?");
                try {
                    interfaceC4197aMo2099d6.mo2056u(1, str);
                    interfaceC4197aMo2099d6.step();
                    return unit;
                } finally {
                    interfaceC4197aMo2099d6.close();
                }
            case 24:
                SQLiteConnection _connection8 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection8, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d7 = _connection8.mo2099d0("SELECT * FROM workspec WHERE id=?");
                try {
                    interfaceC4197aMo2099d7.mo2056u(1, str);
                    int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "id");
                    int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "state");
                    int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "worker_class_name");
                    int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "input_merger_class_name");
                    int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "input");
                    int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "output");
                    int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "initial_delay");
                    int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "interval_duration");
                    int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "flex_duration");
                    int iM19342d10 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "run_attempt_count");
                    int iM19342d11 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "backoff_policy");
                    int iM19342d12 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "backoff_delay_duration");
                    int iM19342d13 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "last_enqueue_time");
                    int iM19342d14 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "minimum_retention_duration");
                    int iM19342d15 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "schedule_requested_at");
                    int iM19342d16 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "run_in_foreground");
                    int iM19342d17 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "out_of_quota_policy");
                    int iM19342d18 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "period_count");
                    int iM19342d19 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "generation");
                    int iM19342d20 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "next_schedule_time_override");
                    int iM19342d21 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "next_schedule_time_override_generation");
                    int iM19342d22 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "stop_reason");
                    int iM19342d23 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "trace_tag");
                    int iM19342d24 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "backoff_on_system_interruptions");
                    int iM19342d25 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "required_network_type");
                    int iM19342d26 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "required_network_request");
                    int iM19342d27 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "requires_charging");
                    int iM19342d28 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "requires_device_idle");
                    int iM19342d29 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "requires_battery_not_low");
                    int iM19342d30 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "requires_storage_not_low");
                    int iM19342d31 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "trigger_content_update_delay");
                    int iM19342d32 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "trigger_max_content_delay");
                    int iM19342d33 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d7, "content_uri_triggers");
                    if (interfaceC4197aMo2099d7.step()) {
                        String strMo2055H = interfaceC4197aMo2099d7.mo2055H(iM19342d);
                        EnumC13047l0 enumC13047l0M20421g2 = AbstractC11121j1.m20421g((int) interfaceC4197aMo2099d7.getLong(iM19342d2));
                        String strMo2055H2 = interfaceC4197aMo2099d7.mo2055H(iM19342d3);
                        String strMo2055H3 = interfaceC4197aMo2099d7.mo2055H(iM19342d4);
                        byte[] blob = interfaceC4197aMo2099d7.getBlob(iM19342d5);
                        C13038h c13038h = C13038h.f48185b;
                        C13038h c13038hM21890a = AbstractC12365df.m21890a(blob);
                        C13038h c13038hM21890a2 = AbstractC12365df.m21890a(interfaceC4197aMo2099d7.getBlob(iM19342d6));
                        long j11 = interfaceC4197aMo2099d7.getLong(iM19342d7);
                        long j12 = interfaceC4197aMo2099d7.getLong(iM19342d8);
                        long j13 = interfaceC4197aMo2099d7.getLong(iM19342d9);
                        int i12 = (int) interfaceC4197aMo2099d7.getLong(iM19342d10);
                        EnumC13024a enumC13024aM20418d = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d7.getLong(iM19342d11));
                        long j14 = interfaceC4197aMo2099d7.getLong(iM19342d12);
                        long j15 = interfaceC4197aMo2099d7.getLong(iM19342d13);
                        long j16 = interfaceC4197aMo2099d7.getLong(iM19342d14);
                        long j17 = interfaceC4197aMo2099d7.getLong(iM19342d15);
                        boolean z13 = ((int) interfaceC4197aMo2099d7.getLong(iM19342d16)) != 0;
                        EnumC13039h0 enumC13039h0M20420f = AbstractC11121j1.m20420f((int) interfaceC4197aMo2099d7.getLong(iM19342d17));
                        int i13 = (int) interfaceC4197aMo2099d7.getLong(iM19342d18);
                        int i14 = (int) interfaceC4197aMo2099d7.getLong(iM19342d19);
                        long j18 = interfaceC4197aMo2099d7.getLong(iM19342d20);
                        int i15 = (int) interfaceC4197aMo2099d7.getLong(iM19342d21);
                        int i16 = (int) interfaceC4197aMo2099d7.getLong(iM19342d22);
                        String strMo2055H4 = interfaceC4197aMo2099d7.isNull(iM19342d23) ? null : interfaceC4197aMo2099d7.mo2055H(iM19342d23);
                        Integer numValueOf = interfaceC4197aMo2099d7.isNull(iM19342d24) ? null : Integer.valueOf((int) interfaceC4197aMo2099d7.getLong(iM19342d24));
                        c5349r = new C5349r(strMo2055H, enumC13047l0M20421g2, strMo2055H2, strMo2055H3, c13038hM21890a, c13038hM21890a2, j11, j12, j13, new C13032e(AbstractC11121j1.m20426l(interfaceC4197aMo2099d7.getBlob(iM19342d26)), AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d7.getLong(iM19342d25)), ((int) interfaceC4197aMo2099d7.getLong(iM19342d27)) != 0, ((int) interfaceC4197aMo2099d7.getLong(iM19342d28)) != 0, ((int) interfaceC4197aMo2099d7.getLong(iM19342d29)) != 0, ((int) interfaceC4197aMo2099d7.getLong(iM19342d30)) != 0, interfaceC4197aMo2099d7.getLong(iM19342d31), interfaceC4197aMo2099d7.getLong(iM19342d32), AbstractC11121j1.m20416b(interfaceC4197aMo2099d7.getBlob(iM19342d33))), i12, enumC13024aM20418d, j14, j15, j16, j17, z13, enumC13039h0M20420f, i13, i14, j18, i15, i16, strMo2055H4, numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null);
                    } else {
                        c5349r = null;
                    }
                    return c5349r;
                } finally {
                    interfaceC4197aMo2099d7.close();
                }
            case 25:
                SQLiteConnection _connection9 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection9, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d8 = _connection9.mo2099d0("SELECT state FROM workspec WHERE id=?");
                try {
                    interfaceC4197aMo2099d8.mo2056u(1, str);
                    if (interfaceC4197aMo2099d8.step()) {
                        Integer numValueOf2 = interfaceC4197aMo2099d8.isNull(0) ? null : Integer.valueOf((int) interfaceC4197aMo2099d8.getLong(0));
                        if (numValueOf2 != null) {
                            enumC13047l0M20421g = AbstractC11121j1.m20421g(numValueOf2.intValue());
                        } else {
                            enumC13047l0M20421g = null;
                        }
                        break;
                    } else {
                        enumC13047l0M20421g = null;
                    }
                    return enumC13047l0M20421g;
                } finally {
                    interfaceC4197aMo2099d8.close();
                }
            case 26:
                SQLiteConnection _connection10 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection10, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d9 = _connection10.mo2099d0("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    interfaceC4197aMo2099d9.mo2056u(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (interfaceC4197aMo2099d9.step()) {
                        arrayList3.add(interfaceC4197aMo2099d9.mo2055H(0));
                    }
                    interfaceC4197aMo2099d9.close();
                    return arrayList3;
                } catch (Throwable th5) {
                    interfaceC4197aMo2099d9.close();
                    throw th5;
                }
            case 27:
                SQLiteConnection _connection11 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection11, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d10 = _connection11.mo2099d0("UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?");
                try {
                    interfaceC4197aMo2099d10.mo2056u(1, str);
                    interfaceC4197aMo2099d10.step();
                    return Integer.valueOf(AbstractC10078c0.m19333b(_connection11));
                } finally {
                    interfaceC4197aMo2099d10.close();
                }
            case 28:
                SQLiteConnection _connection12 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection12, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d11 = _connection12.mo2099d0("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                try {
                    interfaceC4197aMo2099d11.mo2056u(1, str);
                    ArrayList arrayList4 = new ArrayList();
                    while (interfaceC4197aMo2099d11.step()) {
                        arrayList4.add(interfaceC4197aMo2099d11.mo2055H(0));
                    }
                    interfaceC4197aMo2099d11.close();
                    return arrayList4;
                } catch (Throwable th6) {
                    interfaceC4197aMo2099d11.close();
                    throw th6;
                }
            default:
                SQLiteConnection _connection13 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection13, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d12 = _connection13.mo2099d0("UPDATE workspec SET run_attempt_count=0 WHERE id=?");
                try {
                    interfaceC4197aMo2099d12.mo2056u(1, str);
                    interfaceC4197aMo2099d12.step();
                    return Integer.valueOf(AbstractC10078c0.m19333b(_connection13));
                } finally {
                    interfaceC4197aMo2099d12.close();
                }
        }
    }
}
