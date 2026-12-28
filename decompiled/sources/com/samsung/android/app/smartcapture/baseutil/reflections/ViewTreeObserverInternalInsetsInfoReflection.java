package com.samsung.android.app.smartcapture.baseutil.reflections;

import android.graphics.Rect;
import android.graphics.Region;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class ViewTreeObserverInternalInsetsInfoReflection extends AbstractBaseReflection {

    /* JADX INFO: renamed from: e */
    public int f13344e;

    @Override // com.samsung.android.app.smartcapture.baseutil.reflections.AbstractBaseReflection
    /* JADX INFO: renamed from: b */
    public final String mo6567b() {
        return "android.view.ViewTreeObserver$InternalInsetsInfo";
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.reflections.AbstractBaseReflection
    /* JADX INFO: renamed from: g */
    public final void mo6571g() {
        Class cls = this.f13328a;
        Object obj = null;
        if (cls != null) {
            try {
                try {
                    Field declaredField = cls.getDeclaredField("TOUCHABLE_INSETS_REGION");
                    declaredField.setAccessible(true);
                    obj = declaredField.get(null);
                } catch (IllegalAccessException e2) {
                    Log.m6502b("AbstractBaseReflection", "android.view.ViewTreeObserver$InternalInsetsInfo IllegalAccessException encountered get TOUCHABLE_INSETS_REGION" + e2);
                } catch (NoSuchFieldException e11) {
                    Log.m6502b("AbstractBaseReflection", "android.view.ViewTreeObserver$InternalInsetsInfo No field " + e11);
                }
            } catch (IllegalAccessException e12) {
                Log.m6502b("AbstractBaseReflection", "android.view.ViewTreeObserver$InternalInsetsInfo IllegalAccessException encountered get TOUCHABLE_INSETS_REGION" + e12);
            } catch (NoSuchFieldException unused) {
                obj = this.f13328a.getField("TOUCHABLE_INSETS_REGION").get(null);
            }
        } else {
            Log.m6501a("android.view.ViewTreeObserver$InternalInsetsInfo", "Cannot get static value : TOUCHABLE_INSETS_REGION");
        }
        this.f13344e = obj == null ? -1 : ((Integer) obj).intValue();
    }

    /* JADX INFO: renamed from: h */
    public final void m6597h(Object obj) {
        Rect rect = (Rect) m6568d(obj, "contentInsets");
        if (rect != null) {
            rect.setEmpty();
        }
    }

    /* JADX INFO: renamed from: i */
    public final Region m6598i(Object obj) {
        Object objM6568d = m6568d(obj, "touchableRegion");
        if (objM6568d == null) {
            return null;
        }
        return (Region) objM6568d;
    }

    /* JADX INFO: renamed from: j */
    public final void m6599j(Object obj, int i11) {
        m6570f(obj, "setTouchableInsets", new Class[]{Integer.TYPE}, Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: k */
    public final void m6600k(Object obj) {
        Rect rect = (Rect) m6568d(obj, "visibleInsets");
        if (rect != null) {
            rect.setEmpty();
        }
    }
}
