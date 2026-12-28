package p187h7;

import androidx.sqlite.SQLiteConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p600z.C12935e;

/* JADX INFO: renamed from: h7.u */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5352u implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24800a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5354w f24801b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SQLiteConnection f24802c;

    public /* synthetic */ C5352u(C5354w c5354w, SQLiteConnection sQLiteConnection, int i11) {
        this.f24800a = i11;
        this.f24801b = c5354w;
        this.f24802c = sQLiteConnection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C12935e _tmpMap = (C12935e) obj;
        switch (this.f24800a) {
            case 0:
                AbstractC6405j.m14278f(_tmpMap, "_tmpMap");
                this.f24801b.m12824a(this.f24802c, _tmpMap);
                break;
            default:
                AbstractC6405j.m14278f(_tmpMap, "_tmpMap");
                this.f24801b.m12825b(this.f24802c, _tmpMap);
                break;
        }
        return Unit.f28134a;
    }
}
