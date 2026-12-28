package dz;

import co.AbstractC1708a;
import java.util.ArrayList;
import java.util.Collections;
import p474u9.AbstractC10278u8;

/* JADX INFO: renamed from: dz.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4080c {
    /* JADX INFO: renamed from: a */
    public static ArrayList m11523a(Object... objArr) {
        int length = objArr.length;
        AbstractC1708a.m3538b(length, "arraySize");
        ArrayList arrayList = new ArrayList(AbstractC10278u8.m19544a(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }
}
