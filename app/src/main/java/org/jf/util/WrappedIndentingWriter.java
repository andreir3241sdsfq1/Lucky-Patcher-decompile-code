package org.jf.util;

import com.google.common.collect.C1465;
import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WrappedIndentingWriter extends FilterWriter {
    private int currentIndent;
    private final StringBuilder line;
    private final int maxIndent;
    private final int maxWidth;

    public WrappedIndentingWriter(Writer writer, int i, int i2) {
        super(writer);
        this.currentIndent = 0;
        this.line = new StringBuilder();
        this.maxIndent = i;
        this.maxWidth = i2;
    }

    private int getIndent() {
        int i = this.currentIndent;
        if (i < 0) {
            return 0;
        }
        int i2 = this.maxIndent;
        return i > i2 ? i2 : i;
    }

    private void wrapLine() throws IOException {
        ArrayList arrayListM5259 = C1465.m5259(StringWrapper.wrapStringOnBreaks(this.line.toString(), this.maxWidth));
        ((FilterWriter) this).out.write((String) arrayListM5259.get(0), 0, ((String) arrayListM5259.get(0)).length());
        ((FilterWriter) this).out.write(10);
        StringBuilder sb = this.line;
        sb.replace(0, sb.length(), "");
        writeIndent();
        for (int i = 1; i < arrayListM5259.size(); i++) {
            if (i > 1) {
                write(10);
            }
            write((String) arrayListM5259.get(i));
        }
    }

    private void writeIndent() throws IOException {
        for (int i = 0; i < getIndent(); i++) {
            write(32);
        }
    }

    public void deindent(int i) {
        this.currentIndent -= i;
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        ((FilterWriter) this).out.write(this.line.toString());
        StringBuilder sb = this.line;
        sb.replace(0, sb.length(), "");
    }

    public void indent(int i) {
        this.currentIndent += i;
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i) throws IOException {
        if (i != 10) {
            this.line.append((char) i);
            if (this.line.length() > this.maxWidth) {
                wrapLine();
                return;
            }
            return;
        }
        ((FilterWriter) this).out.write(this.line.toString());
        ((FilterWriter) this).out.write(i);
        StringBuilder sb = this.line;
        sb.replace(0, sb.length(), "");
        writeIndent();
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            write(cArr[i3 + i]);
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            write(str.charAt(i3 + i));
        }
    }
}
