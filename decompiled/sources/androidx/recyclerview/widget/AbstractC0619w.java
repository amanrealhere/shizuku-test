package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.w */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0619w {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f3075a;

    static {
        int[] iArr = new int[RecyclerView.Adapter.StateRestorationPolicy.values().length];
        f3075a = iArr;
        try {
            iArr[RecyclerView.Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f3075a[RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
