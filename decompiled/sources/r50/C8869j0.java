package r50;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: renamed from: r50.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8869j0 extends C8850a {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f36961H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8869j0(int i11) {
        super(7);
        this.f36961H = i11;
    }

    @Override // r50.C8850a
    /* JADX INFO: renamed from: c */
    public String mo18131c(Method method, int i11) {
        switch (this.f36961H) {
            case 1:
                Parameter parameter = method.getParameters()[i11];
                if (!parameter.isNamePresent()) {
                    return super.mo18131c(method, i11);
                }
                return "parameter '" + parameter.getName() + '\'';
            default:
                return super.mo18131c(method, i11);
        }
    }

    @Override // r50.C8850a
    /* JADX INFO: renamed from: d */
    public final Object mo18132d(Object obj, Method method, Object[] objArr) {
        switch (this.f36961H) {
            case 0:
                break;
        }
        return AbstractC8887s0.m18164k(obj, method, objArr);
    }

    @Override // r50.C8850a
    /* JADX INFO: renamed from: e */
    public final boolean mo18133e(Method method) {
        switch (this.f36961H) {
            case 0:
                break;
        }
        return method.isDefault();
    }
}
