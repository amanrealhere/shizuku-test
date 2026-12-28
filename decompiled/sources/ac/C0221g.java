package ac;

/* JADX INFO: renamed from: ac.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0221g {

    /* JADX INFO: renamed from: a */
    public final Object f672a;

    /* JADX INFO: renamed from: b */
    public final Object f673b;

    /* JADX INFO: renamed from: c */
    public final Object f674c;

    public C0221g(Object obj, Object obj2, Object obj3) {
        this.f672a = obj;
        this.f673b = obj2;
        this.f674c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m525a() {
        StringBuilder sb2 = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f672a;
        sb2.append(obj);
        sb2.append("=");
        sb2.append(this.f673b);
        sb2.append(" and ");
        sb2.append(obj);
        sb2.append("=");
        sb2.append(this.f674c);
        return new IllegalArgumentException(sb2.toString());
    }
}
