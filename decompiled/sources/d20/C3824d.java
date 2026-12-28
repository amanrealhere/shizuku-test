package d20;

import b50.C1067g;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p004a3.AbstractC0073a;
import w30.C10927a;

/* JADX INFO: renamed from: d20.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3824d implements PrivilegedAction {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20313a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20314b;

    public /* synthetic */ C3824d(int i11, Object obj) {
        this.f20313a = i11;
        this.f20314b = obj;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f20313a) {
            case 0:
                AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) this.f20314b;
                try {
                    return algorithmParameterSpec.getClass().getMethod("getName", AbstractC3825e.f20315a).invoke(algorithmParameterSpec, AbstractC3825e.f20316b);
                } catch (Exception unused) {
                    return null;
                }
            case 1:
                AlgorithmParameterSpec algorithmParameterSpec2 = (AlgorithmParameterSpec) this.f20314b;
                try {
                    return algorithmParameterSpec2.getClass().getMethod("getContext", AbstractC3825e.f20315a).invoke(algorithmParameterSpec2, AbstractC3825e.f20316b);
                } catch (Exception unused2) {
                    return null;
                }
            default:
                C10927a c10927a = (C10927a) this.f20314b;
                String[] strArr = C10927a.f43550b;
                int i11 = 0;
                while (true) {
                    Class<?> clsLoadClass = null;
                    if (i11 == strArr.length) {
                        return null;
                    }
                    String strM167s = AbstractC0073a.m167s(new StringBuilder("org.bouncycastle.pqc.jcajce.provider."), strArr[i11], "$Mappings");
                    try {
                        ClassLoader classLoader = C10927a.class.getClassLoader();
                        clsLoadClass = classLoader != null ? classLoader.loadClass(strM167s) : (Class) AccessController.doPrivileged(new C1067g(strM167s, 2));
                    } catch (ClassNotFoundException unused3) {
                    }
                    if (clsLoadClass != null) {
                        try {
                            ((AlgorithmProvider) clsLoadClass.newInstance()).mo16628a(c10927a);
                        } catch (Exception e2) {
                            throw new InternalError("cannot create instance of org.bouncycastle.pqc.jcajce.provider." + strArr[i11] + "$Mappings : " + e2);
                        }
                    }
                    i11++;
                }
                break;
        }
    }
}
