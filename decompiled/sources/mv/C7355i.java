package mv;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p086d7.C3953k;

/* JADX INFO: renamed from: mv.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7355i extends AbstractC7369w {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f30953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7355i(Member member, Type type, Class cls, Type[] typeArr, int i11) {
        super(member, type, cls, typeArr);
        this.f30953e = i11;
    }

    @Override // mv.InterfaceC7353g
    public final Object call(Object[] args) {
        switch (this.f30953e) {
            case 0:
                AbstractC6405j.m14278f(args, "args");
                mo15795d(args);
                Constructor constructor = (Constructor) this.f30965a;
                C3953k c3953k = new C3953k(2);
                c3953k.m11380b(args);
                c3953k.m11379a(null);
                ArrayList arrayList = c3953k.f20573a;
                return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                AbstractC6405j.m14278f(args, "args");
                mo15795d(args);
                return ((Constructor) this.f30965a).newInstance(Arrays.copyOf(args, args.length));
        }
    }
}
