package com.samsung.android.app.sdk.deepsky.objectcapture.controller;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.room.C0624a0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.StickerCallbackListener;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0010\b\u0000\u0018\u0000 '2\u00020\u0001:\u0002&'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\u0014J\u001a\u0010\u0019\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eJ\u0016\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bJ\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u000bJ \u0010!\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/controller/PhotoEditorServiceManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isBound", "", "serverMessenger", "Landroid/os/Messenger;", "authorityForEditor", "", "authorityForSticker", "photoEditorCallbackListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/StickerCallbackListener;", "connection", "com/samsung/android/app/sdk/deepsky/objectcapture/controller/PhotoEditorServiceManager$connection$1", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/controller/PhotoEditorServiceManager$connection$1;", "clientMessenger", "showToast", "", Contract.MESSAGE, "", "bindService", "unbindService", "setAuthorities", "setPhotoEditorCallbackListener", "listener", "editClippedImage", "clippedImagePath", ServiceManagerUtil.PHOTO_EDIT_EXTRA_ORIGINAL_FILE_PATH_KEY, "insertClippedImageToDB", "filePath", "getUriAndProvidePermissionStickerDB", "Landroid/net/Uri;", "file", "Ljava/io/File;", "authority", "ClientIncomingHandler", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PhotoEditorServiceManager {
    public static final int MAX_STICKER_SIZE = 100;
    public static final String TAG = "PhotoServiceManager";
    private String authorityForEditor;
    private String authorityForSticker;
    private final Messenger clientMessenger;
    private final PhotoEditorServiceManager$connection$1 connection;
    private final Context context;
    private boolean isBound;
    private StickerCallbackListener photoEditorCallbackListener;
    private Messenger serverMessenger;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/controller/PhotoEditorServiceManager$ClientIncomingHandler;", "Landroid/os/Handler;", "consumer", "Lkotlin/Function1;", "Landroid/os/Message;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "handleMessage", "msg", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class ClientIncomingHandler extends Handler {
        private final Function1 consumer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClientIncomingHandler(Function1 consumer) {
            super(Looper.getMainLooper());
            AbstractC6405j.m14278f(consumer, "consumer");
            this.consumer = consumer;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            AbstractC6405j.m14278f(msg, "msg");
            this.consumer.invoke(msg);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [com.samsung.android.app.sdk.deepsky.objectcapture.controller.PhotoEditorServiceManager$connection$1] */
    public PhotoEditorServiceManager(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.authorityForEditor = "";
        this.authorityForSticker = "";
        this.connection = new ServiceConnection() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.controller.PhotoEditorServiceManager$connection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder service) {
                LibLogger.m5249d(PhotoEditorServiceManager.TAG, "PhotoEditor service is connected.");
                this.this$0.isBound = true;
                this.this$0.serverMessenger = new Messenger(service);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                LibLogger.m5249d(PhotoEditorServiceManager.TAG, "PhotoEditor service is disconnected.");
                this.this$0.isBound = false;
                this.this$0.serverMessenger = null;
            }
        };
        this.clientMessenger = new Messenger(new ClientIncomingHandler(new C0624a0(9, this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clientMessenger$lambda$0(PhotoEditorServiceManager photoEditorServiceManager, Message msg) {
        AbstractC6405j.m14278f(msg, "msg");
        LibLogger.m5249d(TAG, "received from service, " + msg);
        if (msg.what == 1001) {
            Bundle data = msg.getData();
            boolean z9 = data.getBoolean(ServiceManagerUtil.KEY_RESPONSE_DATA);
            if (data.getBoolean(ServiceManagerUtil.KEY_IS_STICKER_LIMIT_EXCEEDED)) {
                LibLogger.m5250e(TAG, "Stickers maximum limit reached.");
                String quantityString = photoEditorServiceManager.context.getResources().getQuantityString(C2139R.plurals.object_capture_toast_could_not_add_more_than_n_stickers, 100, 100);
                AbstractC6405j.m14277e(quantityString, "getQuantityString(...)");
                photoEditorServiceManager.showToast(quantityString);
                StickerCallbackListener stickerCallbackListener = photoEditorServiceManager.photoEditorCallbackListener;
                if (stickerCallbackListener != null) {
                    stickerCallbackListener.error();
                }
            } else {
                LibLogger.m5252i(TAG, "Image insertion " + z9);
                if (z9) {
                    String string = photoEditorServiceManager.context.getString(C2139R.string.object_capture_toast_sticker_saved);
                    AbstractC6405j.m14277e(string, "getString(...)");
                    photoEditorServiceManager.showToast(string);
                    StickerCallbackListener stickerCallbackListener2 = photoEditorServiceManager.photoEditorCallbackListener;
                    if (stickerCallbackListener2 != null) {
                        stickerCallbackListener2.success();
                    }
                } else {
                    String string2 = photoEditorServiceManager.context.getString(C2139R.string.object_capture_toast_could_not_save_sticker);
                    AbstractC6405j.m14277e(string2, "getString(...)");
                    photoEditorServiceManager.showToast(string2);
                    StickerCallbackListener stickerCallbackListener3 = photoEditorServiceManager.photoEditorCallbackListener;
                    if (stickerCallbackListener3 != null) {
                        stickerCallbackListener3.fail();
                    }
                }
            }
        }
        return Unit.f28134a;
    }

    private final Uri getUriAndProvidePermissionStickerDB(Context context, File file, String authority) {
        Uri uriM814d = FileProvider.m814d(context, file, authority);
        context.grantUriPermission(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, uriM814d, 3);
        AbstractC6405j.m14275c(uriM814d);
        return uriM814d;
    }

    private final void showToast(CharSequence message) {
        Toast.makeText(this.context, message, 0).show();
    }

    public final void bindService() {
        Object objM20541a;
        if (this.isBound) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, ServiceManagerUtil.PHOTO_EDIT_SERVICE_CLASS_NAME));
            intent.setFlags(3);
            this.context.bindService(intent, this.connection, 1);
            this.isBound = true;
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5251e(TAG, "bindService", thM14262a);
        }
    }

    public final void editClippedImage(String clippedImagePath, String originalFilePath) {
        AbstractC6405j.m14278f(clippedImagePath, "clippedImagePath");
        AbstractC6405j.m14278f(originalFilePath, "originalFilePath");
        Uri uriAndProvidePermissionStickerDB = getUriAndProvidePermissionStickerDB(this.context, new File(clippedImagePath), this.authorityForEditor);
        String imageClipperDirectoryPath = ServiceManagerUtil.INSTANCE.getImageClipperDirectoryPath();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, ServiceManagerUtil.PHOTO_EDIT_ACTIVITY_CLASS_NAME));
        intent.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_SERVICE_KEY, ServiceManagerUtil.PHOTO_EDIT_EXTRA_SERVICE_VALUE);
        intent.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_FROM_GALLERY_KEY, true);
        intent.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_FROM_DEEP_SKY_KEY, true);
        intent.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_FILE_PATH_KEY, uriAndProvidePermissionStickerDB);
        intent.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_ORIGINAL_FILE_PATH_KEY, originalFilePath);
        intent.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_SAVE_DIR_KEY, imageClipperDirectoryPath);
        intent.addFlags(3);
        this.context.startActivity(intent);
    }

    public final void insertClippedImageToDB(String filePath) {
        AbstractC6405j.m14278f(filePath, "filePath");
        Object objM20541a = null;
        Message messageObtain = Message.obtain((Handler) null, ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB);
        Uri uriAndProvidePermissionStickerDB = getUriAndProvidePermissionStickerDB(this.context, new File(filePath), this.authorityForSticker);
        Bundle bundle = new Bundle();
        bundle.putString(ServiceManagerUtil.KEY_CLIPPED_IMAGE_FILE_PATH, uriAndProvidePermissionStickerDB.toString());
        messageObtain.replyTo = this.clientMessenger;
        messageObtain.setData(bundle);
        try {
            Messenger messenger = this.serverMessenger;
            if (messenger != null) {
                messenger.send(messageObtain);
                objM20541a = Unit.f28134a;
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null || !(thM14262a instanceof RemoteException)) {
            return;
        }
        LibLogger.m5250e(TAG, "insertClippedImageToDB, RemoteException");
    }

    public final void setAuthorities(String authorityForEditor, String authorityForSticker) {
        if (authorityForEditor != null) {
            this.authorityForEditor = authorityForEditor;
        }
        if (authorityForSticker != null) {
            this.authorityForSticker = authorityForSticker;
        }
    }

    public final void setPhotoEditorCallbackListener(StickerCallbackListener listener) {
        this.photoEditorCallbackListener = listener;
    }

    public final void unbindService() {
        Object objM20541a;
        if (this.isBound) {
            try {
                LibLogger.m5252i(TAG, "PhotoEditor service binding is unbound.");
                this.context.unbindService(this.connection);
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                LibLogger.m5251e(TAG, "unbindService", thM14262a);
            }
            this.isBound = false;
        }
    }
}
