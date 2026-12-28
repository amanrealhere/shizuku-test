package p191hb;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import com.samsung.android.app.smartcapture.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p089da.AbstractC3985a;
import p403qr.C8626f1;

/* JADX INFO: renamed from: hb.x */
/* JADX INFO: loaded from: classes.dex */
public final class C5392x {

    /* JADX INFO: renamed from: a */
    public final int f25009a;

    /* JADX INFO: renamed from: b */
    public final C5381m f25010b;

    /* JADX INFO: renamed from: c */
    public final int[][] f25011c;

    /* JADX INFO: renamed from: d */
    public final C5381m[] f25012d;

    public C5392x(C8626f1 c8626f1) {
        this.f25009a = c8626f1.f36353a;
        this.f25010b = (C5381m) c8626f1.f36354b;
        this.f25011c = (int[][]) c8626f1.f36355c;
        this.f25012d = (C5381m[]) c8626f1.f36356d;
    }

    /* JADX INFO: renamed from: a */
    public static void m12911a(C8626f1 c8626f1, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = AbstractC3985a.f20731p;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                C5381m c5381mM12889a = C5381m.m12893a(context, typedArrayObtainAttributes.getResourceId(0, 0), typedArrayObtainAttributes.getResourceId(1, 0), new C5369a(0)).m12889a();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i11 = 0;
                for (int i12 = 0; i12 < attributeCount; i12++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i12);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i13 = i11 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i12, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i11] = attributeNameResource;
                        i11 = i13;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i11);
                int i14 = c8626f1.f36353a;
                if (i14 == 0 || iArrTrimStateSet.length == 0) {
                    c8626f1.f36354b = c5381mM12889a;
                }
                int[][] iArr3 = (int[][]) c8626f1.f36355c;
                if (i14 >= iArr3.length) {
                    int i15 = i14 + 10;
                    int[][] iArr4 = new int[i15][];
                    System.arraycopy(iArr3, 0, iArr4, 0, i14);
                    c8626f1.f36355c = iArr4;
                    C5381m[] c5381mArr = new C5381m[i15];
                    System.arraycopy((C5381m[]) c8626f1.f36356d, 0, c5381mArr, 0, i14);
                    c8626f1.f36356d = c5381mArr;
                }
                int[][] iArr5 = (int[][]) c8626f1.f36355c;
                int i16 = c8626f1.f36353a;
                iArr5[i16] = iArrTrimStateSet;
                ((C5381m[]) c8626f1.f36356d)[i16] = c5381mM12889a;
                c8626f1.f36353a = i16 + 1;
            }
        }
    }
}
