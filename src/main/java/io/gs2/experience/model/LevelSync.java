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

package io.gs2.experience.model;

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
public class LevelSync implements IModel, Serializable, Comparable<LevelSync> {
	private String levelSyncId;
	private String experienceName;
	private String userId;
	private List<String> propertyIds;
	private Integer capacity;
	private Long syncRankValue;
	private Long createdAt;
	private Long updatedAt;
	private Long revision;
	public String getLevelSyncId() {
		return levelSyncId;
	}
	public void setLevelSyncId(String levelSyncId) {
		this.levelSyncId = levelSyncId;
	}
	public LevelSync withLevelSyncId(String levelSyncId) {
		this.levelSyncId = levelSyncId;
		return this;
	}
	public String getExperienceName() {
		return experienceName;
	}
	public void setExperienceName(String experienceName) {
		this.experienceName = experienceName;
	}
	public LevelSync withExperienceName(String experienceName) {
		this.experienceName = experienceName;
		return this;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public LevelSync withUserId(String userId) {
		this.userId = userId;
		return this;
	}
	public List<String> getPropertyIds() {
		return propertyIds;
	}
	public void setPropertyIds(List<String> propertyIds) {
		this.propertyIds = propertyIds;
	}
	public LevelSync withPropertyIds(List<String> propertyIds) {
		this.propertyIds = propertyIds;
		return this;
	}
	public Integer getCapacity() {
		return capacity;
	}
	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}
	public LevelSync withCapacity(Integer capacity) {
		this.capacity = capacity;
		return this;
	}
	public Long getSyncRankValue() {
		return syncRankValue;
	}
	public void setSyncRankValue(Long syncRankValue) {
		this.syncRankValue = syncRankValue;
	}
	public LevelSync withSyncRankValue(Long syncRankValue) {
		this.syncRankValue = syncRankValue;
		return this;
	}
	public Long getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
	}
	public LevelSync withCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
		return this;
	}
	public Long getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(Long updatedAt) {
		this.updatedAt = updatedAt;
	}
	public LevelSync withUpdatedAt(Long updatedAt) {
		this.updatedAt = updatedAt;
		return this;
	}
	public Long getRevision() {
		return revision;
	}
	public void setRevision(Long revision) {
		this.revision = revision;
	}
	public LevelSync withRevision(Long revision) {
		this.revision = revision;
		return this;
	}

    public static LevelSync fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new LevelSync()
            .withLevelSyncId(data.get("levelSyncId") == null || data.get("levelSyncId").isNull() ? null : data.get("levelSyncId").asText())
            .withExperienceName(data.get("experienceName") == null || data.get("experienceName").isNull() ? null : data.get("experienceName").asText())
            .withUserId(data.get("userId") == null || data.get("userId").isNull() ? null : data.get("userId").asText())
            .withPropertyIds(data.get("propertyIds") == null || data.get("propertyIds").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("propertyIds").elements(), Spliterator.NONNULL), false).map(item -> {
                    return item.asText();
                }
            ).collect(Collectors.toList()))
            .withCapacity(data.get("capacity") == null || data.get("capacity").isNull() ? null : data.get("capacity").intValue())
            .withSyncRankValue(data.get("syncRankValue") == null || data.get("syncRankValue").isNull() ? null : data.get("syncRankValue").longValue())
            .withCreatedAt(data.get("createdAt") == null || data.get("createdAt").isNull() ? null : data.get("createdAt").longValue())
            .withUpdatedAt(data.get("updatedAt") == null || data.get("updatedAt").isNull() ? null : data.get("updatedAt").longValue())
            .withRevision(data.get("revision") == null || data.get("revision").isNull() ? null : data.get("revision").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("levelSyncId", getLevelSyncId());
                put("experienceName", getExperienceName());
                put("userId", getUserId());
                put("propertyIds", getPropertyIds() == null ? null :
                    getPropertyIds().stream().map(item -> {
                        return item;
                    }
                ).collect(Collectors.toList()));
                put("capacity", getCapacity());
                put("syncRankValue", getSyncRankValue());
                put("createdAt", getCreatedAt());
                put("updatedAt", getUpdatedAt());
                put("revision", getRevision());
            }}
        );
    }

	@Override
	public int compareTo(LevelSync o) {
		return levelSyncId.compareTo(o.levelSyncId);
	}

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.levelSyncId == null) ? 0 : this.levelSyncId.hashCode());
        result = prime * result + ((this.experienceName == null) ? 0 : this.experienceName.hashCode());
        result = prime * result + ((this.userId == null) ? 0 : this.userId.hashCode());
        result = prime * result + ((this.propertyIds == null) ? 0 : this.propertyIds.hashCode());
        result = prime * result + ((this.capacity == null) ? 0 : this.capacity.hashCode());
        result = prime * result + ((this.syncRankValue == null) ? 0 : this.syncRankValue.hashCode());
        result = prime * result + ((this.createdAt == null) ? 0 : this.createdAt.hashCode());
        result = prime * result + ((this.updatedAt == null) ? 0 : this.updatedAt.hashCode());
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
		LevelSync other = (LevelSync) o;
		if (levelSyncId == null) {
			return other.levelSyncId == null;
		} else if (!levelSyncId.equals(other.levelSyncId)) {
			return false;
		}
		if (experienceName == null) {
			return other.experienceName == null;
		} else if (!experienceName.equals(other.experienceName)) {
			return false;
		}
		if (userId == null) {
			return other.userId == null;
		} else if (!userId.equals(other.userId)) {
			return false;
		}
		if (propertyIds == null) {
			return other.propertyIds == null;
		} else if (!propertyIds.equals(other.propertyIds)) {
			return false;
		}
		if (capacity == null) {
			return other.capacity == null;
		} else if (!capacity.equals(other.capacity)) {
			return false;
		}
		if (syncRankValue == null) {
			return other.syncRankValue == null;
		} else if (!syncRankValue.equals(other.syncRankValue)) {
			return false;
		}
		if (createdAt == null) {
			return other.createdAt == null;
		} else if (!createdAt.equals(other.createdAt)) {
			return false;
		}
		if (updatedAt == null) {
			return other.updatedAt == null;
		} else if (!updatedAt.equals(other.updatedAt)) {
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