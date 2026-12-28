package mu;

import java.util.RandomAccess;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mu.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C7330m extends AbstractC7318e implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int[] f30917a;

    public C7330m(int[] iArr) {
        this.f30917a = iArr;
    }

    @Override // mu.AbstractC7310a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return AbstractC7329l.m15688e(((Number) obj).intValue(), this.f30917a);
        }
        return false;
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        return this.f30917a.length;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        return Integer.valueOf(this.f30917a[i11]);
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f30917a;
        AbstractC6405j.m14278f(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (iIntValue == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @Override // mu.AbstractC7310a, java.util.Collection
    public final boolean isEmpty() {
        return this.f30917a.length == 0;
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f30917a;
        AbstractC6405j.m14278f(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (iIntValue == iArr[length]) {
                    return length;
                }
                if (i11 >= 0) {
                    length = i11;
                }
            }
        }
        return -1;
    }
}
