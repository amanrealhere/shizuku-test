package io.grpc.okhttp.internal;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5708n {

    /* JADX INFO: renamed from: a */
    public static final String[] f25886a = new String[0];

    /* JADX INFO: renamed from: b */
    public static final Charset f25887b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static Object[] m13252a(Object[] objArr, Object[] objArr2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            for (Object obj2 : objArr2) {
                if (obj.equals(obj2)) {
                    arrayList.add(obj2);
                    break;
                }
            }
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) String.class, arrayList.size()));
    }
}
