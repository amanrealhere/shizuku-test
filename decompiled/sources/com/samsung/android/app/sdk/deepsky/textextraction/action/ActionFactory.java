package com.samsung.android.app.sdk.deepsky.textextraction.action;

import android.content.Context;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.BoardingPassAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.BookAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.CouponAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.FoodAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.LocationAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.MembershipAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.ScheduleAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.ShoppingAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.UnclassifiedAction;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/ActionFactory;", "", "<init>", "()V", "", "classification", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "data", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "getAction", "(Ljava/lang/String;Landroid/content/Context;Landroid/net/Uri;Lzc/q;)Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ActionFactory {
    public static final ActionFactory INSTANCE = new ActionFactory();

    private ActionFactory() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Action getAction(String classification, Context context, Uri imageUri, C13113q data) {
        AbstractC6405j.m14278f(classification, "classification");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(data, "data");
        switch (classification.hashCode()) {
            case -633276745:
                if (classification.equals("Schedule")) {
                    return new ScheduleAction(context, imageUri, data);
                }
                break;
            case -279816824:
                if (classification.equals("Shopping")) {
                    return new ShoppingAction(context, imageUri, data);
                }
                break;
            case 2076425:
                if (classification.equals("Book")) {
                    return new BookAction(context, imageUri, data);
                }
                break;
            case 2195582:
                if (classification.equals("Food")) {
                    return new FoodAction(context, imageUri, data);
                }
                break;
            case 653222902:
                if (classification.equals("Membership")) {
                    return new MembershipAction(context, imageUri, data);
                }
                break;
            case 691810669:
                if (classification.equals("Boardingpass")) {
                    return new BoardingPassAction(context, imageUri, data);
                }
                break;
            case 1965687765:
                if (classification.equals("Location")) {
                    return new LocationAction(context, imageUri, data);
                }
                break;
            case 2024260678:
                if (classification.equals("Coupon")) {
                    return new CouponAction(context, imageUri, data);
                }
                break;
        }
        return new UnclassifiedAction(context, imageUri, data, classification);
    }
}
