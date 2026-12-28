package p031b8;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p214i8.C5662a;
import p450t0.C9629d;
import p513vy.AbstractC10855c;
import p513vy.C10880s;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p576y7.AbstractC12280e;
import p576y7.C12285j;
import p576y7.C12288m;

/* JADX INFO: renamed from: b8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1080c implements InterfaceC1083f {

    /* JADX INFO: renamed from: a */
    public final ArrayList f4837a;

    public C1080c(ArrayList arrayList) {
        this.f4837a = arrayList;
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: A0 */
    public List mo2685A0() {
        return this.f4837a;
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: C0 */
    public boolean mo2686C0() {
        ArrayList arrayList = this.f4837a;
        return arrayList.size() == 1 && ((C5662a) arrayList.get(0)).m13188c();
    }

    /* JADX INFO: renamed from: a */
    public void m2687a(int i11) {
        ArrayList arrayList = this.f4837a;
        if (arrayList.isEmpty() || !(((Number) arrayList.get(0)).intValue() == i11 || ((Number) AbstractC2834b.m8491h(1, arrayList)).intValue() == i11)) {
            int size = arrayList.size();
            arrayList.add(Integer.valueOf(i11));
            while (size > 0) {
                int i12 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) arrayList.get(i12)).intValue();
                if (i11 <= iIntValue) {
                    break;
                }
                arrayList.set(size, Integer.valueOf(iIntValue));
                size = i12;
            }
            arrayList.set(size, Integer.valueOf(i11));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m2688b(String name, String value) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        AbstractC10855c.m20235a(name);
        AbstractC10855c.m20236b(value, name);
        m2689c(name, value);
    }

    /* JADX INFO: renamed from: c */
    public void m2689c(String name, String value) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        ArrayList arrayList = this.f4837a;
        arrayList.add(name);
        arrayList.add(AbstractC12165o.m21669X(value).toString());
    }

    /* JADX INFO: renamed from: d */
    public void m2690d(String name, String value) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = name.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = name.charAt(i11);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(AbstractC11571b.m20829i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i11), name).toString());
            }
        }
        m2689c(name, value);
    }

    /* JADX INFO: renamed from: e */
    public C10880s m2691e() {
        return new C10880s((String[]) this.f4837a.toArray(new String[0]));
    }

    /* JADX INFO: renamed from: f */
    public void m2692f(String str) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f4837a;
            if (i11 >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i11))) {
                arrayList.remove(i11);
                arrayList.remove(i11);
                i11 -= 2;
            }
            i11 += 2;
        }
    }

    /* JADX INFO: renamed from: g */
    public int m2693g() {
        int iIntValue;
        ArrayList arrayList = this.f4837a;
        if (arrayList.size() <= 0) {
            C9629d.m18778s("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) arrayList.get(0)).intValue();
        while (!arrayList.isEmpty() && ((Number) arrayList.get(0)).intValue() == iIntValue2) {
            arrayList.set(0, AbstractC7332o.m15729Q(arrayList));
            arrayList.remove(arrayList.size() - 1);
            int size = arrayList.size();
            int size2 = arrayList.size() >>> 1;
            int i11 = 0;
            while (i11 < size2) {
                int iIntValue3 = ((Number) arrayList.get(i11)).intValue();
                int i12 = (i11 + 1) * 2;
                int i13 = i12 - 1;
                int iIntValue4 = ((Number) arrayList.get(i13)).intValue();
                if (i12 < size && (iIntValue = ((Number) arrayList.get(i12)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i11, Integer.valueOf(iIntValue));
                    arrayList.set(i12, Integer.valueOf(iIntValue3));
                    i11 = i12;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i11, Integer.valueOf(iIntValue4));
                    arrayList.set(i13, Integer.valueOf(iIntValue3));
                    i11 = i13;
                }
            }
        }
        return iIntValue2;
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: u0 */
    public AbstractC12280e mo2684u0() {
        ArrayList arrayList = this.f4837a;
        return ((C5662a) arrayList.get(0)).m13188c() ? new C12285j(1, arrayList) : new C12288m(arrayList);
    }

    public C1080c(int i11) {
        switch (i11) {
            case 2:
                this.f4837a = new ArrayList(20);
                break;
            default:
                this.f4837a = new ArrayList();
                break;
        }
    }
}
