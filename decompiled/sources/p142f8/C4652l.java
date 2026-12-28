package p142f8;

import android.content.Context;
import android.graphics.Color;
import com.samsung.android.sdk.cover.ScoverState;
import j20.C6023z;
import j20.InterfaceC6018u;
import j20.InterfaceC6019v;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import nc.AbstractC7526f;
import nc.C7528h;
import nc.C7529i;
import nc.C7531k;
import nc.C7532l;
import nc.C7537q;
import nc.C7538r;
import nc.InterfaceC7525e;
import p048c8.C1579c;
import p128ev.InterfaceC4306a;
import p171g8.AbstractC5092b;
import p171g8.EnumC5091a;
import p188h8.AbstractC5363f;
import p390q9.InterfaceC8551b;
import p433rx.AbstractC9253d;
import p522w9.AbstractC11140k1;

/* JADX INFO: renamed from: f8.l */
/* JADX INFO: loaded from: classes.dex */
public final class C4652l implements InterfaceC4647g0, InterfaceC6018u, InterfaceC7525e, InterfaceC8551b, InterfaceC4306a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22830a;

    /* JADX INFO: renamed from: b */
    public int f22831b;

    public /* synthetic */ C4652l(int i11) {
        this.f22830a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    @Override // p142f8.InterfaceC4647g0
    /* JADX INFO: renamed from: a */
    public Object mo12093a(AbstractC5092b abstractC5092b, float f11) {
        int i11;
        int iArgb;
        float f12;
        int iArgb2;
        float f13;
        float f14;
        float fM12852e;
        ArrayList arrayList = new ArrayList();
        int i12 = 1;
        int i13 = 0;
        boolean z9 = abstractC5092b.mo12565y() == EnumC5091a.BEGIN_ARRAY;
        if (z9) {
            abstractC5092b.mo12555a();
        }
        while (abstractC5092b.mo12560l()) {
            arrayList.add(Float.valueOf((float) abstractC5092b.mo12562s()));
        }
        int i14 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f22831b = 2;
        }
        if (z9) {
            abstractC5092b.mo12557e();
        }
        if (this.f22831b == -1) {
            this.f22831b = arrayList.size() / 4;
        }
        int i15 = this.f22831b;
        float[] fArr = new float[i15];
        int[] iArr = new int[i15];
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            i11 = this.f22831b * 4;
            if (i16 >= i11) {
                break;
            }
            int i19 = i16 / 4;
            double dFloatValue = ((Float) arrayList.get(i16)).floatValue();
            int i21 = i13;
            int i22 = i16 % 4;
            if (i22 != 0) {
                if (i22 == i12) {
                    i17 = (int) (dFloatValue * 255.0d);
                } else if (i22 == 2) {
                    i18 = (int) (dFloatValue * 255.0d);
                } else if (i22 == 3) {
                    iArr[i19] = Color.argb(ScoverState.TYPE_NFC_SMART_COVER, i17, i18, (int) (dFloatValue * 255.0d));
                }
            } else if (i19 > 0) {
                float f15 = (float) dFloatValue;
                if (fArr[i19 - 1] >= f15) {
                    fArr[i19] = f15 + 0.01f;
                } else {
                    fArr[i19] = (float) dFloatValue;
                }
            } else {
                fArr[i19] = (float) dFloatValue;
            }
            i16++;
            i13 = i21;
            i12 = 1;
        }
        int i23 = i13;
        C1579c c1579c = new C1579c(iArr, fArr);
        if (arrayList.size() <= i11) {
            return c1579c;
        }
        int size = (arrayList.size() - i11) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i24 = i23;
        while (i11 < arrayList.size()) {
            if (i11 % 2 == 0) {
                fArr2[i24] = ((Float) arrayList.get(i11)).floatValue();
            } else {
                fArr3[i24] = ((Float) arrayList.get(i11)).floatValue();
                i24++;
            }
            i11++;
        }
        float[] fArrCopyOf = c1579c.f6453a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i25 = i23;
            int i26 = i25;
            int i27 = i26;
            int i28 = i27;
            while (i25 < length) {
                float f16 = i27 < fArrCopyOf.length ? fArrCopyOf[i27] : Float.NaN;
                float f17 = i28 < size ? fArr2[i28] : Float.NaN;
                if (Float.isNaN(f17) || f16 < f17) {
                    fArr4[i25] = f16;
                    i27++;
                } else if (Float.isNaN(f16) || f17 < f16) {
                    fArr4[i25] = f17;
                    i28++;
                } else {
                    fArr4[i25] = f16;
                    i27++;
                    i28++;
                    i26++;
                }
                i25++;
            }
            fArrCopyOf = i26 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i26);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i29 = i23;
        while (i29 < length2) {
            float f18 = fArrCopyOf[i29];
            int iBinarySearch = Arrays.binarySearch(fArr, f18);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f18);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f19 = fArr3[iBinarySearch2];
                if (i15 < i14 || f18 == fArr[i23]) {
                    iArgb = iArr[i23];
                } else {
                    int i31 = 1;
                    while (true) {
                        if (i31 >= i15) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f12 = fArr[i31];
                        if (f12 >= f18 || i31 == i15 - 1) {
                            break;
                        }
                        i31++;
                    }
                    if (i31 != i15 - 1 || f18 < f12) {
                        int i32 = i31 - 1;
                        float f21 = fArr[i32];
                        int iM20438c = AbstractC11140k1.m20438c((f18 - f21) / (f12 - f21), iArr[i32], iArr[i31]);
                        iArgb = Color.argb((int) (f19 * 255.0f), Color.red(iM20438c), Color.green(iM20438c), Color.blue(iM20438c));
                    } else {
                        iArgb = Color.argb((int) (f19 * 255.0f), Color.red(iArr[i31]), Color.green(iArr[i31]), Color.blue(iArr[i31]));
                    }
                }
                iArr2[i29] = iArgb;
            } else {
                int i33 = iArr[iBinarySearch];
                if (size < i14 || f18 <= fArr2[i23]) {
                    iArgb2 = Color.argb((int) (fArr3[i23] * 255.0f), Color.red(i33), Color.green(i33), Color.blue(i33));
                } else {
                    int i34 = 1;
                    while (true) {
                        if (i34 >= size) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f13 = fArr2[i34];
                        if (f13 >= f18) {
                            f14 = 255.0f;
                            break;
                        }
                        f14 = 255.0f;
                        if (i34 == size - 1) {
                            break;
                        }
                        i34++;
                    }
                    if (f13 <= f18) {
                        fM12852e = fArr3[i34];
                    } else {
                        int i35 = i34 - 1;
                        float f22 = fArr2[i35];
                        fM12852e = AbstractC5363f.m12852e(fArr3[i35], fArr3[i34], (f18 - f22) / (f13 - f22));
                    }
                    iArgb2 = Color.argb((int) (fM12852e * f14), Color.red(i33), Color.green(i33), Color.blue(i33));
                }
                iArr2[i29] = iArgb2;
            }
            i29++;
            i14 = 2;
        }
        return new C1579c(iArr2, fArrCopyOf);
    }

    /* JADX INFO: renamed from: b */
    public int m12096b() {
        switch (this.f22830a) {
            case 4:
                break;
            case 5:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return this.f22831b;
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: d */
    public void mo2247d(C7529i c7529i) {
        m12097f(c7529i);
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: e */
    public void mo2249e(C7537q c7537q) {
        m12097f(c7537q);
    }

    /* JADX INFO: renamed from: f */
    public void m12097f(AbstractC7526f abstractC7526f) {
        C7531k c7531k = abstractC7526f.f31429c;
        if (c7531k != null) {
            int iM16058c = c7531k.m16058c() + c7531k.f31435a;
            if (iM16058c > this.f22831b) {
                this.f22831b = iM16058c;
            }
        }
        C7532l c7532l = abstractC7526f.f31430d;
        int length = c7532l.f36185b.length;
        for (int i11 = 0; i11 < length; i11++) {
            C7531k c7531k2 = (C7531k) c7532l.m17672d(i11);
            int iM16058c2 = c7531k2.m16058c() + c7531k2.f31435a;
            if (iM16058c2 > this.f22831b) {
                this.f22831b = iM16058c2;
            }
        }
    }

    @Override // p128ev.InterfaceC4306a
    /* JADX INFO: renamed from: g */
    public Object mo11628g(Object obj, KProperty property) {
        AbstractC9253d thisRef = (AbstractC9253d) obj;
        AbstractC6405j.m14278f(thisRef, "thisRef");
        AbstractC6405j.m14278f(property, "property");
        return thisRef.f38177a.get(this.f22831b);
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: h */
    public void mo2254h(C7528h c7528h) {
        m12097f(c7528h);
    }

    @Override // p390q9.InterfaceC8551b
    /* JADX INFO: renamed from: i */
    public int mo12098i(Context context, String str, boolean z9) {
        return 0;
    }

    @Override // j20.InterfaceC6018u
    /* JADX INFO: renamed from: k */
    public InterfaceC6019v mo538k(InterfaceC6019v interfaceC6019v) {
        C6023z c6023z = interfaceC6019v instanceof C6023z ? (C6023z) interfaceC6019v : null;
        if (c6023z != null && c6023z.f26936b == this.f22831b) {
            c6023z.f26935a = 0;
            return c6023z;
        }
        C6023z c6023z2 = new C6023z();
        c6023z2.f26935a = 0;
        c6023z2.f26936b = this.f22831b;
        if (c6023z != null) {
            c6023z2.f26937c = c6023z.f26937c;
            c6023z2.f26938d = c6023z.f26938d;
            c6023z2.f26939e = c6023z.f26939e;
            c6023z2.f26940f = c6023z.f26940f;
        }
        return c6023z2;
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: l */
    public void mo2262l(C7538r c7538r) {
        m12097f(c7538r);
    }

    @Override // p390q9.InterfaceC8551b
    /* JADX INFO: renamed from: r */
    public int mo12099r(Context context, String str) {
        return this.f22831b;
    }

    public /* synthetic */ C4652l(int i11, int i12) {
        this.f22830a = i12;
        this.f22831b = i11;
    }
}
