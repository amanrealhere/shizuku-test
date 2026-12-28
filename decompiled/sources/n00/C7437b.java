package n00;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import b50.AbstractC1068h;
import c10.AbstractC1333b;
import c10.C1347f1;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5265x;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.WeakHashMap;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p306m8.C7238b;
import p491v.AbstractC10518e1;
import p491v.C10591t;
import p522w9.AbstractC11227oc;

/* JADX INFO: renamed from: n00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7437b implements InterfaceC5226a {

    /* JADX INFO: renamed from: a */
    public boolean f31125a;

    /* JADX INFO: renamed from: b */
    public boolean f31126b;

    /* JADX INFO: renamed from: c */
    public boolean f31127c;

    /* JADX INFO: renamed from: d */
    public Object f31128d;

    /* JADX INFO: renamed from: e */
    public Object f31129e;

    /* JADX INFO: renamed from: f */
    public Serializable f31130f;

    public /* synthetic */ C7437b(TextView textView) {
        this.f31129e = null;
        this.f31130f = null;
        this.f31125a = false;
        this.f31126b = false;
        this.f31128d = textView;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [byte[], java.io.Serializable] */
    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: a */
    public void mo3107a(boolean z9, InterfaceC5238g interfaceC5238g) {
        AbstractC1333b abstractC1333b;
        InterfaceC5226a interfaceC5226a = (InterfaceC5226a) this.f31129e;
        if (interfaceC5238g instanceof C1347f1) {
            C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
            this.f31128d = c1347f1.f5521a;
            abstractC1333b = (AbstractC1333b) c1347f1.f5522b;
        } else {
            abstractC1333b = (AbstractC1333b) interfaceC5238g;
            if (!abstractC1333b.f5474a && z9) {
                this.f31128d = AbstractC5254o.m12722b();
            }
        }
        interfaceC5226a.mo3107a(z9, interfaceC5238g);
        this.f31126b = abstractC1333b.f5474a;
        this.f31125a = z9;
        this.f31130f = new byte[interfaceC5226a.mo3112f()];
    }

    /* JADX INFO: renamed from: b */
    public void m15961b() {
        CompoundButton compoundButton = (CompoundButton) this.f31128d;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f31125a || this.f31126b) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f31125a) {
                    drawableMutate.setTintList((ColorStateList) this.f31129e);
                }
                if (this.f31126b) {
                    drawableMutate.setTintMode((PorterDuff.Mode) this.f31130f);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15962c() {
        C10591t c10591t = (C10591t) this.f31128d;
        Drawable checkMarkDrawable = c10591t.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f31125a || this.f31126b) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f31125a) {
                    drawableMutate.setTintList((ColorStateList) this.f31129e);
                }
                if (this.f31126b) {
                    drawableMutate.setTintMode((PorterDuff.Mode) this.f31130f);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c10591t.getDrawableState());
                }
                c10591t.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: d */
    public int mo3110d() {
        int iMo3110d = ((InterfaceC5226a) this.f31129e).mo3110d();
        return this.f31125a ? iMo3110d - 10 : iMo3110d;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: e */
    public byte[] mo3111e(int i11, int i12, byte[] bArr) {
        int i13;
        int i14;
        int length;
        InterfaceC5226a interfaceC5226a = (InterfaceC5226a) this.f31129e;
        if (this.f31125a) {
            if (i12 > mo3110d()) {
                throw new IllegalArgumentException("input data too large");
            }
            int iMo3110d = interfaceC5226a.mo3110d();
            byte[] bArr2 = new byte[iMo3110d];
            if (this.f31126b) {
                bArr2[0] = 1;
                for (int i15 = 1; i15 != (iMo3110d - i12) - 1; i15++) {
                    bArr2[i15] = -1;
                }
            } else {
                ((SecureRandom) this.f31128d).nextBytes(bArr2);
                bArr2[0] = 2;
                for (int i16 = 1; i16 != (iMo3110d - i12) - 1; i16++) {
                    while (bArr2[i16] == 0) {
                        bArr2[i16] = (byte) ((SecureRandom) this.f31128d).nextInt();
                    }
                }
            }
            int i17 = iMo3110d - i12;
            bArr2[i17 - 1] = 0;
            System.arraycopy(bArr, i11, bArr2, i17, i12);
            return interfaceC5226a.mo3111e(0, iMo3110d, bArr2);
        }
        int iMo3112f = interfaceC5226a.mo3112f();
        byte[] bArrMo3111e = interfaceC5226a.mo3111e(i11, i12, bArr);
        boolean z9 = this.f31127c & (bArrMo3111e.length != iMo3112f);
        byte[] bArr3 = bArrMo3111e.length < iMo3112f ? (byte[]) this.f31130f : bArrMo3111e;
        if (this.f31126b) {
            int i18 = -((bArr3[0] & ScoverState.TYPE_NFC_SMART_COVER) ^ 2);
            i13 = 0;
            int i19 = 0;
            for (int i21 = 1; i21 < bArr3.length; i21++) {
                int i22 = ((bArr3[i21] & ScoverState.TYPE_NFC_SMART_COVER) - 1) >> 31;
                i13 ^= ((~i19) & i21) & i22;
                i19 |= i22;
            }
            i14 = i18 | (i13 - 9);
            length = bArr3.length;
        } else {
            int i23 = -((bArr3[0] & ScoverState.TYPE_NFC_SMART_COVER) ^ 1);
            i13 = 0;
            int i24 = 0;
            for (int i25 = 1; i25 < bArr3.length; i25++) {
                int i26 = bArr3[i25] & ScoverState.TYPE_NFC_SMART_COVER;
                int i27 = (i26 - 1) >> 31;
                int i28 = ((i26 ^ ScoverState.TYPE_NFC_SMART_COVER) - 1) >> 31;
                i13 ^= ((~i24) & i25) & i27;
                i24 |= i27;
                i23 |= ~(i28 | i24);
            }
            i14 = i23 | (i13 - 9);
            length = bArr3.length;
        }
        int i29 = (i14 >> 31) | ((length - 1) - i13);
        try {
            if (i29 < 0) {
                throw new C5265x("block incorrect");
            }
            if (z9) {
                throw new C5265x("block incorrect size");
            }
            byte[] bArr4 = new byte[i29];
            System.arraycopy(bArr3, bArr3.length - i29, bArr4, 0, i29);
            Arrays.fill(bArrMo3111e, (byte) 0);
            byte[] bArr5 = (byte[]) this.f31130f;
            Arrays.fill(bArr5, 0, Math.max(0, bArr5.length - bArrMo3111e.length), (byte) 0);
            return bArr4;
        } catch (Throwable th2) {
            Arrays.fill(bArrMo3111e, (byte) 0);
            byte[] bArr6 = (byte[]) this.f31130f;
            Arrays.fill(bArr6, 0, Math.max(0, bArr6.length - bArrMo3111e.length), (byte) 0);
            throw th2;
        }
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: f */
    public int mo3112f() {
        int iMo3112f = ((InterfaceC5226a) this.f31129e).mo3112f();
        return this.f31125a ? iMo3112f : iMo3112f - 10;
    }

    /* JADX INFO: renamed from: g */
    public void m15963g(AttributeSet attributeSet, int i11) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f31128d;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC5200a.f24269m;
        C7238b c7238bM15540C = C7238b.m15540C(context, attributeSet, iArr, i11);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        Context context2 = compoundButton.getContext();
        TypedArray typedArray2 = (TypedArray) c7238bM15540C.f30698c;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(compoundButton, context2, iArr, attributeSet, typedArray2, i11, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(AbstractC11227oc.m20516a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(AbstractC11227oc.m20516a(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(AbstractC11227oc.m20516a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(c7238bM15540C.m15565r(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(AbstractC10518e1.m19806b(typedArray.getInt(3, -1), null));
            }
        } finally {
            c7238bM15540C.m15545F();
        }
    }

    public C7437b(InterfaceC5226a interfaceC5226a) {
        this.f31129e = interfaceC5226a;
        this.f31127c = AbstractC1068h.m2670d("org.bouncycastle.pkcs1.not_strict", true) ? false : !AbstractC1068h.m2670d("org.bouncycastle.pkcs1.strict", false);
    }
}
