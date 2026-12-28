package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p210i4.AbstractC5629c;
import p210i4.AbstractC5638l;
import p210i4.InterfaceC5630d;

/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends AbstractC5629c {

    /* JADX INFO: renamed from: a */
    public final HashSet f1607a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f1608b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f1609c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public final void m884a(AbstractC5629c abstractC5629c) {
        if (this.f1607a.add(abstractC5629c.getClass())) {
            this.f1608b.add(abstractC5629c);
            Iterator it = abstractC5629c.collectDependencies().iterator();
            while (it.hasNext()) {
                m884a((AbstractC5629c) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m885b() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f1609c;
        boolean z9 = false;
        for (String str : copyOnWriteArrayList) {
            try {
                Class<?> cls = Class.forName(str);
                if (AbstractC5629c.class.isAssignableFrom(cls)) {
                    m884a((AbstractC5629c) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z9 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e2) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e2);
            } catch (InstantiationException e11) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e11);
            }
        }
        return z9;
    }

    @Override // p210i4.AbstractC5629c
    public final AbstractC5638l getDataBinder(InterfaceC5630d interfaceC5630d, View view, int i11) {
        Iterator it = this.f1608b.iterator();
        while (it.hasNext()) {
            AbstractC5638l dataBinder = ((AbstractC5629c) it.next()).getDataBinder((InterfaceC5630d) null, view, i11);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (m885b()) {
            return getDataBinder((InterfaceC5630d) null, view, i11);
        }
        return null;
    }

    @Override // p210i4.AbstractC5629c
    public final AbstractC5638l getDataBinder(InterfaceC5630d interfaceC5630d, View[] viewArr, int i11) {
        Iterator it = this.f1608b.iterator();
        while (it.hasNext()) {
            AbstractC5638l dataBinder = ((AbstractC5629c) it.next()).getDataBinder((InterfaceC5630d) null, viewArr, i11);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (m885b()) {
            return getDataBinder((InterfaceC5630d) null, viewArr, i11);
        }
        return null;
    }
}
