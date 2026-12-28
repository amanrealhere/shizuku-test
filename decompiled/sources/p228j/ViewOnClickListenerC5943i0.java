package p228j;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: j.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC5943i0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final View f26711a;

    /* JADX INFO: renamed from: b */
    public final String f26712b;

    /* JADX INFO: renamed from: c */
    public Method f26713c;

    /* JADX INFO: renamed from: d */
    public Context f26714d;

    public ViewOnClickListenerC5943i0(View view, String str) {
        this.f26711a = view;
        this.f26712b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f26713c != null) {
            break;
        }
        View view2 = this.f26711a;
        Context context = view2.getContext();
        while (true) {
            String str2 = this.f26712b;
            if (context == null) {
                int id2 = view2.getId();
                if (id2 == -1) {
                    str = "";
                } else {
                    str = " with id '" + view2.getContext().getResources().getResourceEntryName(id2) + "'";
                }
                StringBuilder sbM8501r = AbstractC2834b.m8501r("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                sbM8501r.append(view2.getClass());
                sbM8501r.append(str);
                throw new IllegalStateException(sbM8501r.toString());
            }
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                    this.f26713c = method;
                    this.f26714d = context;
                    break;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        try {
            this.f26713c.invoke(this.f26714d, view);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e2);
        } catch (InvocationTargetException e11) {
            throw new IllegalStateException("Could not execute method for android:onClick", e11);
        }
    }
}
