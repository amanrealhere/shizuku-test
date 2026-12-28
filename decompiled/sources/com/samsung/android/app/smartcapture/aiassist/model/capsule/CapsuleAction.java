package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v39 com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction[], still in use, count: 1, list:
  (r0v39 com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction[]) from 0x025d: INVOKE (r0v39 com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b,\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/CapsuleAction;", "", "", "loggingDetail", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "COPY", "SHARE", "SAVE", "MORE", "EDIT", "PIN", "CALL", "MESSAGE", "CONTACTS", "EMAIL", "WEBSITE", "ADD_EVENT", "MAP", "CONVERT", "TRANSFER", "ADD_TO_SAMSUNG_WALLET", "QR_CODE", "CREATIVE_STUDIO", "TRANSLATE", "SAVE_AS_STICKER", "GENERATIVE_EDIT", "WRITING_ASSIST", "SET_AS_WALLPAPER", "CREATE_GIF", "ADD_TO_SAMSUNG_WALLET_COUPONS", "ADD_TO_SAMSUNG_WALLET_BOARDING_PASS", "ADD_TO_SAMSUNG_WALLET_MEMBERSHIP", "ADD_REMINDER", "EXTRACT_TEXT_ON", "EXTRACT_TEXT_OFF", "MUSIC", "EXTERNAL_SEARCH", "INSTAGRAM", "TABLE", "ASK_BIXBY", "ADD_TO_NOTE", "DRAWING_ASSIST", "SKETCH_TO_IMAGE", "SEARCH", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleAction {
    COPY("Copy"),
    SHARE("Share"),
    SAVE("Save"),
    MORE("More"),
    EDIT("Edit"),
    PIN("Pin"),
    CALL("Call"),
    MESSAGE("Message"),
    CONTACTS("Contacts"),
    EMAIL("Email"),
    WEBSITE("Website"),
    ADD_EVENT("Add event"),
    MAP("Map"),
    CONVERT("Convert"),
    TRANSFER("Transfer"),
    ADD_TO_SAMSUNG_WALLET("Add to Samsung Wallet"),
    QR_CODE("QR code"),
    CREATIVE_STUDIO("Creative Studio"),
    TRANSLATE("Translate"),
    SAVE_AS_STICKER("Save as sticker"),
    GENERATIVE_EDIT("Photo assist"),
    WRITING_ASSIST("Writing assist"),
    SET_AS_WALLPAPER("Set as wallpaper"),
    CREATE_GIF("Create GIF"),
    ADD_TO_SAMSUNG_WALLET_COUPONS("Add to Samsung Wallet(Coupons)"),
    ADD_TO_SAMSUNG_WALLET_BOARDING_PASS("Add to Samsung Wallet(Boarding pass)"),
    ADD_TO_SAMSUNG_WALLET_MEMBERSHIP("Add to Samsung Wallet(Membership)"),
    ADD_REMINDER("Add to reminder"),
    EXTRACT_TEXT_ON("Extract text On"),
    EXTRACT_TEXT_OFF("Extract text Off"),
    MUSIC("Play music"),
    EXTERNAL_SEARCH("Google search"),
    INSTAGRAM("Instagram"),
    TABLE("Table"),
    ASK_BIXBY("Ask Bixby"),
    ADD_TO_NOTE(""),
    DRAWING_ASSIST(""),
    SKETCH_TO_IMAGE(""),
    SEARCH("");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String loggingDetail;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(capsuleActionArr);
    }

    public CapsuleAction(String str) {
        super(str, i);
        this.loggingDetail = str;
    }

    public static CapsuleAction valueOf(String str) {
        return (CapsuleAction) Enum.valueOf(CapsuleAction.class, str);
    }

    public static CapsuleAction[] values() {
        return (CapsuleAction[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLoggingDetail() {
        return this.loggingDetail;
    }
}
