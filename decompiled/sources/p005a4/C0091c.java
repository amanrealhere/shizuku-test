package p005a4;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.screenwriter.common.file.ShareFileTask;
import java.io.File;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.C1433h0;
import p208i2.C5612i;
import p208i2.C5616m;
import p208i2.C5619p;
import p208i2.C5622s;
import p450t0.C9646i0;

/* JADX INFO: renamed from: a4.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0091c implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f240a;

    public /* synthetic */ C0091c(int i11) {
        this.f240a = i11;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f240a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i11 = 0; i11 < bArr.length; i11++) {
                    byte b9 = bArr[i11];
                    byte b11 = bArr2[i11];
                    if (b9 != b11) {
                        return b9 - b11;
                    }
                }
                return 0;
            case 1:
                Rect rect = (Rect) obj;
                Rect rect2 = (Rect) obj2;
                int i12 = rect.left;
                int i13 = rect2.left;
                return (i12 == i13 && (i12 = rect.top) == (i13 = rect2.top) && (i12 = rect.right) == (i13 = rect2.right)) ? rect.bottom - rect2.bottom : i12 - i13;
            case 2:
                Rect rect3 = (Rect) obj;
                Rect rect4 = (Rect) obj2;
                int i14 = rect3.top;
                int i15 = rect4.top;
                if (i14 >= i15 && (i14 != i15 || rect3.left >= rect4.left)) {
                    return (i14 == i15 && rect3.left == rect4.left) ? 0 : 1;
                }
                return -1;
            case 3:
                C1433h0 c1433h0 = (C1433h0) obj;
                C1433h0 c1433h1 = (C1433h0) obj2;
                float f11 = c1433h0.f5764q2.f5926r.f5890q2;
                float f12 = c1433h1.f5764q2.f5926r.f5890q2;
                return f11 == f12 ? AbstractC6405j.m14279g(c1433h0.m3185u(), c1433h1.m3185u()) : Float.compare(f11, f12);
            case 4:
                int i16 = ShareFileTask.f15479k;
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 5:
                C5616m c5616m = (C5616m) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                C5612i c5612i = ((C5616m) obj).f25625d;
                C5622s c5622s = C5619p.f25661n;
                Object obj3 = c5612i.f25615a.get(c5622s);
                if (obj3 == null) {
                    obj3 = objValueOf;
                }
                float fFloatValue = ((Number) obj3).floatValue();
                Object obj4 = c5616m.f25625d.f25615a.get(c5622s);
                if (obj4 != null) {
                    objValueOf = obj4;
                }
                return Float.compare(fFloatValue, ((Number) objValueOf).floatValue());
            case 6:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                return (((Number) pair.f28132b).intValue() - ((Number) pair.f28131a).intValue()) - (((Number) pair2.f28132b).intValue() - ((Number) pair2.f28131a).intValue());
            default:
                return AbstractC6405j.m14279g(((C9646i0) obj).f39810b, ((C9646i0) obj2).f39810b);
        }
    }
}
