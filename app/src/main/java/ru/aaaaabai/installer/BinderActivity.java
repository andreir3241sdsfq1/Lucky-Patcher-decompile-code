package ru.aaaaabai.installer;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;
import com.ui.EditTextFix;
import com.widgets.Widget3;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3006;
import p085.C3027;
import p085.C3069;

/* JADX INFO: loaded from: classes.dex */
public class BinderActivity extends Activity {
    public Context context;
    private ItemFile current;
    private ListView filebrowser;
    private TextView myPath;
    private String root;
    public Dialog pp4 = null;
    public ArrayList<C3027> bindes = null;
    public ListView lv = null;
    public int sizeText = 0;

    /* JADX INFO: renamed from: ru.aaaaabai.installer.BinderActivity$1, reason: invalid class name */
    class AnonymousClass1 extends ArrayAdapter<C3027> {

        /* JADX INFO: renamed from: ru.aaaaabai.installer.BinderActivity$1$1, reason: invalid class name and collision with other inner class name */
        class ViewOnClickListenerC18071 implements View.OnClickListener {
            final /* synthetic */ int val$pos1;
            final /* synthetic */ ProgressBar val$progress;
            final /* synthetic */ ToggleButton val$togglebtn;

            ViewOnClickListenerC18071(ToggleButton toggleButton, ProgressBar progressBar, int i) {
                this.val$togglebtn = toggleButton;
                this.val$progress = progressBar;
                this.val$pos1 = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$togglebtn.setEnabled(false);
                this.val$progress.setVisibility(0);
                Thread thread = new Thread(new Runnable() { // from class: ru.aaaaabai.installer.BinderActivity.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113.startsWith("~chelpus_disabled~")) {
                            C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113 = C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113.replace("~chelpus_disabled~", "");
                            C2604.m7314("mount", "-o bind '" + C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9112 + "' '" + C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113 + "'", C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9112, C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113);
                        } else {
                            if (C3069.f9268) {
                                C2604.m7242("umount -f '" + C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113 + "'");
                                C2604.m7242("umount -l '" + C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113 + "'");
                            } else {
                                C2604.m7258("umount '" + C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113 + "'");
                            }
                            C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113 = "~chelpus_disabled~" + C3069.f9286.getItem(ViewOnClickListenerC18071.this.val$pos1).f9113;
                        }
                        BinderActivity binderActivity = BinderActivity.this;
                        BinderActivity.savetoFile(binderActivity.bindes, binderActivity.context);
                        BinderActivity.this.runOnUiThread(new Runnable() { // from class: ru.aaaaabai.installer.BinderActivity.1.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C3069.f9286.notifyDataSetChanged();
                                BinderActivity.this.lv.setAdapter((ListAdapter) C3069.f9286);
                                ViewOnClickListenerC18071.this.val$progress.setVisibility(8);
                                Intent intent = new Intent(BinderActivity.this.context, (Class<?>) Widget3.class);
                                intent.setAction(Widget3.f4829);
                                BinderActivity.this.context.sendBroadcast(intent);
                            }
                        });
                    }
                });
                thread.setPriority(10);
                thread.start();
            }
        }

        AnonymousClass1(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(final int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((Activity) BinderActivity.this.context).getLayoutInflater().inflate(R.layout.binditemview, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.source);
            TextView textView2 = (TextView) view.findViewById(R.id.target);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView2.setTextAppearance(getContext(), C3069.m8094());
            Button button = (Button) view.findViewById(R.id.button_delete);
            ToggleButton toggleButton = (ToggleButton) view.findViewById(R.id.toggleButton_off);
            toggleButton.setOnClickListener(new ViewOnClickListenerC18071(toggleButton, (ProgressBar) view.findViewById(R.id.progressBar1), i));
            toggleButton.setChecked(C2604.m7339((C3027) getItem(i)));
            button.setOnClickListener(new View.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.1.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C2604.m7268(new AlertDialog.Builder(BinderActivity.this.context).setCancelable(false).setTitle(C2604.m7144(R.string.warning)).setMessage(C2604.m7144(R.string.bind_delete)).setPositiveButton(C2604.m7144(R.string.ok), new DialogInterface.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.1.2.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            try {
                                if (C3069.f9268) {
                                    C2604.m7242("umount -f " + C3069.f9286.getItem(i).f9113);
                                    C2604.m7242("umount -l " + C3069.f9286.getItem(i).f9113);
                                } else {
                                    C2604.m7258("umount " + C3069.f9286.getItem(i).f9113);
                                }
                                ArrayAdapter<C3027> arrayAdapter = C3069.f9286;
                                arrayAdapter.remove(arrayAdapter.getItem(i));
                                BinderActivity binderActivity = BinderActivity.this;
                                BinderActivity.savetoFile(binderActivity.bindes, binderActivity.context);
                                C3069.f9286.notifyDataSetChanged();
                                BinderActivity.this.lv.setAdapter((ListAdapter) C3069.f9286);
                                Intent intent = new Intent(BinderActivity.this.context, (Class<?>) Widget3.class);
                                intent.setAction(Widget3.f4829);
                                BinderActivity.this.context.sendBroadcast(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }).setNegativeButton(C2604.m7144(R.string.no), (DialogInterface.OnClickListener) null).create());
                }
            });
            BinderActivity binderActivity = BinderActivity.this;
            textView.setTextAppearance(binderActivity.context, binderActivity.sizeText);
            BinderActivity binderActivity2 = BinderActivity.this;
            textView2.setTextAppearance(binderActivity2.context, binderActivity2.sizeText);
            textView.setText(C2604.m7054(C2604.m7144(R.string.bind_source) + "\n", "#ff00ff00", "bold"));
            textView.append(C2604.m7054(((C3027) getItem(i)).f9112, "#ffffffff", "italic"));
            textView2.setText(C2604.m7054(C2604.m7144(R.string.bind_target) + "\n", "#ffffff00", "bold"));
            textView2.append(C2604.m7054(((C3027) getItem(i)).f9113.replace("~chelpus_disabled~", ""), "#ffffffff", "italic"));
            return view;
        }
    }

    /* JADX INFO: renamed from: ru.aaaaabai.installer.BinderActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {

        /* JADX INFO: renamed from: ru.aaaaabai.installer.BinderActivity$2$2, reason: invalid class name and collision with other inner class name */
        class ViewOnClickListenerC18122 implements View.OnClickListener {
            final /* synthetic */ RelativeLayout val$d;
            final /* synthetic */ EditTextFix val$ed1;

            ViewOnClickListenerC18122(EditTextFix editTextFix, RelativeLayout relativeLayout) {
                this.val$ed1 = editTextFix;
                this.val$d = relativeLayout;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                final LinearLayout linearLayout = (LinearLayout) View.inflate(BinderActivity.this.context, R.layout.binder_file_browser, null);
                C3006 c3006 = new C3006(BinderActivity.this.context, true);
                c3006.m8019(linearLayout);
                c3006.m8026(false);
                final Dialog dialogM8006 = c3006.m8006();
                dialogM8006.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.2.1
                    @Override // android.content.DialogInterface.OnKeyListener
                    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        C3069.m8102(keyEvent);
                        if (i == 4 && keyEvent.getAction() == 1) {
                            try {
                                if (((ItemFile) BinderActivity.this.filebrowser.getAdapter().getItem(0)).file.equals("../")) {
                                    BinderActivity binderActivity = BinderActivity.this;
                                    binderActivity.getDir(((ItemFile) binderActivity.filebrowser.getAdapter().getItem(0)).path, BinderActivity.this.filebrowser);
                                } else {
                                    dialogInterface.dismiss();
                                }
                            } catch (IndexOutOfBoundsException unused) {
                                dialogInterface.dismiss();
                            } catch (Exception unused2) {
                                dialogInterface.dismiss();
                            }
                        }
                        return false;
                    }
                });
                C2604.m7268(dialogM8006);
                BinderActivity.this.myPath = (TextView) dialogM8006.findViewById(R.id.path);
                Button button = (Button) dialogM8006.findViewById(R.id.button_select);
                Button button2 = (Button) dialogM8006.findViewById(R.id.button_create_dir);
                BinderActivity.this.myPath.setTextAppearance(BinderActivity.this.context, C3069.m8094());
                button2.setOnClickListener(new View.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.2.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        final Dialog dialog = new Dialog(BinderActivity.this.context);
                        dialog.setTitle(C2604.m7144(R.string.enter_name_dir));
                        RelativeLayout relativeLayout = (RelativeLayout) View.inflate(BinderActivity.this.context, R.layout.binder_create_dir, null);
                        dialog.setContentView(relativeLayout);
                        final EditTextFix editTextFix = (EditTextFix) relativeLayout.findViewById(R.id.new_dir);
                        ((Button) dialog.findViewById(R.id.buttonCreate)).setOnClickListener(new View.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.2.2.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view3) {
                                String str;
                                String str2 = editTextFix.getText().toString().trim().replaceAll(InternalZipConstants.ZIP_FILE_SEPARATOR, "") + InternalZipConstants.ZIP_FILE_SEPARATOR;
                                if (str2.replaceAll(" ", "").equals("")) {
                                    Toast.makeText(C3069.m8089(), C2604.m7144(R.string.create_dir_error), 1).show();
                                    return;
                                }
                                if (BinderActivity.this.current.path.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                                    str = BinderActivity.this.current.path + str2;
                                } else {
                                    str = BinderActivity.this.current.path + InternalZipConstants.ZIP_FILE_SEPARATOR + str2;
                                }
                                new File(str).mkdirs();
                                if (!C2604.m7015(str) && !new File(str).exists()) {
                                    Toast.makeText(C3069.m8089(), C2604.m7144(R.string.create_dir_error_2), 1).show();
                                    return;
                                }
                                dialog.cancel();
                                ViewOnClickListenerC18132 viewOnClickListenerC18132 = ViewOnClickListenerC18132.this;
                                BinderActivity.this.getDir(str, (ListView) linearLayout.findViewById(R.id.list));
                            }
                        });
                        C2604.m7268(dialog);
                    }
                });
                button.setOnClickListener(new View.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.2.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (BinderActivity.this.current.path.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                            ViewOnClickListenerC18122 viewOnClickListenerC18122 = ViewOnClickListenerC18122.this;
                            viewOnClickListenerC18122.val$ed1.setText(BinderActivity.this.current.path);
                        } else {
                            ViewOnClickListenerC18122.this.val$ed1.setText(BinderActivity.this.current.path + InternalZipConstants.ZIP_FILE_SEPARATOR);
                        }
                        if (dialogM8006.isShowing()) {
                            dialogM8006.dismiss();
                        }
                    }
                });
                BinderActivity.this.root = InternalZipConstants.ZIP_FILE_SEPARATOR;
                ((ListView) linearLayout.findViewById(R.id.list)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.2.4
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                        ItemFile itemFile = (ItemFile) adapterView.getAdapter().getItem(i);
                        File file = new File(itemFile.full);
                        if (file.isDirectory()) {
                            BinderActivity.this.current = itemFile;
                            if (file.canRead() && file.listFiles() != null) {
                                ListView listView = (ListView) adapterView;
                                BinderActivity.this.filebrowser = listView;
                                BinderActivity.this.getDir(new File(itemFile.full).getPath(), listView);
                            } else {
                                C2604.m7268(new AlertDialog.Builder(BinderActivity.this.context).setIcon(android.R.drawable.ic_dialog_info).setTitle("[" + file.getName() + "] folder can't be read!").setPositiveButton("OK", (DialogInterface.OnClickListener) null).create());
                            }
                        }
                    }
                });
                BinderActivity.this.filebrowser = (ListView) linearLayout.findViewById(R.id.list);
                try {
                    try {
                        BinderActivity binderActivity = BinderActivity.this;
                        binderActivity.getDir(binderActivity.root, (ListView) linearLayout.findViewById(R.id.list));
                    } catch (Exception unused) {
                        BinderActivity.this.root = new File(C3069.f9236).getParent();
                        BinderActivity binderActivity2 = BinderActivity.this;
                        binderActivity2.getDir(binderActivity2.root, (ListView) this.val$d.findViewById(R.id.list));
                    }
                } catch (Exception unused2) {
                    BinderActivity.this.root = C3069.f9236;
                    BinderActivity binderActivity3 = BinderActivity.this;
                    binderActivity3.getDir(binderActivity3.root, (ListView) this.val$d.findViewById(R.id.list));
                }
            }
        }

        /* JADX INFO: renamed from: ru.aaaaabai.installer.BinderActivity$2$3, reason: invalid class name */
        class AnonymousClass3 implements View.OnClickListener {
            final /* synthetic */ RelativeLayout val$d;
            final /* synthetic */ EditTextFix val$ed2;

            AnonymousClass3(EditTextFix editTextFix, RelativeLayout relativeLayout) {
                this.val$ed2 = editTextFix;
                this.val$d = relativeLayout;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                final LinearLayout linearLayout = (LinearLayout) View.inflate(BinderActivity.this.context, R.layout.binder_file_browser, null);
                final Dialog dialogM8006 = new C3006(BinderActivity.this.context, true).m8019(linearLayout).m8006();
                dialogM8006.setCancelable(false);
                dialogM8006.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.3.1
                    @Override // android.content.DialogInterface.OnKeyListener
                    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        C3069.m8102(keyEvent);
                        if (i == 4 && keyEvent.getAction() == 1) {
                            try {
                                if (((ItemFile) BinderActivity.this.filebrowser.getAdapter().getItem(0)).file.equals("../")) {
                                    BinderActivity binderActivity = BinderActivity.this;
                                    binderActivity.getDir(((ItemFile) binderActivity.filebrowser.getAdapter().getItem(0)).path, BinderActivity.this.filebrowser);
                                } else {
                                    dialogInterface.dismiss();
                                }
                            } catch (IndexOutOfBoundsException unused) {
                                dialogInterface.dismiss();
                            } catch (Exception unused2) {
                                dialogInterface.dismiss();
                            }
                        }
                        return false;
                    }
                });
                C2604.m7268(dialogM8006);
                BinderActivity.this.myPath = (TextView) dialogM8006.findViewById(R.id.path);
                Button button = (Button) dialogM8006.findViewById(R.id.button_select);
                ((Button) dialogM8006.findViewById(R.id.button_create_dir)).setOnClickListener(new View.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.3.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        final Dialog dialog = new Dialog(BinderActivity.this.context);
                        dialog.setTitle(C2604.m7144(R.string.enter_name_dir));
                        RelativeLayout relativeLayout = (RelativeLayout) View.inflate(BinderActivity.this.context, R.layout.binder_create_dir, null);
                        dialog.setContentView(relativeLayout);
                        final EditTextFix editTextFix = (EditTextFix) relativeLayout.findViewById(R.id.new_dir);
                        ((Button) dialog.findViewById(R.id.buttonCreate)).setOnClickListener(new View.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.3.2.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view3) {
                                String str;
                                String str2 = editTextFix.getText().toString().trim().replaceAll(InternalZipConstants.ZIP_FILE_SEPARATOR, "") + InternalZipConstants.ZIP_FILE_SEPARATOR;
                                if (str2.replaceAll(" ", "").equals("")) {
                                    Toast.makeText(C3069.m8089(), C2604.m7144(R.string.create_dir_error), 1).show();
                                    return;
                                }
                                if (BinderActivity.this.current.path.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                                    str = BinderActivity.this.current.path + str2;
                                } else {
                                    str = BinderActivity.this.current.path + InternalZipConstants.ZIP_FILE_SEPARATOR + str2;
                                }
                                new File(str).mkdirs();
                                if (!C2604.m7015(str) && !new File(str).exists()) {
                                    Toast.makeText(C3069.m8089(), C2604.m7144(R.string.create_dir_error_2), 1).show();
                                    return;
                                }
                                dialog.dismiss();
                                try {
                                    ViewOnClickListenerC18142 viewOnClickListenerC18142 = ViewOnClickListenerC18142.this;
                                    BinderActivity.this.getDir(str, (ListView) linearLayout.findViewById(R.id.list));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                        C2604.m7268(dialog);
                    }
                });
                button.setOnClickListener(new View.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.3.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (BinderActivity.this.current.path.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            anonymousClass3.val$ed2.setText(BinderActivity.this.current.path);
                        } else {
                            AnonymousClass3.this.val$ed2.setText(BinderActivity.this.current.path + InternalZipConstants.ZIP_FILE_SEPARATOR);
                        }
                        if (dialogM8006.isShowing()) {
                            dialogM8006.dismiss();
                        }
                    }
                });
                BinderActivity.this.root = InternalZipConstants.ZIP_FILE_SEPARATOR;
                ((ListView) linearLayout.findViewById(R.id.list)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.3.4
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                        ItemFile itemFile = (ItemFile) adapterView.getAdapter().getItem(i);
                        File file = new File(itemFile.full);
                        if (file.isDirectory()) {
                            BinderActivity.this.current = itemFile;
                            if (file.canRead() && file.listFiles() != null) {
                                ListView listView = (ListView) adapterView;
                                BinderActivity.this.filebrowser = listView;
                                BinderActivity.this.getDir(new File(itemFile.full).getPath(), listView);
                            } else {
                                C2604.m7268(new AlertDialog.Builder(BinderActivity.this.context).setIcon(android.R.drawable.ic_dialog_info).setTitle("[" + file.getName() + "] folder can't be read!").setPositiveButton("OK", (DialogInterface.OnClickListener) null).create());
                            }
                        }
                    }
                });
                BinderActivity.this.filebrowser = (ListView) linearLayout.findViewById(R.id.list);
                try {
                    try {
                        BinderActivity binderActivity = BinderActivity.this;
                        binderActivity.getDir(binderActivity.root, (ListView) linearLayout.findViewById(R.id.list));
                    } catch (Exception unused) {
                        BinderActivity.this.root = C3069.f9236;
                        BinderActivity binderActivity2 = BinderActivity.this;
                        binderActivity2.getDir(binderActivity2.root, (ListView) this.val$d.findViewById(R.id.list));
                    }
                } catch (Exception unused2) {
                    BinderActivity.this.root = new File(C3069.f9236).getParent();
                    BinderActivity binderActivity3 = BinderActivity.this;
                    binderActivity3.getDir(binderActivity3.root, (ListView) this.val$d.findViewById(R.id.list));
                }
            }
        }

        AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RelativeLayout relativeLayout = (RelativeLayout) View.inflate(BinderActivity.this.context, R.layout.binderdialog, null);
            final EditTextFix editTextFix = (EditTextFix) relativeLayout.findViewById(R.id.editText1);
            final EditTextFix editTextFix2 = (EditTextFix) relativeLayout.findViewById(R.id.editText2);
            Button button = (Button) relativeLayout.findViewById(R.id.button_browser1);
            Button button2 = (Button) relativeLayout.findViewById(R.id.button_browser2);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    boolean z = false;
                    String string = editTextFix.getText().toString();
                    String string2 = editTextFix2.getText().toString();
                    final String strTrim = string.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR) ? string.trim() : string.trim() + InternalZipConstants.ZIP_FILE_SEPARATOR;
                    final String strTrim2 = string2.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR) ? string2.trim() : string2.trim() + InternalZipConstants.ZIP_FILE_SEPARATOR;
                    if (!new File(strTrim.trim()).exists() || strTrim2.equals(InternalZipConstants.ZIP_FILE_SEPARATOR) || strTrim.equals(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                        Toast.makeText(BinderActivity.this.getApplication().getApplicationContext(), C2604.m7144(R.string.bind_error), 1).show();
                        return;
                    }
                    if (C3069.f9268) {
                        new Thread(new Runnable() { // from class: ru.aaaaabai.installer.BinderActivity.2.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C2604.m7314("mount", "-o bind '" + strTrim + "' '" + strTrim2 + "'", strTrim, strTrim2);
                            }
                        }).start();
                    } else {
                        C2604.m7258("umount '" + strTrim2 + "'");
                        C2604.m7258("mount -o bind '" + strTrim + "' '" + strTrim2 + "'");
                    }
                    for (C3027 c3027 : BinderActivity.this.bindes) {
                        if (c3027.f9113.equals(strTrim2)) {
                            c3027.f9112 = strTrim;
                            c3027.f9113 = strTrim2;
                            z = true;
                        }
                    }
                    if (!z) {
                        BinderActivity.this.bindes.add(new C3027(strTrim, strTrim2));
                    }
                    BinderActivity binderActivity = BinderActivity.this;
                    BinderActivity.savetoFile(binderActivity.bindes, binderActivity.context);
                    C3069.f9286.notifyDataSetChanged();
                    BinderActivity.this.lv.setAdapter((ListAdapter) C3069.f9286);
                    if (BinderActivity.this.pp4.isShowing()) {
                        BinderActivity.this.pp4.dismiss();
                    }
                }
            };
            ViewOnClickListenerC18122 viewOnClickListenerC18122 = new ViewOnClickListenerC18122(editTextFix, relativeLayout);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(editTextFix2, relativeLayout);
            Button button3 = (Button) relativeLayout.findViewById(R.id.button1);
            button.setOnClickListener(viewOnClickListenerC18122);
            button2.setOnClickListener(anonymousClass3);
            button3.setOnClickListener(onClickListener);
            editTextFix.setText("/mnt/sdcard/external_sd/Android/");
            editTextFix2.setText("/mnt/sdcard/Android/");
            BinderActivity binderActivity = BinderActivity.this;
            binderActivity.pp4 = new C3006(binderActivity.context).m8032(new DialogInterface.OnCancelListener() { // from class: ru.aaaaabai.installer.BinderActivity.2.4
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                }
            }).m8026(true).m8036(android.R.drawable.ic_dialog_info).m8019(relativeLayout).m8006();
            C2604.m7268(BinderActivity.this.pp4);
        }
    }

    private final class byNameFile implements Comparator<ItemFile> {
        private byNameFile() {
        }

        /* synthetic */ byNameFile(BinderActivity binderActivity, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(ItemFile itemFile, ItemFile itemFile2) {
            try {
                if (itemFile == null || itemFile2 == null) {
                    throw new ClassCastException();
                }
                if (new File(itemFile.full).isDirectory() && new File(itemFile2.full).isDirectory()) {
                    return itemFile.full.compareToIgnoreCase(itemFile2.full);
                }
                if (new File(itemFile.full).isDirectory() && !new File(itemFile2.full).isDirectory()) {
                    return -1;
                }
                if (!new File(itemFile.full).isDirectory() && !new File(itemFile2.full).isDirectory()) {
                    return itemFile.full.compareToIgnoreCase(itemFile2.full);
                }
                if (new File(itemFile.full).isDirectory() || !new File(itemFile2.full).isDirectory()) {
                    return itemFile.full.compareToIgnoreCase(itemFile2.full);
                }
                return 1;
            } catch (Exception unused) {
                return 0;
            }
        }
    }

    public static ArrayList<C3027> getBindes(Context context) {
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        ArrayList<C3027> arrayList = new ArrayList<>();
        File file = new File(context.getDir("binder", 0) + "/bind.txt");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            fileInputStream = new FileInputStream(file);
            bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
        } catch (FileNotFoundException unused) {
            C3069.m8102("Not found bind.txt");
        } catch (IOException e) {
            C3069.m8102("" + e);
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            String[] strArrSplit = line.split(";");
            if (strArrSplit.length == 2) {
                C3069.m8102(strArrSplit[0] + " ; " + strArrSplit[1]);
                arrayList.add(new C3027(strArrSplit[0], strArrSplit[1]));
            }
            return arrayList;
        }
        fileInputStream.close();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getDir(String str, ListView listView) {
        this.myPath.setText(C2604.m7144(R.string.binder_browser_current_dir) + " " + str);
        this.current = new ItemFile(InternalZipConstants.ZIP_FILE_SEPARATOR, str);
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        File[] fileArrListFiles = file.listFiles();
        if (!str.equals(this.root)) {
            arrayList.add(new ItemFile(this.root));
            if (file.getParent() != null) {
                arrayList.add(new ItemFile("../", file.getParent()));
            }
        }
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.canRead() && (file2.isDirectory() || file2.toString().toLowerCase().endsWith(".apk"))) {
                    arrayList.add(new ItemFile(file2.toString()));
                }
            }
        }
        ArrayAdapter<ItemFile> arrayAdapter = new ArrayAdapter<ItemFile>(this, R.layout.file_browser_row, arrayList) { // from class: ru.aaaaabai.installer.BinderActivity.3
            /* JADX WARN: Removed duplicated region for block: B:15:0x0062 A[Catch: OutOfMemoryError -> 0x005e, Exception -> 0x0060, TryCatch #2 {Exception -> 0x0060, OutOfMemoryError -> 0x005e, blocks: (B:15:0x0062, B:17:0x006f, B:18:0x0080, B:8:0x003d, B:10:0x004d), top: B:24:0x003d }] */
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public android.view.View getView(int r4, android.view.View r5, android.view.ViewGroup r6) {
                /*
                    r3 = this;
                    java.lang.Object r0 = r3.getItem(r4)
                    ru.aaaaabai.installer.BinderActivity$ItemFile r0 = (ru.aaaaabai.installer.BinderActivity.ItemFile) r0
                    if (r5 != 0) goto L16
                    ru.aaaaabai.installer.BinderActivity r5 = ru.aaaaabai.installer.BinderActivity.this
                    android.view.LayoutInflater r5 = r5.getLayoutInflater()
                    r1 = 2131492945(0x7f0c0051, float:1.8609356E38)
                    r2 = 0
                    android.view.View r5 = r5.inflate(r1, r6, r2)
                L16:
                    r6 = 2131296786(0x7f090212, float:1.8211499E38)
                    android.view.View r6 = r5.findViewById(r6)
                    android.widget.TextView r6 = (android.widget.TextView) r6
                    ru.aaaaabai.installer.BinderActivity r1 = ru.aaaaabai.installer.BinderActivity.this
                    android.content.Context r1 = r1.context
                    int r2 = p085.C3069.m8094()
                    r6.setTextAppearance(r1, r2)
                    java.lang.String r1 = r0.file
                    r6.setText(r1)
                    r6 = 2131296556(0x7f09012c, float:1.8211032E38)
                    android.view.View r6 = r5.findViewById(r6)
                    android.widget.ImageView r6 = (android.widget.ImageView) r6
                    r1 = 1
                    if (r4 == 0) goto L3d
                    if (r4 != r1) goto L62
                L3d:
                    java.lang.Object r4 = r3.getItem(r1)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    ru.aaaaabai.installer.BinderActivity$ItemFile r4 = (ru.aaaaabai.installer.BinderActivity.ItemFile) r4     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    java.lang.String r4 = r4.file     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    java.lang.String r1 = "../"
                    boolean r4 = r4.equals(r1)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    if (r4 == 0) goto L62
                    ru.aaaaabai.installer.BinderActivity r4 = ru.aaaaabai.installer.BinderActivity.this     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    r0 = 2131230866(0x7f080092, float:1.8077797E38)
                    android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    r6.setImageDrawable(r4)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    goto L9b
                L5e:
                    r4 = move-exception
                    goto L91
                L60:
                    r4 = move-exception
                    goto L98
                L62:
                    java.io.File r4 = new java.io.File     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    java.lang.String r0 = r0.full     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    r4.<init>(r0)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    boolean r4 = r4.isDirectory()     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    if (r4 == 0) goto L80
                    ru.aaaaabai.installer.BinderActivity r4 = ru.aaaaabai.installer.BinderActivity.this     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    r0 = 2131230867(0x7f080093, float:1.8077799E38)
                    android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    r6.setImageDrawable(r4)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    goto L9b
                L80:
                    ru.aaaaabai.installer.BinderActivity r4 = ru.aaaaabai.installer.BinderActivity.this     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    r0 = 2131230868(0x7f080094, float:1.80778E38)
                    android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    r6.setImageDrawable(r4)     // Catch: java.lang.OutOfMemoryError -> L5e java.lang.Exception -> L60
                    goto L9b
                L91:
                    r4.printStackTrace()
                    java.lang.System.gc()
                    goto L9b
                L98:
                    r4.printStackTrace()
                L9b:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: ru.aaaaabai.installer.BinderActivity.AnonymousClass3.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
            }
        };
        arrayAdapter.sort(new byNameFile(this, null));
        listView.setAdapter((ListAdapter) arrayAdapter);
        arrayAdapter.notifyDataSetChanged();
    }

    public static void savetoFile(ArrayList<C3027> arrayList, Context context) {
        File file = new File(context.getDir("binder", 0) + "/bind.txt");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            StringBuilder sb = new StringBuilder();
            for (C3027 c3027 : arrayList) {
                sb.append(c3027.f9112 + ";" + c3027.f9113 + "\n");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(sb.toString().getBytes());
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        Context contextM7257 = C2604.m7257(context);
        if (contextM7257 != null) {
            super.attachBaseContext(contextM7257);
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.context = this;
        C3069.f9309 = Boolean.TRUE;
        File file = new File(getDir("binder", 0) + "/bind.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.bindes = getBindes(this.context);
        setContentView(R.layout.binder);
        Button button = (Button) findViewById(R.id.newbindbutton);
        this.lv = (ListView) findViewById(R.id.bindlistView);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, R.layout.binditemview, this.bindes);
        C3069.f9286 = anonymousClass1;
        this.lv.setAdapter((ListAdapter) anonymousClass1);
        this.lv.invalidateViews();
        this.lv.setBackgroundColor(-16777216);
        button.setOnClickListener(new AnonymousClass2());
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    public class ItemFile {
        public String file;
        public String full;
        public String path;

        public ItemFile(String str) {
            this.path = "";
            this.file = "";
            this.full = str;
            this.path = new File(str).getPath();
            this.file = new File(str).getName();
        }

        public ItemFile(String str, String str2) {
            this.full = str2;
            this.path = str2;
            this.file = str;
        }
    }
}
