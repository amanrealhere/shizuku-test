package com.samsung.android.app.sdk.deepsky.screenai;

import androidx.fragment.app.C0436e0;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.screenai.model.NormalizeCategory;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.BoardingPassNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.CouponNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.EventNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.FoodNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.JsonNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.MediaNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.MembershipNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.PlaceNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.ReservationNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.ShoppingNormalizer;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.TransportNormalizer;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p610zc.C13107k;
import p610zc.C13108l;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;
import p610zc.EnumC13122z;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/ScreenAiNormalizer;", "", "<init>", "()V", "", "answer", "", "Lzc/q;", "toJsonObjectList", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/screenai/model/NormalizeCategory;", "normalizeCategory", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/JsonNormalizer;", "createNormalizer", "(Lcom/samsung/android/app/sdk/deepsky/screenai/model/NormalizeCategory;)Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/JsonNormalizer;", "Ljava/time/LocalDateTime;", "nowDateTime", "normalize", "(Lcom/samsung/android/app/sdk/deepsky/screenai/model/NormalizeCategory;Ljava/lang/String;Ljava/time/LocalDateTime;)Lzc/q;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ScreenAiNormalizer {
    public static final ScreenAiNormalizer INSTANCE = new ScreenAiNormalizer();

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NormalizeCategory.values().length];
            try {
                iArr[NormalizeCategory.BOARDING_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NormalizeCategory.COUPON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NormalizeCategory.MEMBERSHIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NormalizeCategory.EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NormalizeCategory.FOOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NormalizeCategory.MEDIA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NormalizeCategory.PLACE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NormalizeCategory.RESERVATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NormalizeCategory.SHOPPING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NormalizeCategory.TRANSPORT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ScreenAiNormalizer() {
    }

    private final JsonNormalizer createNormalizer(NormalizeCategory normalizeCategory) {
        switch (WhenMappings.$EnumSwitchMapping$0[normalizeCategory.ordinal()]) {
            case 1:
                return new BoardingPassNormalizer();
            case 2:
                return new CouponNormalizer();
            case 3:
                return new MembershipNormalizer();
            case 4:
                return new EventNormalizer();
            case 5:
                return new FoodNormalizer();
            case 6:
                return new MediaNormalizer();
            case 7:
                return new PlaceNormalizer();
            case 8:
                return new ReservationNormalizer();
            case 9:
                return new ShoppingNormalizer();
            case 10:
                return new TransportNormalizer();
            default:
                throw new C0436e0(7);
        }
    }

    public static /* synthetic */ C13113q normalize$default(ScreenAiNormalizer screenAiNormalizer, NormalizeCategory normalizeCategory, String str, LocalDateTime localDateTime, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            localDateTime = LocalDateTime.now();
        }
        return screenAiNormalizer.normalize(normalizeCategory, str, localDateTime);
    }

    private final List<C13113q> toJsonObjectList(String answer) {
        C13108l c13108l = new C13108l();
        EnumC13122z enumC13122z = EnumC13122z.LENIENT;
        Objects.requireNonNull(enumC13122z);
        c13108l.f48311l = enumC13122z;
        C13107k c13107k = new C13107k(c13108l);
        String string = AbstractC12165o.m21669X(AbstractC12172v.m21691l(AbstractC12172v.m21691l(answer, "```json", "", false), "```", "", false)).toString();
        C13109m c13109m = new C13109m();
        try {
            c13109m.f48316a.addAll(((JsonElement) c13107k.m22571d(string, JsonElement.class)).m3824m().f48316a);
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
        try {
            c13109m.m22584v(((JsonElement) c13107k.m22571d(string, JsonElement.class)).m3825q());
        } catch (Throwable th3) {
            AbstractC11267qe.m20541a(th3);
        }
        ArrayList arrayListM15718F = AbstractC7332o.m15718F(c13109m);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListM15718F) {
            JsonElement jsonElement = (JsonElement) obj;
            jsonElement.getClass();
            if (!(jsonElement instanceof C13112p)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((JsonElement) it.next()).m3825q());
        }
        return arrayList2;
    }

    public final C13113q normalize(NormalizeCategory normalizeCategory, String answer, LocalDateTime nowDateTime) {
        Object obj;
        AbstractC6405j.m14278f(normalizeCategory, "normalizeCategory");
        AbstractC6405j.m14278f(answer, "answer");
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        List<C13113q> jsonObjectList = toJsonObjectList(answer);
        JsonNormalizer jsonNormalizerCreateNormalizer = createNormalizer(normalizeCategory);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(jsonObjectList, 10));
        Iterator<T> it = jsonObjectList.iterator();
        while (it.hasNext()) {
            arrayList.add(jsonNormalizerCreateNormalizer.normalize((C13113q) it.next(), nowDateTime));
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                int priority = jsonNormalizerCreateNormalizer.getPriority((C13113q) next, nowDateTime);
                do {
                    Object next2 = it2.next();
                    int priority2 = jsonNormalizerCreateNormalizer.getPriority((C13113q) next2, nowDateTime);
                    if (priority < priority2) {
                        next = next2;
                        priority = priority2;
                    }
                } while (it2.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (C13113q) obj;
    }
}
