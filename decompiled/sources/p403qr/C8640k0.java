package p403qr;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p306m8.C7238b;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: qr.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8640k0 {

    /* JADX INFO: renamed from: d */
    public static final Object[][] f36390d = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

    /* JADX INFO: renamed from: a */
    public List f36391a;

    /* JADX INFO: renamed from: b */
    public C8606a f36392b;

    /* JADX INFO: renamed from: c */
    public Object[][] f36393c;

    /* JADX INFO: renamed from: a */
    public final void m17777a(C8473c c8473c, Object obj) {
        int length = 0;
        while (true) {
            Object[][] objArr = this.f36393c;
            if (length >= objArr.length) {
                length = -1;
                break;
            } else if (c8473c.equals(objArr[length][0])) {
                break;
            } else {
                length++;
            }
        }
        if (length == -1) {
            Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.f36393c.length + 1, 2);
            Object[][] objArr3 = this.f36393c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f36393c = objArr2;
            length = objArr2.length - 1;
        }
        this.f36393c[length] = new Object[]{c8473c, obj};
    }

    /* JADX INFO: renamed from: b */
    public final C7238b m17778b() {
        return new C7238b(this.f36391a, this.f36392b, this.f36393c);
    }

    /* JADX INFO: renamed from: c */
    public final void m17779c(List list) {
        AbstractC12580pf.m22108e(!list.isEmpty(), "addrs is empty");
        this.f36391a = Collections.unmodifiableList(new ArrayList(list));
    }
}
