package p144fa;

import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: fa.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4696c implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22951b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f22952c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f22953d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f22954e;

    public /* synthetic */ C4696c(int i11, int i12, int i13, int i14, String str) {
        this.f22950a = i14;
        this.f22951b = i11;
        this.f22952c = i12;
        this.f22953d = i13;
        this.f22954e = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f22950a;
        String str = this.f22954e;
        int i12 = this.f22953d;
        int i13 = this.f22952c;
        int i14 = this.f22951b;
        switch (i11) {
            case 0:
                int i15 = AppBarLayout.f6851U2;
                return "first state change 0x" + Integer.toHexString(i14) + " -> 0x" + Integer.toHexString(i13) + " offset=" + i12 + " stack=" + str;
            default:
                StringBuilder sbM8502s = AbstractC2834b.m8502s("animateOffsetWithDuration target=", " current=", " duration=", i14, i13);
                sbM8502s.append(i12);
                sbM8502s.append(" caller=");
                sbM8502s.append(str);
                return sbM8502s.toString();
        }
    }
}
