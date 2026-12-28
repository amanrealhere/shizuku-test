package dz;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: dz.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4085h implements InvocationHandler {

    /* JADX INFO: renamed from: g */
    public final ArrayList f20975g;

    /* JADX INFO: renamed from: h */
    public boolean f20976h;

    /* JADX INFO: renamed from: i */
    public String f20977i;

    public C4085h(ArrayList arrayList) {
        this.f20975g = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method method, Object[] objArr) {
        AbstractC6405j.m14278f(proxy, "proxy");
        AbstractC6405j.m14278f(method, "method");
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (AbstractC6405j.m14274b(name, "supports") && AbstractC6405j.m14274b(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (AbstractC6405j.m14274b(name, "unsupported") && AbstractC6405j.m14274b(Void.TYPE, returnType)) {
            this.f20976h = true;
            return null;
        }
        boolean zM14274b = AbstractC6405j.m14274b(name, "protocols");
        ArrayList arrayList = this.f20975g;
        if (zM14274b && objArr.length == 0) {
            return arrayList;
        }
        if ((AbstractC6405j.m14274b(name, "selectProtocol") || AbstractC6405j.m14274b(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof List) {
                List list = (List) obj;
                int size = list.size();
                if (size >= 0) {
                    int i11 = 0;
                    while (true) {
                        Object obj2 = list.get(i11);
                        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        if (arrayList.contains(str)) {
                            this.f20977i = str;
                            return str;
                        }
                        if (i11 != size) {
                            i11++;
                        }
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.f20977i = str2;
                return str2;
            }
        }
        if ((!AbstractC6405j.m14274b(name, "protocolSelected") && !AbstractC6405j.m14274b(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj3 = objArr[0];
        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.String");
        this.f20977i = (String) obj3;
        return null;
    }
}
