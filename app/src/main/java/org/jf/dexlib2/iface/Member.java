package org.jf.dexlib2.iface;

/* JADX INFO: loaded from: classes.dex */
public interface Member extends Annotatable {
    int getAccessFlags();

    String getDefiningClass();

    String getName();
}
