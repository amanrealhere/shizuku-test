package p522w9;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
import p116e9.C4213e;
import p172g9.C5108k;
import p215i9.C5665b;

/* JADX INFO: renamed from: w9.xg */
/* JADX INFO: loaded from: classes.dex */
public final class C11397xg {

    /* JADX INFO: renamed from: a */
    public final C5665b f44291a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f44292b;

    public C11397xg(Context context, int i11) {
        switch (i11) {
            case 1:
                this.f44292b = new AtomicLong(-1L);
                this.f44291a = new C5665b(context, C5665b.f25787j, new C5108k("mlkit:vision"), C4213e.f21327c);
                break;
            default:
                this.f44292b = new AtomicLong(-1L);
                this.f44291a = new C5665b(context, C5665b.f25787j, new C5108k("mlkit:vision"), C4213e.f21327c);
                break;
        }
    }
}
