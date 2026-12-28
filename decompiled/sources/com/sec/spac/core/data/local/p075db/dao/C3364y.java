package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.y */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3364y implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18932a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f18933b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18934c;

    public /* synthetic */ C3364y(int i11, long j11, String str) {
        this.f18932a = i11;
        this.f18933b = j11;
        this.f18934c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        switch (this.f18932a) {
            case 0:
                return TiledLogTileCacheDao_Impl.lambda$touchTile$5(this.f18933b, this.f18934c, (SQLiteConnection) obj);
            case 1:
                long j11 = this.f18933b;
                String str = this.f18934c;
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
                try {
                    interfaceC4197aMo2099d0.bindLong(1, j11);
                    interfaceC4197aMo2099d0.mo2056u(2, str);
                    interfaceC4197aMo2099d0.step();
                    return Integer.valueOf(AbstractC10078c0.m19333b(_connection));
                } finally {
                    interfaceC4197aMo2099d0.close();
                }
            default:
                long j12 = this.f18933b;
                String str2 = this.f18934c;
                SQLiteConnection _connection2 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection2, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d1 = _connection2.mo2099d0("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
                try {
                    interfaceC4197aMo2099d1.bindLong(1, j12);
                    interfaceC4197aMo2099d1.mo2056u(2, str2);
                    interfaceC4197aMo2099d1.step();
                    return Unit.f28134a;
                } finally {
                    interfaceC4197aMo2099d1.close();
                }
        }
    }
}
