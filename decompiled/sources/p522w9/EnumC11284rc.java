package p522w9;

/* JADX INFO: renamed from: w9.rc */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC11284rc implements InterfaceC11177m0 {
    TYPE_UNKNOWN(0),
    TYPE_CONTACT_INFO(1),
    TYPE_EMAIL(2),
    TYPE_ISBN(3),
    TYPE_PHONE(4),
    TYPE_PRODUCT(5),
    TYPE_SMS(6),
    TYPE_TEXT(7),
    TYPE_URL(8),
    TYPE_WIFI(9),
    TYPE_GEO(10),
    TYPE_CALENDAR_EVENT(11),
    TYPE_DRIVER_LICENSE(12);

    private final int zzo;

    EnumC11284rc(int i11) {
        this.zzo = i11;
    }

    @Override // p522w9.InterfaceC11177m0
    /* JADX INFO: renamed from: a */
    public final int mo20381a() {
        return this.zzo;
    }
}
