package p187h7;

import androidx.sqlite.SQLiteConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: h7.s */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5350s implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24795a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5354w f24796b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5349r f24797c;

    public /* synthetic */ C5350s(C5354w c5354w, C5349r c5349r, int i11) {
        this.f24795a = i11;
        this.f24796b = c5354w;
        this.f24797c = c5349r;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SQLiteConnection _connection = (SQLiteConnection) obj;
        switch (this.f24795a) {
            case 0:
                AbstractC6405j.m14278f(_connection, "_connection");
                this.f24796b.f24804b.insert(_connection, this.f24797c);
                break;
            default:
                AbstractC6405j.m14278f(_connection, "_connection");
                this.f24796b.f24805c.handle(_connection, this.f24797c);
                break;
        }
        return Unit.f28134a;
    }
}
