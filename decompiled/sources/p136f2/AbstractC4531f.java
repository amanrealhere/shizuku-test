package p136f2;

import android.os.Bundle;
import android.view.ViewStructure;

/* JADX INFO: renamed from: f2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4531f {
    /* JADX INFO: renamed from: a */
    public static Bundle m11957a(ViewStructure viewStructure) {
        return viewStructure.getExtras();
    }

    /* JADX INFO: renamed from: b */
    public static void m11958b(ViewStructure viewStructure, String str) {
        viewStructure.setClassName(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m11959c(ViewStructure viewStructure, CharSequence charSequence) {
        viewStructure.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: d */
    public static void m11960d(ViewStructure viewStructure, int i11, int i12, int i13, int i14, int i15, int i16) {
        viewStructure.setDimens(i11, i12, i13, i14, i15, i16);
    }

    /* JADX INFO: renamed from: e */
    public static void m11961e(ViewStructure viewStructure, CharSequence charSequence) {
        viewStructure.setText(charSequence);
    }

    /* JADX INFO: renamed from: f */
    public static void m11962f(ViewStructure viewStructure, float f11, int i11, int i12, int i13) {
        viewStructure.setTextStyle(f11, i11, i12, i13);
    }
}
