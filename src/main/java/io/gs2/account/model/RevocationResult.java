/*
 * Copyright 2016 Game Server Services, Inc. or its affiliates. All Rights
 * Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License").
 * You may not use this file except in compliance with the License.
 * A copy of the License is located at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * or in the "license" file accompanying this file. This file is distributed
 * on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
 * express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */

package io.gs2.account.model;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.model.IModel;


@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class RevocationResult implements IModel, Serializable, Comparable<RevocationResult> {
	private String revocationResultId;
	private String scheduleKey;
	private String userId;
	private Integer type;
	private String trigger;
	private String status;
	private String reason;
	private Integer attempts;
	private Long requestedAt;
	private Long createdAt;
	private Long revision;
	public String getRevocationResultId() {
		return revocationResultId;
	}
	public void setRevocationResultId(String revocationResultId) {
		this.revocationResultId = revocationResultId;
	}
	public RevocationResult withRevocationResultId(String revocationResultId) {
		this.revocationResultId = revocationResultId;
		return this;
	}
	public String getScheduleKey() {
		return scheduleKey;
	}
	public void setScheduleKey(String scheduleKey) {
		this.scheduleKey = scheduleKey;
	}
	public RevocationResult withScheduleKey(String scheduleKey) {
		this.scheduleKey = scheduleKey;
		return this;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public RevocationResult withUserId(String userId) {
		this.userId = userId;
		return this;
	}
	public Integer getType() {
		return type;
	}
	public void setType(Integer type) {
		this.type = type;
	}
	public RevocationResult withType(Integer type) {
		this.type = type;
		return this;
	}
	public String getTrigger() {
		return trigger;
	}
	public void setTrigger(String trigger) {
		this.trigger = trigger;
	}
	public RevocationResult withTrigger(String trigger) {
		this.trigger = trigger;
		return this;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public RevocationResult withStatus(String status) {
		this.status = status;
		return this;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public RevocationResult withReason(String reason) {
		this.reason = reason;
		return this;
	}
	public Integer getAttempts() {
		return attempts;
	}
	public void setAttempts(Integer attempts) {
		this.attempts = attempts;
	}
	public RevocationResult withAttempts(Integer attempts) {
		this.attempts = attempts;
		return this;
	}
	public Long getRequestedAt() {
		return requestedAt;
	}
	public void setRequestedAt(Long requestedAt) {
		this.requestedAt = requestedAt;
	}
	public RevocationResult withRequestedAt(Long requestedAt) {
		this.requestedAt = requestedAt;
		return this;
	}
	public Long getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
	}
	public RevocationResult withCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
		return this;
	}
	public Long getRevision() {
		return revision;
	}
	public void setRevision(Long revision) {
		this.revision = revision;
	}
	public RevocationResult withRevision(Long revision) {
		this.revision = revision;
		return this;
	}

    public static RevocationResult fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new RevocationResult()
            .withRevocationResultId(data.get("revocationResultId") == null || data.get("revocationResultId").isNull() ? null : data.get("revocationResultId").asText())
            .withScheduleKey(data.get("scheduleKey") == null || data.get("scheduleKey").isNull() ? null : data.get("scheduleKey").asText())
            .withUserId(data.get("userId") == null || data.get("userId").isNull() ? null : data.get("userId").asText())
            .withType(data.get("type") == null || data.get("type").isNull() ? null : data.get("type").intValue())
            .withTrigger(data.get("trigger") == null || data.get("trigger").isNull() ? null : data.get("trigger").asText())
            .withStatus(data.get("status") == null || data.get("status").isNull() ? null : data.get("status").asText())
            .withReason(data.get("reason") == null || data.get("reason").isNull() ? null : data.get("reason").asText())
            .withAttempts(data.get("attempts") == null || data.get("attempts").isNull() ? null : data.get("attempts").intValue())
            .withRequestedAt(data.get("requestedAt") == null || data.get("requestedAt").isNull() ? null : data.get("requestedAt").longValue())
            .withCreatedAt(data.get("createdAt") == null || data.get("createdAt").isNull() ? null : data.get("createdAt").longValue())
            .withRevision(data.get("revision") == null || data.get("revision").isNull() ? null : data.get("revision").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("revocationResultId", getRevocationResultId());
                put("scheduleKey", getScheduleKey());
                put("userId", getUserId());
                put("type", getType());
                put("trigger", getTrigger());
                put("status", getStatus());
                put("reason", getReason());
                put("attempts", getAttempts());
                put("requestedAt", getRequestedAt());
                put("createdAt", getCreatedAt());
                put("revision", getRevision());
            }}
        );
    }

	@Override
	public int compareTo(RevocationResult o) {
		return revocationResultId.compareTo(o.revocationResultId);
	}

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.revocationResultId == null) ? 0 : this.revocationResultId.hashCode());
        result = prime * result + ((this.scheduleKey == null) ? 0 : this.scheduleKey.hashCode());
        result = prime * result + ((this.userId == null) ? 0 : this.userId.hashCode());
        result = prime * result + ((this.type == null) ? 0 : this.type.hashCode());
        result = prime * result + ((this.trigger == null) ? 0 : this.trigger.hashCode());
        result = prime * result + ((this.status == null) ? 0 : this.status.hashCode());
        result = prime * result + ((this.reason == null) ? 0 : this.reason.hashCode());
        result = prime * result + ((this.attempts == null) ? 0 : this.attempts.hashCode());
        result = prime * result + ((this.requestedAt == null) ? 0 : this.requestedAt.hashCode());
        result = prime * result + ((this.createdAt == null) ? 0 : this.createdAt.hashCode());
        result = prime * result + ((this.revision == null) ? 0 : this.revision.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null)
			return false;
		if (getClass() != o.getClass())
			return false;
		RevocationResult other = (RevocationResult) o;
		if (revocationResultId == null) {
			return other.revocationResultId == null;
		} else if (!revocationResultId.equals(other.revocationResultId)) {
			return false;
		}
		if (scheduleKey == null) {
			return other.scheduleKey == null;
		} else if (!scheduleKey.equals(other.scheduleKey)) {
			return false;
		}
		if (userId == null) {
			return other.userId == null;
		} else if (!userId.equals(other.userId)) {
			return false;
		}
		if (type == null) {
			return other.type == null;
		} else if (!type.equals(other.type)) {
			return false;
		}
		if (trigger == null) {
			return other.trigger == null;
		} else if (!trigger.equals(other.trigger)) {
			return false;
		}
		if (status == null) {
			return other.status == null;
		} else if (!status.equals(other.status)) {
			return false;
		}
		if (reason == null) {
			return other.reason == null;
		} else if (!reason.equals(other.reason)) {
			return false;
		}
		if (attempts == null) {
			return other.attempts == null;
		} else if (!attempts.equals(other.attempts)) {
			return false;
		}
		if (requestedAt == null) {
			return other.requestedAt == null;
		} else if (!requestedAt.equals(other.requestedAt)) {
			return false;
		}
		if (createdAt == null) {
			return other.createdAt == null;
		} else if (!createdAt.equals(other.createdAt)) {
			return false;
		}
		if (revision == null) {
			return other.revision == null;
		} else if (!revision.equals(other.revision)) {
			return false;
		}
		return true;
	}
}