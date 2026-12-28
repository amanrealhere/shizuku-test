package p083d4;

import android.view.ViewGroup;
import cr.C3525b;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p490ux.C10484g;
import p534wx.AbstractC11565m;
import p534wx.C11560h;
import p534wx.InterfaceC11562j;
import p566xx.C12159i;
import su.AbstractC9533g;

/* JADX INFO: renamed from: d4.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3903p0 implements InterfaceC11562j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20476a;

    /* JADX INFO: renamed from: b */
    public final Object f20477b;

    public /* synthetic */ C3903p0(int i11, Object obj) {
        this.f20476a = i11;
        this.f20477b = obj;
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [kotlin.jvm.functions.Function2, su.g] */
    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        switch (this.f20476a) {
            case 0:
                return new C3905q0(0, (ViewGroup) this.f20477b);
            case 1:
                return AbstractC6405j.m14280h((Object[]) this.f20477b);
            case 2:
                return ((Iterable) this.f20477b).iterator();
            case 3:
                return AbstractC11565m.m20820a((AbstractC9533g) this.f20477b);
            case 4:
                return (Iterator) this.f20477b;
            case 5:
                return new C10484g(1, this.f20477b);
            case 6:
                return new C11560h(this);
            case 7:
                return new C3525b(1, this);
            default:
                return new C12159i((CharSequence) this.f20477b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3903p0(Function2 function2) {
        this.f20476a = 3;
        this.f20477b = (AbstractC9533g) function2;
    }
}
