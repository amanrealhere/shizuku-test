package p455t6;

import android.util.Log;
import androidx.fragment.app.C0436e0;
import at.C0776a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p545x9.AbstractC11843p9;

/* JADX INFO: renamed from: t6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9755h extends AbstractC11843p9 {

    /* JADX INFO: renamed from: a */
    public final Object f40118a;

    /* JADX INFO: renamed from: b */
    public final String f40119b;

    /* JADX INFO: renamed from: c */
    public final EnumC9757j f40120c;

    /* JADX INFO: renamed from: d */
    public final C0776a f40121d;

    public C9755h(Object value, String str, C9748a c9748a, EnumC9757j enumC9757j) {
        AbstractC6405j.m14278f(value, "value");
        this.f40118a = value;
        this.f40119b = str;
        this.f40120c = enumC9757j;
        String message = AbstractC11843p9.m21163b(value, str);
        AbstractC6405j.m14278f(message, "message");
        C0776a c0776a = new C0776a(message);
        StackTraceElement[] stackTrace = c0776a.getStackTrace();
        AbstractC6405j.m14277e(stackTrace, "stackTrace");
        c0776a.setStackTrace((StackTraceElement[]) AbstractC7329l.m15699p(2, stackTrace).toArray(new StackTraceElement[0]));
        this.f40121d = c0776a;
    }

    @Override // p545x9.AbstractC11843p9
    /* JADX INFO: renamed from: a */
    public final Object mo19003a() throws C0776a {
        int i11 = AbstractC9754g.f40117a[this.f40120c.ordinal()];
        if (i11 == 1) {
            throw this.f40121d;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                return null;
            }
            throw new C0436e0(7);
        }
        String message = AbstractC11843p9.m21163b(this.f40118a, this.f40119b);
        AbstractC6405j.m14278f(message, "message");
        Log.d("g", message);
        return null;
    }

    @Override // p545x9.AbstractC11843p9
    /* JADX INFO: renamed from: c */
    public final AbstractC11843p9 mo19004c(String str, Function1 function1) {
        return this;
    }
}
