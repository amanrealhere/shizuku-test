package p187h7;

import androidx.sqlite.SQLiteConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p600z.C12935e;

/* JADX INFO: renamed from: h7.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5337f implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24727a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5338g f24728b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SQLiteConnection f24729c;

    public /* synthetic */ C5337f(C5338g c5338g, SQLiteConnection sQLiteConnection, int i11) {
        this.f24727a = i11;
        this.f24728b = c5338g;
        this.f24729c = sQLiteConnection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C12935e _tmpMap = (C12935e) obj;
        switch (this.f24727a) {
            case 0:
                AbstractC6405j.m14278f(_tmpMap, "_tmpMap");
                this.f24728b.m12817a(this.f24729c, _tmpMap);
                break;
            default:
                AbstractC6405j.m14278f(_tmpMap, "_tmpMap");
                this.f24728b.m12818b(this.f24729c, _tmpMap);
                break;
        }
        return Unit.f28134a;
    }
}
