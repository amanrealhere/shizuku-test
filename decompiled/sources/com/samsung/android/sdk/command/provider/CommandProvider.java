package com.samsung.android.sdk.command.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.sdk.bixby2.Constants;
import com.samsung.android.sdk.command.BuildConfig;
import com.samsung.android.sdk.command.Command;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.command.CommandSdk;
import com.samsung.android.sdk.command.action.CommandAction;
import com.samsung.android.sdk.command.util.LogWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class CommandProvider extends ContentProvider {
    private static final String RESPONSE_MESSAGE_HANDLER_TIMEOUT = "handler_timeout";
    private static final String RESPONSE_MESSAGE_INVALID_CALLING_PACKAGE = "invalid_calling_package";
    private static final String RESPONSE_MESSAGE_INVALID_METHOD = "invalid_method";
    private static final String TAG = "CommandProvider";
    private static final String[] WELL_KNOWN_CALLING_PACKAGES = {"com.android.settings.intelligence", "com.android.settings", Constants.ROUTINE_PKG_NAME, "com.samsung.android.app.settings.bixby", "com.samsung.accessibility", "com.samsung.android.app.galaxyfinder", "com.samsung.android.app.galaxyregistry", "com.sec.android.app.launcher"};
    private static final String[] CORE_SYSTEM_PACKAGES = {"com.android.settings.intelligence", "com.samsung.android.app.galaxyfinder", "com.samsung.android.app.galaxyregistry", "com.sec.android.app.launcher"};

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$call$0(String str) {
        return str.equalsIgnoreCase(getCallingPackage());
    }

    private boolean verifyCallingPackage() {
        String callingPackage = getCallingPackage();
        if (!TextUtils.isEmpty(callingPackage)) {
            for (String str : WELL_KNOWN_CALLING_PACKAGES) {
                if (callingPackage.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:139:0x0391  */
    /* JADX WARN: Code duplicated, block: B:14:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d5 A[Catch: all -> 0x03cb, Exception -> 0x03cd, TryCatch #2 {Exception -> 0x03cd, blocks: (B:144:0x03b2, B:146:0x03b8, B:148:0x03c6, B:155:0x03d5, B:156:0x03e3, B:153:0x03cf), top: B:175:0x03b2, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03f6  */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x0391, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:159:0x03f6, please report this as an issue */
    @Override // android.content.ContentProvider
    public Bundle call(String str, final String str2, Bundle bundle) throws Throwable {
        ContentProvider.CallingIdentity callingIdentity;
        byte b9;
        Command commandLoadStatefulCommand;
        String str3;
        int i11;
        String str4;
        String str5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Bundle bundle2 = new Bundle();
        bundle2.putString("version", BuildConfig.API_VERSION);
        if (!verifyCallingPackage()) {
            bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
            bundle2.putString(CommandContract.KEY_RESPONSE_MESSAGE, RESPONSE_MESSAGE_INVALID_CALLING_PACKAGE);
            LogWrapper.m8535e(TAG, "called from unauthorized package : " + getCallingPackage());
            return bundle2;
        }
        String str6 = TAG;
        LogWrapper.m8536i(str6, "call() version : 2.0.8, caller : " + getCallingPackage() + ", package : " + getContext().getPackageName() + ", method : " + str + ", id : " + str2);
        ContentProvider.CallingIdentity callingIdentityClearCallingIdentity = Arrays.stream(CORE_SYSTEM_PACKAGES).anyMatch(new C2740a(2, this)) ? clearCallingIdentity() : null;
        final ICommandActionHandler actionHandler = CommandSdk.getInstance().getActionHandler();
        if (actionHandler != null) {
            str.getClass();
            switch (str) {
                case "method_LOAD":
                    b9 = 0;
                    break;
                case "method_MIGRATE":
                    b9 = 1;
                    break;
                case "method_LOAD_ALL":
                    b9 = 2;
                    break;
                case "method_ACTION":
                    b9 = 3;
                    break;
                case "method_CREATE":
                    b9 = 4;
                    break;
                default:
                    b9 = -1;
                    break;
            }
            callingIdentity = callingIdentityClearCallingIdentity;
            switch (b9) {
                case 0:
                    if (bundle == null) {
                        if (commandLoadStatefulCommand == null) {
                            commandLoadStatefulCommand = new Command.StatelessBuilder(str2).setStatus(2).build();
                        }
                        bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 1);
                        bundle2.putParcelable("command", commandLoadStatefulCommand.getDataBundle());
                        if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                            bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                            LogWrapper.m8535e(str6, "failed to load a command : " + str2);
                        }
                    } else {
                        try {
                            try {
                                if (!bundle.containsKey(CommandContract.KEY_ACTION) || (commandLoadStatefulCommand = actionHandler.loadStatefulCommand(str2, CommandAction.createActionFromBundle(bundle.getBundle(CommandContract.KEY_ACTION)))) == null) {
                                    commandLoadStatefulCommand = actionHandler.loadStatefulCommand(str2);
                                }
                                if (commandLoadStatefulCommand == null) {
                                    commandLoadStatefulCommand = new Command.StatelessBuilder(str2).setStatus(2).build();
                                }
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 1);
                                bundle2.putParcelable("command", commandLoadStatefulCommand.getDataBundle());
                                if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                    LogWrapper.m8535e(str6, "failed to load a command : " + str2);
                                }
                            } catch (Exception e2) {
                                String str7 = TAG;
                                LogWrapper.m8535e(str7, "failed to load a command : " + str2 + ", reason : " + e2.getMessage());
                                if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                    LogWrapper.m8535e(str7, "failed to load a command : " + str2);
                                }
                            }
                        } catch (Throwable th2) {
                            if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                LogWrapper.m8535e(TAG, "failed to load a command : " + str2);
                            }
                            throw th2;
                        }
                    }
                    break;
                case 1:
                    if (bundle == null || !bundle.containsKey(CommandContract.KEY_ACTION)) {
                        bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                        bundle2.putString(CommandContract.KEY_RESPONSE_MESSAGE, CommandAction.INVALID_ACTION);
                    } else {
                        try {
                            CommandAction commandActionMigrateCommandAction = actionHandler.migrateCommandAction(str2, CommandAction.createActionFromBundle(bundle.getBundle(CommandContract.KEY_ACTION)));
                            if (commandActionMigrateCommandAction != null) {
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 1);
                                bundle2.putBundle(CommandContract.KEY_ACTION, commandActionMigrateCommandAction.getDataBundle());
                                i11 = 2;
                            } else {
                                i11 = 2;
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                            }
                            if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, i11);
                                LogWrapper.m8535e(str6, "failed to migrate an action : " + str2);
                            }
                        } catch (Exception e11) {
                            str3 = "failed to migrate an action : ";
                            try {
                                String str8 = TAG;
                                LogWrapper.m8535e(str8, str3 + str2 + ", reason : " + e11.getMessage());
                                if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                    LogWrapper.m8535e(str8, str3 + str2);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                    LogWrapper.m8535e(TAG, str3 + str2);
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str3 = "failed to migrate an action : ";
                            if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                LogWrapper.m8535e(TAG, str3 + str2);
                            }
                            throw th;
                        }
                    }
                    break;
                case 2:
                    String str9 = "failed to load a command : ";
                    try {
                        try {
                            ArrayList<Command> arrayList = (ArrayList) actionHandler.createStatelessCommands();
                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                            for (Command command : arrayList) {
                                try {
                                    if (command.getStatus() == 2) {
                                        LogWrapper.m8536i(TAG, "not supported command : " + command.getCommandId());
                                    } else {
                                        Command commandLoadStatefulCommand2 = actionHandler.loadStatefulCommand(command.getCommandId());
                                        if (commandLoadStatefulCommand2 != null) {
                                            arrayList2.add(commandLoadStatefulCommand2.getDataBundle());
                                        }
                                        str5 = str9;
                                        str9 = str5;
                                    }
                                } catch (Exception e12) {
                                    String str10 = TAG;
                                    StringBuilder sb2 = new StringBuilder();
                                    str5 = str9;
                                    sb2.append(str5);
                                    sb2.append(command.getCommandId());
                                    sb2.append(", reason : ");
                                    sb2.append(e12.getMessage());
                                    LogWrapper.m8535e(str10, sb2.toString());
                                }
                            }
                            bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 1);
                            bundle2.putParcelableArrayList(CommandContract.KEY_COMMAND_LIST, arrayList2);
                            if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                LogWrapper.m8535e(TAG, "failed to load all commands");
                            }
                        } catch (Exception e13) {
                            str4 = "failed to load all commands";
                            try {
                                String str11 = TAG;
                                LogWrapper.m8535e(str11, "failed to load all commands : " + e13.getMessage());
                                if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                    LogWrapper.m8535e(str11, str4);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                    LogWrapper.m8535e(TAG, str4);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str4 = "failed to load all commands";
                        if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                            bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                            LogWrapper.m8535e(TAG, str4);
                        }
                        throw th;
                    }
                    break;
                case 3:
                    if (bundle == null || !bundle.containsKey(CommandContract.KEY_ACTION)) {
                        bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                        bundle2.putString(CommandContract.KEY_RESPONSE_MESSAGE, CommandAction.INVALID_ACTION);
                    } else {
                        CommandAction commandActionCreateActionFromBundle = CommandAction.createActionFromBundle(bundle.getBundle(CommandContract.KEY_ACTION));
                        try {
                            try {
                                actionHandler.performCommandAction(str2, commandActionCreateActionFromBundle, new ICommandActionCallback() { // from class: com.samsung.android.sdk.command.provider.CommandProvider.1
                                    @Override // com.samsung.android.sdk.command.provider.ICommandActionCallback
                                    public void onActionFinished(int i12, String str12) {
                                        bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, i12);
                                        bundle2.putString(CommandContract.KEY_RESPONSE_MESSAGE, str12);
                                        Command commandLoadStatefulCommand3 = actionHandler.loadStatefulCommand(str2);
                                        if (commandLoadStatefulCommand3 != null) {
                                            bundle2.putBundle("command", commandLoadStatefulCommand3.getDataBundle());
                                        }
                                    }

                                    @Override // com.samsung.android.sdk.command.provider.ICommandActionCallback
                                    public void onActionFinished(int i12, String str12, Command command2) {
                                        bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, i12);
                                        bundle2.putString(CommandContract.KEY_RESPONSE_MESSAGE, str12);
                                        if (command2 != null) {
                                            bundle2.putParcelable("command", command2.getDataBundle());
                                        }
                                    }
                                });
                                if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                    LogWrapper.m8535e(str6, "failed to perform action : " + str2);
                                }
                            } catch (Exception e14) {
                                String str12 = TAG;
                                StringBuilder sb3 = new StringBuilder("failed to perform action : ");
                                sb3.append(str2);
                                sb3.append(", action type : ");
                                sb3.append(commandActionCreateActionFromBundle != null ? commandActionCreateActionFromBundle.getActionType() : -1);
                                sb3.append(", reason : ");
                                sb3.append(e14.getMessage());
                                LogWrapper.m8535e(str12, sb3.toString());
                                if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                    LogWrapper.m8535e(str12, "failed to perform action : " + str2);
                                }
                            }
                        } catch (Throwable th7) {
                            if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                LogWrapper.m8535e(TAG, "failed to perform action : " + str2);
                            }
                            throw th7;
                        }
                    }
                    break;
                case 4:
                    try {
                        try {
                            ArrayList arrayList3 = (ArrayList) actionHandler.createStatelessCommands();
                            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                arrayList4.add(((Command) it.next()).getDataBundle());
                            }
                            bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 1);
                            bundle2.putParcelableArrayList(CommandContract.KEY_COMMAND_LIST, arrayList4);
                            if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                LogWrapper.m8535e(TAG, "cannot create command list");
                            }
                        } catch (Exception e15) {
                            String str13 = TAG;
                            LogWrapper.m8535e(str13, "cannot create command list : " + e15.getMessage());
                            if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                                bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                                LogWrapper.m8535e(str13, "cannot create command list");
                            }
                        }
                    } catch (Throwable th8) {
                        if (!bundle2.containsKey(CommandContract.KEY_RESPONSE_CODE)) {
                            bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                            LogWrapper.m8535e(TAG, "cannot create command list");
                        }
                        throw th8;
                    }
                    break;
                default:
                    bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
                    bundle2.putString(CommandContract.KEY_RESPONSE_MESSAGE, RESPONSE_MESSAGE_INVALID_METHOD);
                    LogWrapper.m8535e(str6, "unknown method : ".concat(str));
                    break;
            }
        } else {
            callingIdentity = callingIdentityClearCallingIdentity;
            bundle2.putInt(CommandContract.KEY_RESPONSE_CODE, 2);
            bundle2.putString(CommandContract.KEY_RESPONSE_MESSAGE, RESPONSE_MESSAGE_HANDLER_TIMEOUT);
            LogWrapper.m8535e(str6, "command action handler is not set");
        }
        if (callingIdentity != null) {
            restoreCallingIdentity(callingIdentity);
        }
        LogWrapper.m8536i(TAG, "call() took time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
