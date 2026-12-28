package p276l3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p209i3.AbstractC5624a;
import p545x9.AbstractC11660a6;

/* JADX INFO: renamed from: l3.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6551c {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f28687a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m14610a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m14611b(resources, xmlResourceParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r36v0, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /* JADX INFO: renamed from: b */
    public static ColorStateList m14611b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        float f11;
        int iM14602e;
        resources = resources;
        attributeSet = attributeSet;
        theme = theme;
        String name = xmlPullParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r5 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr = new int[20];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == r5 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                int[] iArr2 = AbstractC5624a.f25681a;
                ?? ObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr2) : theme.obtainStyledAttributes(attributeSet, iArr2, i11, i11);
                int resourceId = ObtainAttributes.getResourceId(i11, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f28687a;
                    TypedValue typedValue = (TypedValue) threadLocal.get();
                    if (typedValue == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    }
                    resources.getValue(resourceId, typedValue, r5);
                    int i13 = typedValue.type;
                    if (i13 < 28 || i13 > 31) {
                        try {
                            color = m14610a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                        } catch (Exception unused) {
                            color = ObtainAttributes.getColor(i11, -65281);
                        }
                    } else {
                        color = ObtainAttributes.getColor(i11, -65281);
                    }
                } else {
                    color = ObtainAttributes.getColor(i11, -65281);
                }
                if (ObtainAttributes.hasValue(r5)) {
                    f11 = ObtainAttributes.getFloat(r5, 1.0f);
                } else {
                    f11 = ObtainAttributes.hasValue(3) ? ObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                }
                ?? r16 = r5;
                float f12 = ObtainAttributes.hasValue(2) ? ObtainAttributes.getFloat(2, -1.0f) : ObtainAttributes.getFloat(4, -1.0f);
                ObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i14 = i11;
                int i15 = i14;
                while (i14 < attributeCount) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i14);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                        int i16 = i15 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i14, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr3[i15] = attributeNameResource;
                        i15 = i16;
                    }
                    i14++;
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr3, i15);
                float f13 = 100.0f;
                boolean z9 = (f12 < 0.0f || f12 > 100.0f) ? false : r16 == true ? 1 : 0;
                if (f11 != 1.0f || z9) {
                    int iM20947b = AbstractC11660a6.m20947b((int) ((Color.alpha(color) * f11) + 0.5f), 0, ScoverState.TYPE_NFC_SMART_COVER);
                    if (z9) {
                        C6549a c6549aM14596a = C6549a.m14596a(color);
                        float f14 = c6549aM14596a.f28677a;
                        float f15 = c6549aM14596a.f28678b;
                        C6560l c6560l = C6560l.f28708k;
                        if (f15 >= 1.0d && Math.round(f12) > 0.0d && Math.round(f12) < 100.0d) {
                            float fMin = f14 < 0.0f ? 0.0f : Math.min(360.0f, f14);
                            float f16 = 0.0f;
                            float f17 = f15;
                            boolean z11 = r16 == true ? 1 : 0;
                            C6549a c6549a = null;
                            while (true) {
                                if (Math.abs(f16 - f15) < 0.4f) {
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    depth2 = depth2;
                                    if (c6549a != null) {
                                        iM14602e = c6549a.m14598c(c6560l);
                                        break;
                                    }
                                    iM14602e = AbstractC6550b.m14602e(f12);
                                    break;
                                }
                                float f18 = 1000.0f;
                                float f19 = f13;
                                float f21 = 0.0f;
                                float f22 = 1000.0f;
                                C6549a c6549a2 = null;
                                while (true) {
                                    if (Math.abs(f21 - f19) <= 0.01f) {
                                        iArrTrimStateSet = iArrTrimStateSet;
                                        depth2 = depth2;
                                        f13 = f13;
                                        break;
                                    }
                                    f13 = f13;
                                    float f23 = ((f19 - f21) / 2.0f) + f21;
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    int iM14598c = C6549a.m14597b(f23, f17, fMin).m14598c(C6560l.f28708k);
                                    float fM14603f = AbstractC6550b.m14603f(Color.red(iM14598c));
                                    float fM14603f2 = AbstractC6550b.m14603f(Color.green(iM14598c));
                                    float fM14603f3 = AbstractC6550b.m14603f(Color.blue(iM14598c));
                                    float[] fArr = AbstractC6550b.f28686d[r16 == true ? 1 : 0];
                                    float f24 = ((fM14603f3 * fArr[2]) + ((fM14603f2 * fArr[r16 == true ? 1 : 0]) + (fM14603f * fArr[0]))) / f13;
                                    float fCbrt = f24 <= 0.008856452f ? f24 * 903.2963f : (((float) Math.cbrt(f24)) * 116.0f) - 16.0f;
                                    float fAbs = Math.abs(f12 - fCbrt);
                                    if (fAbs < 0.2f) {
                                        C6549a c6549aM14596a2 = C6549a.m14596a(iM14598c);
                                        C6549a c6549aM14597b = C6549a.m14597b(c6549aM14596a2.f28679c, c6549aM14596a2.f28678b, fMin);
                                        float f25 = c6549aM14596a2.f28680d - c6549aM14597b.f28680d;
                                        float f26 = c6549aM14596a2.f28681e - c6549aM14597b.f28681e;
                                        float f27 = c6549aM14596a2.f28682f - c6549aM14597b.f28682f;
                                        depth2 = depth2;
                                        float fPow = (float) (Math.pow(Math.sqrt((f27 * f27) + (f26 * f26) + (f25 * f25)), 0.63d) * 1.41d);
                                        if (fPow <= 1.0f) {
                                            f22 = fPow;
                                            f18 = fAbs;
                                            c6549a2 = c6549aM14596a2;
                                        }
                                    } else {
                                        depth2 = depth2;
                                    }
                                    if (f18 == 0.0f && f22 == 0.0f) {
                                        break;
                                    }
                                    if (fCbrt < f12) {
                                        f21 = f23;
                                    } else {
                                        f19 = f23;
                                    }
                                    f13 = f13;
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    depth2 = depth2;
                                }
                                C6549a c6549a3 = c6549a2;
                                if (!z11) {
                                    if (c6549a3 == null) {
                                        f15 = f17;
                                    } else {
                                        c6549a = c6549a3;
                                        f16 = f17;
                                    }
                                    f17 = ((f15 - f16) / 2.0f) + f16;
                                } else {
                                    if (c6549a3 != null) {
                                        iM14602e = c6549a3.m14598c(c6560l);
                                        break;
                                    }
                                    f17 = ((f15 - f16) / 2.0f) + f16;
                                    z11 = false;
                                }
                            }
                        } else {
                            iArrTrimStateSet = iArrTrimStateSet;
                            depth2 = depth2;
                            iM14602e = AbstractC6550b.m14602e(f12);
                        }
                        color = iM14602e;
                    } else {
                        iArrTrimStateSet = iArrTrimStateSet;
                        depth2 = depth2;
                    }
                    color = (16777215 & color) | (iM20947b << 24);
                } else {
                    iArrTrimStateSet = iArrTrimStateSet;
                    depth2 = depth2;
                }
                int i17 = i12 + 1;
                if (i17 > iArr.length) {
                    int[] iArr4 = new int[i12 <= 4 ? 8 : i12 * 2];
                    System.arraycopy(iArr, 0, iArr4, 0, i12);
                    iArr = iArr4;
                }
                iArr[i12] = color;
                if (i17 > objArr.length) {
                    Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i12 > 4 ? i12 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr2, 0, i12);
                    objArr = objArr2;
                }
                objArr[i12] = iArrTrimStateSet;
                objArr = (int[][]) objArr;
                i12 = i17;
                r5 = r16 == true ? 1 : 0;
                depth2 = depth2;
                i11 = 0;
            } else {
                int i18 = depth2;
                r5 = r5 == true ? 1 : 0;
                depth2 = i18;
                i11 = 0;
            }
        }
        int[] iArr5 = new int[i12];
        int[][] iArr6 = new int[i12][];
        System.arraycopy(iArr, 0, iArr5, 0, i12);
        System.arraycopy(objArr, 0, iArr6, 0, i12);
        return new ColorStateList(iArr6, iArr5);
    }
}
