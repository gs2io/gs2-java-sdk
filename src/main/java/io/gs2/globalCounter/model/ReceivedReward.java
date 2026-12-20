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

package io.gs2.globalCounter.model;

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
public class ReceivedReward implements IModel, Serializable, Comparable<ReceivedReward> {
	private String receivedRewardId;
	private String counterName;
	private String userId;
	private String targetId;
	private Long season;
	private List<Long> receivedThresholds;
	private Long createdAt;
	private Long updatedAt;
	private Long revision;
	public String getReceivedRewardId() {
		return receivedRewardId;
	}
	public void setReceivedRewardId(String receivedRewardId) {
		this.receivedRewardId = receivedRewardId;
	}
	public ReceivedReward withReceivedRewardId(String receivedRewardId) {
		this.receivedRewardId = receivedRewardId;
		return this;
	}
	public String getCounterName() {
		return counterName;
	}
	public void setCounterName(String counterName) {
		this.counterName = counterName;
	}
	public ReceivedReward withCounterName(String counterName) {
		this.counterName = counterName;
		return this;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public ReceivedReward withUserId(String userId) {
		this.userId = userId;
		return this;
	}
	public String getTargetId() {
		return targetId;
	}
	public void setTargetId(String targetId) {
		this.targetId = targetId;
	}
	public ReceivedReward withTargetId(String targetId) {
		this.targetId = targetId;
		return this;
	}
	public Long getSeason() {
		return season;
	}
	public void setSeason(Long season) {
		this.season = season;
	}
	public ReceivedReward withSeason(Long season) {
		this.season = season;
		return this;
	}
	public List<Long> getReceivedThresholds() {
		return receivedThresholds;
	}
	public void setReceivedThresholds(List<Long> receivedThresholds) {
		this.receivedThresholds = receivedThresholds;
	}
	public ReceivedReward withReceivedThresholds(List<Long> receivedThresholds) {
		this.receivedThresholds = receivedThresholds;
		return this;
	}
	public Long getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
	}
	public ReceivedReward withCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
		return this;
	}
	public Long getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(Long updatedAt) {
		this.updatedAt = updatedAt;
	}
	public ReceivedReward withUpdatedAt(Long updatedAt) {
		this.updatedAt = updatedAt;
		return this;
	}
	public Long getRevision() {
		return revision;
	}
	public void setRevision(Long revision) {
		this.revision = revision;
	}
	public ReceivedReward withRevision(Long revision) {
		this.revision = revision;
		return this;
	}

    public static ReceivedReward fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new ReceivedReward()
            .withReceivedRewardId(data.get("receivedRewardId") == null || data.get("receivedRewardId").isNull() ? null : data.get("receivedRewardId").asText())
            .withCounterName(data.get("counterName") == null || data.get("counterName").isNull() ? null : data.get("counterName").asText())
            .withUserId(data.get("userId") == null || data.get("userId").isNull() ? null : data.get("userId").asText())
            .withTargetId(data.get("targetId") == null || data.get("targetId").isNull() ? null : data.get("targetId").asText())
            .withSeason(data.get("season") == null || data.get("season").isNull() ? null : data.get("season").longValue())
            .withReceivedThresholds(data.get("receivedThresholds") == null || data.get("receivedThresholds").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("receivedThresholds").elements(), Spliterator.NONNULL), false).map(item -> {
                    return item.longValue();
                }
            ).collect(Collectors.toList()))
            .withCreatedAt(data.get("createdAt") == null || data.get("createdAt").isNull() ? null : data.get("createdAt").longValue())
            .withUpdatedAt(data.get("updatedAt") == null || data.get("updatedAt").isNull() ? null : data.get("updatedAt").longValue())
            .withRevision(data.get("revision") == null || data.get("revision").isNull() ? null : data.get("revision").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("receivedRewardId", getReceivedRewardId());
                put("counterName", getCounterName());
                put("userId", getUserId());
                put("targetId", getTargetId());
                put("season", getSeason());
                put("receivedThresholds", getReceivedThresholds() == null ? null :
                    getReceivedThresholds().stream().map(item -> {
                        return item;
                    }
                ).collect(Collectors.toList()));
                put("createdAt", getCreatedAt());
                put("updatedAt", getUpdatedAt());
                put("revision", getRevision());
            }}
        );
    }

	@Override
	public int compareTo(ReceivedReward o) {
		return receivedRewardId.compareTo(o.receivedRewardId);
	}

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.receivedRewardId == null) ? 0 : this.receivedRewardId.hashCode());
        result = prime * result + ((this.counterName == null) ? 0 : this.counterName.hashCode());
        result = prime * result + ((this.userId == null) ? 0 : this.userId.hashCode());
        result = prime * result + ((this.targetId == null) ? 0 : this.targetId.hashCode());
        result = prime * result + ((this.season == null) ? 0 : this.season.hashCode());
        result = prime * result + ((this.receivedThresholds == null) ? 0 : this.receivedThresholds.hashCode());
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
		ReceivedReward other = (ReceivedReward) o;
		if (receivedRewardId == null) {
			return other.receivedRewardId == null;
		} else if (!receivedRewardId.equals(other.receivedRewardId)) {
			return false;
		}
		if (counterName == null) {
			return other.counterName == null;
		} else if (!counterName.equals(other.counterName)) {
			return false;
		}
		if (userId == null) {
			return other.userId == null;
		} else if (!userId.equals(other.userId)) {
			return false;
		}
		if (targetId == null) {
			return other.targetId == null;
		} else if (!targetId.equals(other.targetId)) {
			return false;
		}
		if (season == null) {
			return other.season == null;
		} else if (!season.equals(other.season)) {
			return false;
		}
		if (receivedThresholds == null) {
			return other.receivedThresholds == null;
		} else if (!receivedThresholds.equals(other.receivedThresholds)) {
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