package p137f3;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;

/* JADX INFO: renamed from: f3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4538d {

    /* JADX INFO: renamed from: a */
    public boolean f22205a = false;

    /* JADX INFO: renamed from: b */
    public EnumC4537c f22206b;

    /* JADX INFO: renamed from: c */
    public int f22207c;

    /* JADX INFO: renamed from: d */
    public float f22208d;

    /* JADX INFO: renamed from: e */
    public String f22209e;

    /* JADX INFO: renamed from: f */
    public boolean f22210f;

    /* JADX INFO: renamed from: g */
    public int f22211g;

    public C4538d(C4538d c4538d, Object obj) {
        c4538d.getClass();
        this.f22206b = c4538d.f22206b;
        m11964b(obj);
    }

    /* JADX INFO: renamed from: a */
    public static void m11963a(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        EnumC4537c enumC4537c;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC4555u.f22428d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        EnumC4537c enumC4537c2 = null;
        boolean z9 = false;
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z9 = true;
            } else if (index == 1) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                enumC4537c2 = EnumC4537c.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    enumC4537c = EnumC4537c.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 2) {
                    enumC4537c = EnumC4537c.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 7) {
                    enumC4537c = EnumC4537c.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    enumC4537c = EnumC4537c.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    enumC4537c = EnumC4537c.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == 6) {
                    enumC4537c = EnumC4537c.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == 9) {
                    enumC4537c = EnumC4537c.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 8) {
                    enumC4537c = EnumC4537c.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                enumC4537c2 = enumC4537c;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            C4538d c4538d = new C4538d();
            c4538d.f22206b = enumC4537c2;
            c4538d.f22205a = z9;
            c4538d.m11964b(objValueOf2);
            map.put(string, c4538d);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final void m11964b(Object obj) {
        switch (AbstractC4536b.f22204a[this.f22206b.ordinal()]) {
            case 1:
            case 6:
                this.f22207c = ((Integer) obj).intValue();
                break;
            case 2:
                this.f22210f = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f22209e = (String) obj;
                break;
            case 4:
            case 5:
                this.f22211g = ((Integer) obj).intValue();
                break;
            case 7:
                this.f22208d = ((Float) obj).floatValue();
                break;
            case 8:
                this.f22208d = ((Float) obj).floatValue();
                break;
        }
    }
}
