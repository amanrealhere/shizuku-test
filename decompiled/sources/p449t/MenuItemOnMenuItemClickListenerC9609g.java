package p449t;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: t.g */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemOnMenuItemClickListenerC9609g implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: c */
    public static final Class[] f39688c = {MenuItem.class};

    /* JADX INFO: renamed from: a */
    public Object f39689a;

    /* JADX INFO: renamed from: b */
    public Method f39690b;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Object obj = this.f39689a;
        Method method = this.f39690b;
        try {
            if (method.getReturnType() == Boolean.TYPE) {
                return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
            }
            method.invoke(obj, menuItem);
            return true;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
