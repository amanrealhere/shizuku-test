package p343od;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import p172g9.AbstractC5116s;
import p374pd.C8221a;
import p457t9.C9778s;
import p500v9.AbstractC10735g;
import p500v9.C10733e;
import sc.C9450q;
import sc.InterfaceC9435b;

/* JADX INFO: renamed from: od.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7875a implements InterfaceC9435b {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C7875a f32750b = new C7875a(1);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C7875a f32751c = new C7875a(2);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32752a;

    public /* synthetic */ C7875a(int i11) {
        this.f32752a = i11;
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        switch (this.f32752a) {
            case 1:
                ArrayList arrayList = new ArrayList(c9450q.mo18603c(C8221a.class));
                AbstractC5116s.m12597g("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, C7876b.f32753a);
                return new C7877c((Context) c9450q.mo18602a(Context.class), (C8221a) arrayList.get(0));
            default:
                C7877c c7877c = (C7877c) c9450q.mo18602a(C7877c.class);
                C7875a c7875a = new C7875a(0);
                c7877c.getClass();
                synchronized (AbstractC10735g.class) {
                    byte b9 = (byte) (((byte) 1) | 2);
                    if (b9 != 3) {
                        StringBuilder sb2 = new StringBuilder();
                        if ((b9 & 1) == 0) {
                            sb2.append(" enableFirelog");
                        }
                        if ((b9 & 2) == 0) {
                            sb2.append(" firelogEventType");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                    }
                    C10733e c10733e = new C10733e();
                    synchronized (AbstractC10735g.class) {
                        try {
                            if (AbstractC10735g.f42862a == null) {
                                AbstractC10735g.f42862a = new C9778s(2);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return c7875a;
                }
                return c7875a;
        }
    }
}
