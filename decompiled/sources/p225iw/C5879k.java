package p225iw;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p534wx.AbstractC11564l;
import p534wx.C11558f;
import p564xv.C12107c;
import p564xv.C12128u;

/* JADX INFO: renamed from: iw.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5879k implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26433a;

    /* JADX INFO: renamed from: b */
    public final C5882n f26434b;

    public /* synthetic */ C5879k(C5882n c5882n, int i11) {
        this.f26433a = i11;
        this.f26434b = c5882n;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f26433a) {
            case 0:
                Class<?>[] declaredClasses = this.f26434b.f26445o.f46058a.getDeclaredClasses();
                AbstractC6405j.m14277e(declaredClasses, "getDeclaredClasses(...)");
                return AbstractC7332o.m15711A0(AbstractC11564l.m20819l(AbstractC11564l.m20818k(new C11558f(AbstractC7329l.m15687d(declaredClasses), false, C12107c.f46033d), C12107c.f46034e)));
            case 1:
                List listM21549b = this.f26434b.f26445o.m21549b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM21549b) {
                    if (((C12128u) obj).f46064a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList, 10));
                if (iM15647a < 16) {
                    iM15647a = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((C12128u) obj2).m21557c(), obj2);
                }
                return linkedHashMap;
            default:
                C5882n c5882n = this.f26434b;
                return AbstractC7325h0.m15657e(c5882n.mo11794a(), c5882n.mo11800g());
        }
    }
}
