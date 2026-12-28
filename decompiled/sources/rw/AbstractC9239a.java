package rw;

import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7330m;
import mu.C7339v;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: rw.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9239a {

    /* JADX INFO: renamed from: a */
    public final int[] f38112a;

    /* JADX INFO: renamed from: b */
    public final int f38113b;

    /* JADX INFO: renamed from: c */
    public final int f38114c;

    /* JADX INFO: renamed from: d */
    public final int f38115d;

    /* JADX INFO: renamed from: e */
    public final List f38116e;

    public AbstractC9239a(int... numbers) {
        List listM15762v0;
        AbstractC6405j.m14278f(numbers, "numbers");
        this.f38112a = numbers;
        Integer numM15708y = AbstractC7329l.m15708y(0, numbers);
        this.f38113b = numM15708y != null ? numM15708y.intValue() : -1;
        Integer numM15708y2 = AbstractC7329l.m15708y(1, numbers);
        this.f38114c = numM15708y2 != null ? numM15708y2.intValue() : -1;
        Integer numM15708y3 = AbstractC7329l.m15708y(2, numbers);
        this.f38115d = numM15708y3 != null ? numM15708y3.intValue() : -1;
        if (numbers.length <= 3) {
            listM15762v0 = C7339v.f30921a;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(AbstractC0073a.m166r(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, '.'));
            }
            listM15762v0 = AbstractC7332o.m15762v0(new C7330m(numbers).subList(3, numbers.length));
        }
        this.f38116e = listM15762v0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18484a(int i11, int i12, int i13) {
        int i14 = this.f38113b;
        if (i14 > i11) {
            return true;
        }
        if (i14 < i11) {
            return false;
        }
        int i15 = this.f38114c;
        if (i15 > i12) {
            return true;
        }
        return i15 >= i12 && this.f38115d >= i13;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        AbstractC9239a abstractC9239a = (AbstractC9239a) obj;
        return this.f38113b == abstractC9239a.f38113b && this.f38114c == abstractC9239a.f38114c && this.f38115d == abstractC9239a.f38115d && AbstractC6405j.m14274b(this.f38116e, abstractC9239a.f38116e);
    }

    public final int hashCode() {
        int i11 = this.f38113b;
        int i12 = (i11 * 31) + this.f38114c + i11;
        int i13 = (i12 * 31) + this.f38115d + i12;
        return this.f38116e.hashCode() + (i13 * 31) + i13;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i11 : this.f38112a) {
            if (i11 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList.isEmpty() ? ModelDownloader.MODEL_FEATURE_UNKNOWN : AbstractC7332o.m15727O(arrayList, ".", null, null, null, 62);
    }
}
