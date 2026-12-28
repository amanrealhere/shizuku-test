package p276l3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p261kb.RunnableC6343c;
import p301m3.AbstractC7144g;

/* JADX INFO: renamed from: l3.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6559k {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f28705a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f28706b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    public static final Object f28707c = new Object();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m14612a(Resources resources, int i11, Resources.Theme theme) {
        ColorStateList colorStateListM14610a;
        ColorStateList colorStateList;
        C6557i c6557i;
        C6558j c6558j = new C6558j(resources, theme);
        synchronized (f28707c) {
            try {
                SparseArray sparseArray = (SparseArray) f28706b.get(c6558j);
                colorStateListM14610a = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (c6557i = (C6557i) sparseArray.get(i11)) == null) {
                    colorStateList = null;
                } else {
                    if (c6557i.f28701b.equals(resources.getConfiguration())) {
                        if (theme != null || c6557i.f28702c != 0) {
                            if (theme == null || c6557i.f28702c != theme.hashCode()) {
                            }
                        }
                        colorStateList = c6557i.f28700a;
                    }
                    sparseArray.remove(i11);
                    colorStateList = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = f28705a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i11, typedValue, true);
        int i12 = typedValue.type;
        if (i12 < 28 || i12 > 31) {
            try {
                colorStateListM14610a = AbstractC6551c.m14610a(resources, resources.getXml(i11), theme);
            } catch (Exception e2) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListM14610a == null) {
            return resources.getColorStateList(i11, theme);
        }
        synchronized (f28707c) {
            try {
                WeakHashMap weakHashMap = f28706b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(c6558j);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(c6558j, sparseArray2);
                }
                sparseArray2.append(i11, new C6557i(colorStateListM14610a, c6558j.f28703a.getConfiguration(), theme));
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return colorStateListM14610a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX INFO: renamed from: b */
    public static Typeface m14613b(Context context, int i11, TypedValue typedValue, int i12, AbstractC6550b abstractC6550b, boolean z9, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i11, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i11) + "\" (" + Integer.toHexString(i11) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceM15483b = null;
        if (string.startsWith("res/")) {
            Typeface typeface = (Typeface) AbstractC7144g.f30408b.m17290h(AbstractC7144g.m15485d(resources, i11, string, typedValue.assetCookie, i12));
            if (typeface != null) {
                if (abstractC6550b != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC6343c(3, abstractC6550b, typeface));
                }
                typefaceM15483b = typeface;
            } else if (!z11) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        InterfaceC6552d interfaceC6552dM14605j = AbstractC6550b.m14605j(resources.getXml(i11), resources);
                        if (interfaceC6552dM14605j == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (abstractC6550b != null) {
                                abstractC6550b.m14609a(-3);
                            }
                        } else {
                            typefaceM15483b = AbstractC7144g.m15483b(context, interfaceC6552dM14605j, resources, i11, string, typedValue.assetCookie, i12, abstractC6550b, z9);
                        }
                    } else {
                        Typeface typefaceM15484c = AbstractC7144g.m15484c(resources, i11, string, typedValue.assetCookie, i12);
                        if (abstractC6550b != null) {
                            if (typefaceM15484c != null) {
                                new Handler(Looper.getMainLooper()).post(new RunnableC6343c(3, abstractC6550b, typefaceM15484c));
                            } else {
                                abstractC6550b.m14609a(-3);
                            }
                        }
                        typefaceM15483b = typefaceM15484c;
                    }
                } catch (IOException e2) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e2);
                    if (abstractC6550b != null) {
                        abstractC6550b.m14609a(-3);
                    }
                } catch (XmlPullParserException e11) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e11);
                    if (abstractC6550b != null) {
                        abstractC6550b.m14609a(-3);
                    }
                }
            }
        } else if (abstractC6550b != null) {
            abstractC6550b.m14609a(-3);
        }
        if (typefaceM15483b != null || abstractC6550b != null || z11) {
            return typefaceM15483b;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i11) + " could not be retrieved.");
    }
}
