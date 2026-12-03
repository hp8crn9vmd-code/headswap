package com.drivestream.lab;
/** USB outer header written separately, followed by bounded body chunks.
 * Independently adapted from HeadSwap StreamTransport/Wire.writeSequence (GPL-3.0). */
final class UsbWritePlan {
    static final int CHUNK=16384;
    static int next(int length,int offset){
        if(length<9||length>1048584||offset<0||offset>=length)
            throw new IllegalArgumentException("USB envelope extent");
        return offset<8?8-offset:Math.min(CHUNK,length-offset);
    }
}
