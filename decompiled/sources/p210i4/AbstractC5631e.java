package p210i4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;

/* JADX INFO: renamed from: i4.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5631e {

    /* JADX INFO: renamed from: a */
    public static final DataBinderMapperImpl f25691a = new DataBinderMapperImpl();

    /* JADX INFO: renamed from: a */
    public static AbstractC5638l m13148a(View view, int i11) {
        return f25691a.getDataBinder((InterfaceC5630d) null, view, i11);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC5638l m13149b(ViewGroup viewGroup, int i11, int i12) {
        int childCount = viewGroup.getChildCount();
        int i13 = childCount - i11;
        DataBinderMapperImpl dataBinderMapperImpl = f25691a;
        if (i13 == 1) {
            return dataBinderMapperImpl.getDataBinder((InterfaceC5630d) null, viewGroup.getChildAt(childCount - 1), i12);
        }
        View[] viewArr = new View[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            viewArr[i14] = viewGroup.getChildAt(i14 + i11);
        }
        return dataBinderMapperImpl.getDataBinder((InterfaceC5630d) null, viewArr, i12);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5638l m13150c(LayoutInflater layoutInflater, int i11, ViewGroup viewGroup, boolean z9) {
        boolean z11 = viewGroup != null && z9;
        return z11 ? m13149b(viewGroup, z11 ? viewGroup.getChildCount() : 0, i11) : f25691a.getDataBinder((InterfaceC5630d) null, layoutInflater.inflate(i11, viewGroup, z9), i11);
    }
}
