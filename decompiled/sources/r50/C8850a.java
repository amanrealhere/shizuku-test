package r50;

import az.C0953h;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import p227iz.C5906g;
import p513vy.AbstractC10860e0;
import p513vy.AbstractC10866h0;

/* JADX INFO: renamed from: r50.a */
/* JADX INFO: loaded from: classes2.dex */
public class C8850a implements InterfaceC8870k {

    /* JADX INFO: renamed from: b */
    public static final C8850a f36925b = new C8850a(0);

    /* JADX INFO: renamed from: c */
    public static final C8850a f36926c = new C8850a(1);

    /* JADX INFO: renamed from: d */
    public static final C8850a f36927d = new C8850a(2);

    /* JADX INFO: renamed from: e */
    public static final C8850a f36928e = new C8850a(3);

    /* JADX INFO: renamed from: f */
    public static final C8850a f36929f = new C8850a(4);

    /* JADX INFO: renamed from: s */
    public static final C8850a f36930s = new C8850a(5);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36931a;

    public /* synthetic */ C8850a(int i11) {
        this.f36931a = i11;
    }

    /* JADX INFO: renamed from: a */
    public List mo18129a(Executor executor) {
        return Collections.singletonList(new C8874m(executor));
    }

    /* JADX INFO: renamed from: b */
    public List mo18130b() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: c */
    public String mo18131c(Method method, int i11) {
        return "parameter #" + (i11 + 1);
    }

    /* JADX INFO: renamed from: d */
    public Object mo18132d(Object obj, Method method, Object[] objArr) {
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: e */
    public boolean mo18133e(Method method) {
        return false;
    }

    @Override // r50.InterfaceC8870k
    /* JADX INFO: renamed from: n */
    public Object mo17158n(Object obj) {
        switch (this.f36931a) {
            case 0:
                return obj.toString();
            case 1:
                AbstractC10866h0 abstractC10866h0 = (AbstractC10866h0) obj;
                try {
                    C5906g c5906g = new C5906g();
                    abstractC10866h0.mo2500h().mo13518V(c5906g);
                    return new C0953h(abstractC10866h0.mo2499e(), abstractC10866h0.mo2498d(), c5906g, 1);
                } finally {
                    abstractC10866h0.close();
                }
            case 2:
                return (AbstractC10860e0) obj;
            case 3:
                return (AbstractC10866h0) obj;
            case 4:
                ((AbstractC10866h0) obj).close();
                return Unit.f28134a;
            default:
                ((AbstractC10866h0) obj).close();
                return null;
        }
    }
}
