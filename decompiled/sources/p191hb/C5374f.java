package p191hb;

import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.view.View;
import ca.C1615m;
import ca.InterfaceC1609g;
import com.google.protobuf.InterfaceC2000u6;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p083d4.C3859a0;
import p263kd.C6359a;
import p283ld.C6729b;
import p313n2.C7460b;
import p336o4.C7813t;
import p386q4.C8507b;
import p511vw.InterfaceC10841r;
import p525wd.C11442b;
import p525wd.C11443c;
import p535wy.AbstractC11571b;
import p577y8.InterfaceC12294a;
import p578y9.C12725xg;
import p578y9.InterfaceC12455ig;
import p606z6.InterfaceC13052o;
import sc.C9450q;
import sc.InterfaceC9435b;

/* JADX INFO: renamed from: hb.f */
/* JADX INFO: loaded from: classes.dex */
public class C5374f implements InterfaceC3467k0, InterfaceC9435b, InterfaceC2000u6, InterfaceC13052o, InterfaceC10841r, InterfaceC1609g, InterfaceC12455ig, InterfaceC12294a {

    /* JADX INFO: renamed from: b */
    public static C5374f f24901b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24902a;

    public /* synthetic */ C5374f(int i11) {
        this.f24902a = i11;
    }

    /* JADX INFO: renamed from: c */
    public static final String m12870c(byte[] bArr, byte[][] bArr2, int i11) {
        int i12;
        boolean z9;
        int i13;
        int i14;
        byte[] bArr3 = PublicSuffixDatabase.f32782e;
        int length = bArr.length;
        int i15 = 0;
        while (i15 < length) {
            int i16 = (i15 + length) / 2;
            while (i16 > -1 && bArr[i16] != 10) {
                i16--;
            }
            int i17 = i16 + 1;
            int i18 = 1;
            while (true) {
                i12 = i17 + i18;
                if (bArr[i12] == 10) {
                    break;
                }
                i18++;
            }
            int i19 = i12 - i17;
            int i21 = i11;
            boolean z11 = false;
            int i22 = 0;
            int i23 = 0;
            while (true) {
                if (z11) {
                    i13 = 46;
                    z9 = false;
                } else {
                    byte b9 = bArr2[i21][i22];
                    byte[] bArr4 = AbstractC11571b.f44690a;
                    int i24 = b9 & 255;
                    z9 = z11;
                    i13 = i24;
                }
                byte b11 = bArr[i17 + i23];
                byte[] bArr5 = AbstractC11571b.f44690a;
                i14 = i13 - (b11 & 255);
                if (i14 != 0) {
                    break;
                }
                i23++;
                i22++;
                if (i23 == i19) {
                    break;
                }
                if (bArr2[i21].length != i22) {
                    z11 = z9;
                } else {
                    if (i21 == bArr2.length - 1) {
                        break;
                    }
                    i21++;
                    i22 = -1;
                    z11 = true;
                }
            }
            if (i14 >= 0) {
                if (i14 <= 0) {
                    int i25 = i19 - i23;
                    int length2 = bArr2[i21].length - i22;
                    int length3 = bArr2.length;
                    for (int i26 = i21 + 1; i26 < length3; i26++) {
                        length2 += bArr2[i26].length;
                    }
                    if (length2 >= i25) {
                        if (length2 <= i25) {
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            AbstractC6405j.m14277e(UTF_8, "UTF_8");
                            return new String(bArr, i17, i19, UTF_8);
                        }
                    }
                }
                i15 = i12 + 1;
            }
            length = i16;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m12871d(C8507b c8507b, Editable editable, int i11, int i12, boolean z9) {
        int iMin;
        if (editable != null && i11 >= 0 && i12 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z9) {
                    int iMax = Math.max(i11, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z11 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z11) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z11) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z11 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i12, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z12 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z12) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z12) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z12 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i11, 0);
                    iMin = Math.min(selectionEnd + i12, editable.length());
                }
                C7813t[] c7813tArr = (C7813t[]) editable.getSpans(selectionStart, iMin, C7813t.class);
                if (c7813tArr != null && c7813tArr.length > 0) {
                    for (C7813t c7813t : c7813tArr) {
                        int spanStart = editable.getSpanStart(c7813t);
                        int spanEnd = editable.getSpanEnd(c7813t);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    c8507b.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    c8507b.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p577y8.InterfaceC12294a
    /* JADX INFO: renamed from: a */
    public long mo12872a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // ca.InterfaceC1609g
    /* JADX INFO: renamed from: b */
    public C1615m mo33b(Object obj) {
        C1615m c1615m = new C1615m();
        c1615m.m3463h((List) obj);
        return c1615m;
    }

    @Override // p578y9.InterfaceC12455ig
    /* JADX INFO: renamed from: m */
    public Object mo11426m(Object obj) {
        switch (this.f24902a) {
            case 20:
                C12725xg c12725xg = (C12725xg) obj;
                return new C11443c(c12725xg.f47156a, c12725xg.f47157b, c12725xg.f47158c, "");
            default:
                return ((C11442b) obj).m10007e();
        }
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        return new C6729b(c9450q.mo18596b(C6359a.class));
    }

    public C5374f(View view) {
        this.f24902a = 4;
        new C3859a0(view).f20423b = view;
    }

    public C5374f() {
        this.f24902a = 13;
        new C7460b(0);
    }
}
