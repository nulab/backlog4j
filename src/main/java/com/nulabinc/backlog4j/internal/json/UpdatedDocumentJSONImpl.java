package com.nulabinc.backlog4j.internal.json;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.nulabinc.backlog4j.UpdateDocumentContentResponse;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdatedDocumentJSONImpl extends DocumentJSONImpl implements UpdateDocumentContentResponse {

    private Long createdUserId;
    private Long updatedUserId;
    private String code;
    @JsonProperty("markdownIsFallback")
    private boolean markdownIsFallback;

    @Override
    public Long getCreatedUserId() {
        return createdUserId;
    }

    @Override
    public Long getUpdatedUserId() {
        return updatedUserId;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    @JsonProperty("markdownIsFallback")
    public boolean isMarkdownFallback() {
        return markdownIsFallback;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        UpdatedDocumentJSONImpl other = (UpdatedDocumentJSONImpl) obj;
        return Objects.equals(createdUserId, other.createdUserId)
                && Objects.equals(updatedUserId, other.updatedUserId)
                && Objects.equals(code, other.code)
                && markdownIsFallback == other.markdownIsFallback;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), createdUserId, updatedUserId, code, markdownIsFallback);
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .appendSuper(super.toString())
                .append("createdUserId", createdUserId)
                .append("updatedUserId", updatedUserId)
                .append("code", code)
                .append("markdownIsFallback", markdownIsFallback)
                .toString();
    }
}
