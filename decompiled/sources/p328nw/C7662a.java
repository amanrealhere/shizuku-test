package p328nw;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: nw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7662a implements Function2 {

    /* JADX INFO: renamed from: b */
    public static final C7662a f32109b = new C7662a(0);

    /* JADX INFO: renamed from: c */
    public static final C7662a f32110c = new C7662a(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32111a;

    public /* synthetic */ C7662a(int i11) {
        this.f32111a = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C7665d loadConstantFromProperty = (C7665d) obj;
        C7679r it = (C7679r) obj2;
        switch (this.f32111a) {
            case 0:
                AbstractC6405j.m14278f(loadConstantFromProperty, "$this$loadConstantFromProperty");
                AbstractC6405j.m14278f(it, "it");
                return loadConstantFromProperty.f32115c.get(it);
            default:
                AbstractC6405j.m14278f(loadConstantFromProperty, "$this$loadConstantFromProperty");
                AbstractC6405j.m14278f(it, "it");
                return loadConstantFromProperty.f32114b.get(it);
        }
    }
}
