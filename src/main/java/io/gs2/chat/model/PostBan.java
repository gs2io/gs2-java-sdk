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

package io.gs2.chat.model;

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
public class PostBan implements IModel, Serializable, Comparable<PostBan> {
	private String postBanId;
	private String name;
	private String userId;
	private String roomName;
	private String reason;
	private Long releaseAt;
	private Long createdAt;
	private Long revision;
	public String getPostBanId() {
		return postBanId;
	}
	public void setPostBanId(String postBanId) {
		this.postBanId = postBanId;
	}
	public PostBan withPostBanId(String postBanId) {
		this.postBanId = postBanId;
		return this;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public PostBan withName(String name) {
		this.name = name;
		return this;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public PostBan withUserId(String userId) {
		this.userId = userId;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}
	public PostBan withRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public PostBan withReason(String reason) {
		this.reason = reason;
		return this;
	}
	public Long getReleaseAt() {
		return releaseAt;
	}
	public void setReleaseAt(Long releaseAt) {
		this.releaseAt = releaseAt;
	}
	public PostBan withReleaseAt(Long releaseAt) {
		this.releaseAt = releaseAt;
		return this;
	}
	public Long getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
	}
	public PostBan withCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
		return this;
	}
	public Long getRevision() {
		return revision;
	}
	public void setRevision(Long revision) {
		this.revision = revision;
	}
	public PostBan withRevision(Long revision) {
		this.revision = revision;
		return this;
	}

    public static PostBan fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new PostBan()
            .withPostBanId(data.get("postBanId") == null || data.get("postBanId").isNull() ? null : data.get("postBanId").asText())
            .withName(data.get("name") == null || data.get("name").isNull() ? null : data.get("name").asText())
            .withUserId(data.get("userId") == null || data.get("userId").isNull() ? null : data.get("userId").asText())
            .withRoomName(data.get("roomName") == null || data.get("roomName").isNull() ? null : data.get("roomName").asText())
            .withReason(data.get("reason") == null || data.get("reason").isNull() ? null : data.get("reason").asText())
            .withReleaseAt(data.get("releaseAt") == null || data.get("releaseAt").isNull() ? null : data.get("releaseAt").longValue())
            .withCreatedAt(data.get("createdAt") == null || data.get("createdAt").isNull() ? null : data.get("createdAt").longValue())
            .withRevision(data.get("revision") == null || data.get("revision").isNull() ? null : data.get("revision").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("postBanId", getPostBanId());
                put("name", getName());
                put("userId", getUserId());
                put("roomName", getRoomName());
                put("reason", getReason());
                put("releaseAt", getReleaseAt());
                put("createdAt", getCreatedAt());
                put("revision", getRevision());
            }}
        );
    }

	@Override
	public int compareTo(PostBan o) {
		return postBanId.compareTo(o.postBanId);
	}

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.postBanId == null) ? 0 : this.postBanId.hashCode());
        result = prime * result + ((this.name == null) ? 0 : this.name.hashCode());
        result = prime * result + ((this.userId == null) ? 0 : this.userId.hashCode());
        result = prime * result + ((this.roomName == null) ? 0 : this.roomName.hashCode());
        result = prime * result + ((this.reason == null) ? 0 : this.reason.hashCode());
        result = prime * result + ((this.releaseAt == null) ? 0 : this.releaseAt.hashCode());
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
		PostBan other = (PostBan) o;
		if (postBanId == null) {
			return other.postBanId == null;
		} else if (!postBanId.equals(other.postBanId)) {
			return false;
		}
		if (name == null) {
			return other.name == null;
		} else if (!name.equals(other.name)) {
			return false;
		}
		if (userId == null) {
			return other.userId == null;
		} else if (!userId.equals(other.userId)) {
			return false;
		}
		if (roomName == null) {
			return other.roomName == null;
		} else if (!roomName.equals(other.roomName)) {
			return false;
		}
		if (reason == null) {
			return other.reason == null;
		} else if (!reason.equals(other.reason)) {
			return false;
		}
		if (releaseAt == null) {
			return other.releaseAt == null;
		} else if (!releaseAt.equals(other.releaseAt)) {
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