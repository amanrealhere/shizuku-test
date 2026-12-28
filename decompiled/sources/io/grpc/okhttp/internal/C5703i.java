package io.grpc.okhttp.internal;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5703i implements InvocationHandler {

    /* JADX INFO: renamed from: g */
    public final ArrayList f25879g;

    /* JADX INFO: renamed from: h */
    public boolean f25880h;

    /* JADX INFO: renamed from: i */
    public String f25881i;

    public C5703i(ArrayList arrayList) {
        this.f25879g = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (objArr == null) {
            objArr = AbstractC5708n.f25886a;
        }
        if (name.equals("supports") && Boolean.TYPE == returnType) {
            return Boolean.TRUE;
        }
        if (name.equals("unsupported") && Void.TYPE == returnType) {
            this.f25880h = true;
            return null;
        }
        boolean zEquals = name.equals("protocols");
        ArrayList arrayList = this.f25879g;
        if (zEquals && objArr.length == 0) {
            return arrayList;
        }
        if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                List list = (List) obj2;
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (arrayList.contains(list.get(i11))) {
                        String str = (String) list.get(i11);
                        this.f25881i = str;
                        return str;
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.f25881i = str2;
                return str2;
            }
        }
        if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
            return method.invoke(this, objArr);
        }
        this.f25881i = (String) objArr[0];
        return null;
    }
}
