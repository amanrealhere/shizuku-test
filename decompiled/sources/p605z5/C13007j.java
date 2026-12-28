package p605z5;

import androidx.room.InterfaceC0688z;
import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.functions.Function1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13007j implements InterfaceC13000c0, InterfaceC0688z {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48094a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48095b;

    public /* synthetic */ C13007j(int i11, Object obj) {
        this.f48094a = i11;
        this.f48095b = obj;
    }

    @Override // androidx.room.InterfaceC0688z
    /* JADX INFO: renamed from: a */
    public final Object mo2098a(String str, Function1 function1, AbstractC9529c abstractC9529c) {
        switch (this.f48094a) {
            case 0:
                return ((C13012o) this.f48095b).mo2098a(str, function1, abstractC9529c);
            default:
                return ((C12998b0) this.f48095b).mo2098a(str, function1, abstractC9529c);
        }
    }

    @Override // p605z5.InterfaceC13000c0
    /* JADX INFO: renamed from: d */
    public final SQLiteConnection mo22519d() {
        switch (this.f48094a) {
            case 0:
                return ((C13012o) this.f48095b).f48110b;
            default:
                return ((C12998b0) this.f48095b).f48057b;
        }
    }
}
