package cc.binmt.signature;

import android.os.FileObserver;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;

/* JADX INFO: compiled from: UnpackerApplication.java */
/* JADX INFO: loaded from: res/sM */
class LocalFileObserver extends FileObserver {
    public String basepath;
    public String destinationpath;

    public LocalFileObserver(String file, String destinationpath) {
        super(file);
        this.basepath = "";
        this.destinationpath = "";
        this.basepath = file;
        this.destinationpath = destinationpath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.nio.channels.FileChannel] */
    /* JADX WARN: Type inference failed for: r0v30 */
    @Override // android.os.FileObserver
    public void onEvent(int event, String path) throws Throwable {
        if (path == null) {
            return;
        }
        if ((event & 32) != 0) {
            System.out.println("unpacker_OPEN_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & 1) != 0) {
            System.out.println("unpacker_ACCESS_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & 4) != 0) {
            System.out.println("unpacker_ATTRIB_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & 16) != 0) {
            System.out.println("unpacker_CLOSE_NOWRITE_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & 8) != 0) {
            System.out.println("unpacker_CLOSE_WRITE_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
            StringBuilder sb = new StringBuilder();
            sb.append(this.basepath);
            sb.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
            sb.append(path);
            FileChannel file = new File(sb.toString());
            if (file.isFile() && file.length() > 6) {
                byte[] bArr = new byte[6];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                String lowerCase = new String(bArr).toLowerCase();
                if (lowerCase.contains("dex") || lowerCase.contains("elf") || lowerCase.contains("pk")) {
                    new File(this.destinationpath).mkdirs();
                    File file2 = new File(this.destinationpath + file.getName());
                    FileChannel channel = null;
                    try {
                        try {
                            try {
                                FileChannel channel2 = new FileInputStream(file).getChannel();
                                try {
                                    channel = new FileOutputStream(file2).getChannel();
                                    channel.transferFrom(channel2, 0L, channel2.size());
                                    if (channel2 != null) {
                                        channel2.close();
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                } catch (FileNotFoundException e3) {
                                    e = e3;
                                    FileChannel fileChannel = channel;
                                    channel = channel2;
                                    file = fileChannel;
                                    e.printStackTrace();
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (file != 0) {
                                        file.close();
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    FileChannel fileChannel2 = channel;
                                    channel = channel2;
                                    file = fileChannel2;
                                    e.printStackTrace();
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (file != 0) {
                                        file.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    FileChannel fileChannel3 = channel;
                                    channel = channel2;
                                    file = fileChannel3;
                                    if (channel != null) {
                                        try {
                                            channel.close();
                                        } catch (IOException e5) {
                                            e5.printStackTrace();
                                            throw th;
                                        }
                                    }
                                    if (file != 0) {
                                        file.close();
                                    }
                                    throw th;
                                }
                            } catch (FileNotFoundException e6) {
                                e = e6;
                                file = 0;
                            } catch (IOException e7) {
                                e = e7;
                                file = 0;
                            } catch (Throwable th2) {
                                th = th2;
                                file = 0;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
            }
        }
        if ((event & 256) != 0) {
            System.out.println("unpacker_CREATE_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & Opcode.JUMBO_OPCODE) != 0) {
            System.out.println("unpacker_DELETE_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & 1024) != 0) {
            System.out.println("unpacker_DELETE_SELF_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & 2) != 0) {
            System.out.println("unpacker_MODIFY_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & 64) != 0) {
            System.out.println("unpacker_MOVED_FROM_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
        if ((event & Opcode.VOLATILE_FIELD_ACCESSOR) != 0) {
            System.out.println("unpacker_MOVED_TO_file:" + this.basepath + InternalZipConstants.ZIP_FILE_SEPARATOR + path);
        }
    }
}
