package p418r8;

import android.content.Context;
import java.util.List;
import p191hb.C5374f;
import p263kd.C6359a;
import p269ku.InterfaceC6439a;
import p306m8.C7238b;
import p443s8.InterfaceC9427b;
import p521w8.C10939a;
import p521w8.C10945g;
import p521w8.C10948j;

/* JADX INFO: renamed from: r8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C8920e implements InterfaceC9427b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37117a;

    /* JADX INFO: renamed from: b */
    public final Object f37118b;

    public /* synthetic */ C8920e(int i11, Object obj) {
        this.f37117a = i11;
        this.f37118b = obj;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        int i11 = this.f37117a;
        int i12 = 21;
        Object obj = this.f37118b;
        switch (i11) {
            case 0:
                return new C7238b((Context) ((C8920e) obj).f37118b, new C6359a(i12), new C5374f(21), 17);
            case 1:
                return obj;
            case 2:
                return new C10945g(new C6359a(i12), new C5374f(21), C10939a.f43576f, (C10948j) ((C8920e) obj).get());
            default:
                Context context = (Context) ((InterfaceC6439a) obj).get();
                List list = C10948j.f43598c;
                return new C10948j(context, "com.google.android.datatransport.events", 4);
        }
    }
}
