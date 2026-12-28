package com.samsung.android.sdk.routines.p070v3.data;

import android.app.PendingIntent;
import android.os.Bundle;
import android.text.TextUtils;
import com.samsung.android.sdk.routines.p070v3.internal.ExtraKey;

/* JADX INFO: loaded from: classes2.dex */
public class ErrorContents {

    /* JADX INFO: renamed from: a */
    public final String f17957a;

    /* JADX INFO: renamed from: b */
    public final String f17958b;

    /* JADX INFO: renamed from: c */
    public final DialogButton f17959c;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public String f17960a;

        /* JADX INFO: renamed from: b */
        public String f17961b;

        /* JADX INFO: renamed from: c */
        public DialogButton f17962c;

        public Builder(String dialogMessage) {
            this.f17961b = dialogMessage;
        }

        public ErrorContents build() {
            return new ErrorContents(this.f17960a, this.f17961b, this.f17962c);
        }

        public Builder setCustomButton(String positiveButtonTitle, String negativeButtonTitle, PendingIntent intent) {
            this.f17962c = new DialogButton(positiveButtonTitle, negativeButtonTitle, intent);
            return this;
        }

        public Builder setDialogMessage(String dialogMessage) {
            this.f17961b = dialogMessage;
            return this;
        }

        public Builder setDialogTitle(String dialogTitle) {
            this.f17960a = dialogTitle;
            return this;
        }
    }

    public static class DialogButton {

        /* JADX INFO: renamed from: a */
        public final String f17963a;

        /* JADX INFO: renamed from: b */
        public final String f17964b;

        /* JADX INFO: renamed from: c */
        public final PendingIntent f17965c;

        public DialogButton(String positiveTitle, String negativeTitle, PendingIntent pendingIntent) {
            this.f17963a = positiveTitle;
            this.f17964b = negativeTitle;
            this.f17965c = pendingIntent;
        }

        public String getNegativeTitle() {
            return this.f17964b;
        }

        public PendingIntent getPendingIntent() {
            return this.f17965c;
        }

        public String getPositiveTitle() {
            return this.f17963a;
        }
    }

    public ErrorContents(String str, String str2, DialogButton dialogButton) {
        this.f17957a = str;
        this.f17958b = str2;
        this.f17959c = dialogButton;
    }

    public DialogButton getDialogButton() {
        return this.f17959c;
    }

    public String getDialogMessage() {
        return this.f17958b;
    }

    public String getDialogTitle() {
        return this.f17957a;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(ExtraKey.ERROR_DIALOG_MESSAGE.getValue(), this.f17958b);
        if (!TextUtils.isEmpty(this.f17957a)) {
            bundle.putString(ExtraKey.ERROR_DIALOG_TITLE.getValue(), this.f17957a);
        }
        if (this.f17959c != null) {
            bundle.putString(ExtraKey.ERROR_DIALOG_POSITIVE_BUTTON_TEXT.getValue(), this.f17959c.getPositiveTitle());
            bundle.putString(ExtraKey.ERROR_DIALOG_NEGATIVE_BUTTON_TEXT.getValue(), this.f17959c.getNegativeTitle());
            bundle.putParcelable(ExtraKey.ERROR_DIALOG_BUTTON_INTENT.getValue(), this.f17959c.getPendingIntent());
        }
        return bundle;
    }
}
