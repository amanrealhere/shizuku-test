package td;

import ac.C0218d;
import android.content.Context;
import android.util.SparseArray;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import md.C7253h;
import p359ow.C8056e;
import p390q9.C8553d;
import p393qd.C8570b;
import p522w9.AbstractC11398y;
import p522w9.C11045f0;
import p522w9.C11231og;
import p522w9.C11379wg;
import p522w9.EnumC11076gc;
import p522w9.EnumC11095hc;
import p522w9.EnumC11212ng;
import p522w9.EnumC11265qc;
import p522w9.EnumC11284rc;

/* JADX INFO: renamed from: td.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9786a {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f40177a;

    /* JADX INFO: renamed from: b */
    public static final SparseArray f40178b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f40179c;

    /* JADX INFO: renamed from: d */
    public static final HashMap f40180d;

    static {
        SparseArray sparseArray = new SparseArray();
        f40177a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        f40178b = sparseArray2;
        f40179c = new AtomicReference();
        sparseArray.put(-1, EnumC11265qc.FORMAT_UNKNOWN);
        sparseArray.put(1, EnumC11265qc.FORMAT_CODE_128);
        sparseArray.put(2, EnumC11265qc.FORMAT_CODE_39);
        sparseArray.put(4, EnumC11265qc.FORMAT_CODE_93);
        sparseArray.put(8, EnumC11265qc.FORMAT_CODABAR);
        sparseArray.put(16, EnumC11265qc.FORMAT_DATA_MATRIX);
        sparseArray.put(32, EnumC11265qc.FORMAT_EAN_13);
        sparseArray.put(64, EnumC11265qc.FORMAT_EAN_8);
        sparseArray.put(128, EnumC11265qc.FORMAT_ITF);
        sparseArray.put(256, EnumC11265qc.FORMAT_QR_CODE);
        sparseArray.put(512, EnumC11265qc.FORMAT_UPC_A);
        sparseArray.put(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, EnumC11265qc.FORMAT_UPC_E);
        sparseArray.put(SpenSettingSelectionInfo.FIND_TYPE_TABLE, EnumC11265qc.FORMAT_PDF417);
        sparseArray.put(SpenSettingSelectionInfo.FIND_TYPE_WEB, EnumC11265qc.FORMAT_AZTEC);
        sparseArray2.put(0, EnumC11284rc.TYPE_UNKNOWN);
        sparseArray2.put(1, EnumC11284rc.TYPE_CONTACT_INFO);
        sparseArray2.put(2, EnumC11284rc.TYPE_EMAIL);
        sparseArray2.put(3, EnumC11284rc.TYPE_ISBN);
        sparseArray2.put(4, EnumC11284rc.TYPE_PHONE);
        sparseArray2.put(5, EnumC11284rc.TYPE_PRODUCT);
        sparseArray2.put(6, EnumC11284rc.TYPE_SMS);
        sparseArray2.put(7, EnumC11284rc.TYPE_TEXT);
        sparseArray2.put(8, EnumC11284rc.TYPE_URL);
        sparseArray2.put(9, EnumC11284rc.TYPE_WIFI);
        sparseArray2.put(10, EnumC11284rc.TYPE_GEO);
        sparseArray2.put(11, EnumC11284rc.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, EnumC11284rc.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        f40180d = map;
        map.put(1, EnumC11212ng.CODE_128);
        map.put(2, EnumC11212ng.CODE_39);
        map.put(4, EnumC11212ng.CODE_93);
        map.put(8, EnumC11212ng.CODABAR);
        map.put(16, EnumC11212ng.DATA_MATRIX);
        map.put(32, EnumC11212ng.EAN_13);
        map.put(64, EnumC11212ng.EAN_8);
        map.put(128, EnumC11212ng.ITF);
        map.put(256, EnumC11212ng.QR_CODE);
        map.put(512, EnumC11212ng.UPC_A);
        map.put(Integer.valueOf(SpenSettingSelectionInfo.FIND_TYPE_FORMULA), EnumC11212ng.UPC_E);
        map.put(Integer.valueOf(SpenSettingSelectionInfo.FIND_TYPE_TABLE), EnumC11212ng.PDF417);
        map.put(Integer.valueOf(SpenSettingSelectionInfo.FIND_TYPE_WEB), EnumC11212ng.AZTEC);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003e A[LOOP:0: B:9:0x0038->B:11:0x003e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0034  */
    /* JADX INFO: renamed from: a */
    public static C11231og m19028a(C8570b c8570b) {
        Iterator it;
        c8570b.getClass();
        C0218d c0218d = new C0218d(1);
        Collection collectionValues = f40180d.values();
        if (collectionValues instanceof Collection) {
            Collection collection = collectionValues;
            c0218d.m517f(collection.size() + c0218d.f666b);
            if (collection instanceof AbstractC11398y) {
                c0218d.f666b = ((AbstractC11398y) collection).mo20346e(c0218d.f666b, c0218d.f665a);
            } else {
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    c0218d.m516e(it.next());
                }
            }
        } else {
            it = collectionValues.iterator();
            while (it.hasNext()) {
                c0218d.m516e(it.next());
            }
        }
        C8056e c8056e = new C8056e((char) 0, 22);
        c8056e.f34116b = c0218d.m518g();
        return new C11231og(c8056e);
    }

    /* JADX INFO: renamed from: b */
    public static void m19029b(C11379wg c11379wg, EnumC11076gc enumC11076gc) {
        c11379wg.m20637b(new C8056e(16, enumC11076gc), EnumC11095hc.ON_DEVICE_BARCODE_LOAD);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19030c() {
        AtomicReference atomicReference = f40179c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        Context contextM15607b = C7253h.m15604c().m15607b();
        C11045f0 c11045f0 = C9792g.f40192H;
        boolean z9 = C8553d.m17641a(contextM15607b, "com.google.mlkit.dynamite.barcode") > 0;
        atomicReference.set(Boolean.valueOf(z9));
        return z9;
    }
}
