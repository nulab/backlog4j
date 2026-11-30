package com.nulabinc.backlog4j;

import java.util.Date;

/** The document returned by a document update. */
public interface UpdatedDocument {

    String getId();

    long getProjectId();

    String getTitle();

    /** @return the serialized ProseMirror JSON, or null if absent */
    String getJson();

    /** @return the normalized Pandoc Markdown, fallback text, or null if absent */
    String getPlain();

    long getStatusId();

    /** @return the document emoji, or null if absent */
    String getEmoji();

    /** @return the creator's ID, or null if absent */
    Long getCreatedUserId();

    Date getCreated();

    /** @return the last updater's ID, or null if absent */
    Long getUpdatedUserId();

    Date getUpdated();
}
