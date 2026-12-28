package p545x9;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5478g;
import p200hv.C5479h;
import p407qw.C8724a;

/* JADX INFO: renamed from: x9.b7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11673b7 {
    /* JADX INFO: renamed from: a */
    public static C8724a m20958a(InputStream inputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        C5479h c5479h = new C5479h(1, dataInputStream.readInt(), 1);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479h, 10));
        C5478g it = c5479h.iterator();
        while (it.f25227c) {
            it.nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
        int[] iArrM15760u0 = AbstractC7332o.m15760u0(arrayList);
        return new C8724a(Arrays.copyOf(iArrM15760u0, iArrM15760u0.length));
    }
}
