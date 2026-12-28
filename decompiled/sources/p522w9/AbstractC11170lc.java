package p522w9;

import java.util.ArrayList;
import java.util.List;
import lv.C6880a1;
import p224iv.EnumC5849m;
import p224iv.InterfaceC5840f;
import p224iv.InterfaceC5850n;

/* JADX INFO: renamed from: w9.lc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11170lc {
    /* JADX INFO: renamed from: a */
    public static final ArrayList m20469a(InterfaceC5840f interfaceC5840f) {
        List parameters = interfaceC5840f.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((C6880a1) ((InterfaceC5850n) obj)).f29869c == EnumC5849m.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
