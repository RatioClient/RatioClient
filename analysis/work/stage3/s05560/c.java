/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment
 *  net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment$Types
 *  net.badlion.clientcommon.type.chat.message.attachments.d
 */
package net.badlion.clientcommon.type.chat.message.attachments;
import mc.*;

import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;
import net.badlion.clientcommon.type.chat.message.attachments.d;

/*
 * Exception performing whole class analysis ignored.
 */
final class c
extends MessageAttachment.Types {
    c(String string2) {
        super(string, n, string2, null);
    }

    public MessageAttachment createMessageAttachment() {
        return new d();
    }
}
