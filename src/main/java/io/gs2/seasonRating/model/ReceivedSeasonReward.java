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

package io.gs2.seasonRating.model;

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
public class ReceivedSeasonReward implements IModel, Serializable, Comparable<ReceivedSeasonReward> {
	private String receivedSeasonRewardId;
	private String seasonName;
	private String userId;
	private Long receivedAt;
	private Long revision;
	public String getReceivedSeasonRewardId() {
		return receivedSeasonRewardId;
	}
	public void setReceivedSeasonRewardId(String receivedSeasonRewardId) {
		this.receivedSeasonRewardId = receivedSeasonRewardId;
	}
	public ReceivedSeasonReward withReceivedSeasonRewardId(String receivedSeasonRewardId) {
		this.receivedSeasonRewardId = receivedSeasonRewardId;
		return this;
	}
	public String getSeasonName() {
		return seasonName;
	}
	public void setSeasonName(String seasonName) {
		this.seasonName = seasonName;
	}
	public ReceivedSeasonReward withSeasonName(String seasonName) {
		this.seasonName = seasonName;
		return this;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public ReceivedSeasonReward withUserId(String userId) {
		this.userId = userId;
		return this;
	}
	public Long getReceivedAt() {
		return receivedAt;
	}
	public void setReceivedAt(Long receivedAt) {
		this.receivedAt = receivedAt;
	}
	public ReceivedSeasonReward withReceivedAt(Long receivedAt) {
		this.receivedAt = receivedAt;
		return this;
	}
	public Long getRevision() {
		return revision;
	}
	public void setRevision(Long revision) {
		this.revision = revision;
	}
	public ReceivedSeasonReward withRevision(Long revision) {
		this.revision = revision;
		return this;
	}

    public static ReceivedSeasonReward fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new ReceivedSeasonReward()
            .withReceivedSeasonRewardId(data.get("receivedSeasonRewardId") == null || data.get("receivedSeasonRewardId").isNull() ? null : data.get("receivedSeasonRewardId").asText())
            .withSeasonName(data.get("seasonName") == null || data.get("seasonName").isNull() ? null : data.get("seasonName").asText())
            .withUserId(data.get("userId") == null || data.get("userId").isNull() ? null : data.get("userId").asText())
            .withReceivedAt(data.get("receivedAt") == null || data.get("receivedAt").isNull() ? null : data.get("receivedAt").longValue())
            .withRevision(data.get("revision") == null || data.get("revision").isNull() ? null : data.get("revision").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("receivedSeasonRewardId", getReceivedSeasonRewardId());
                put("seasonName", getSeasonName());
                put("userId", getUserId());
                put("receivedAt", getReceivedAt());
                put("revision", getRevision());
            }}
        );
    }

	@Override
	public int compareTo(ReceivedSeasonReward o) {
		return receivedSeasonRewardId.compareTo(o.receivedSeasonRewardId);
	}

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.receivedSeasonRewardId == null) ? 0 : this.receivedSeasonRewardId.hashCode());
        result = prime * result + ((this.seasonName == null) ? 0 : this.seasonName.hashCode());
        result = prime * result + ((this.userId == null) ? 0 : this.userId.hashCode());
        result = prime * result + ((this.receivedAt == null) ? 0 : this.receivedAt.hashCode());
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
		ReceivedSeasonReward other = (ReceivedSeasonReward) o;
		if (receivedSeasonRewardId == null) {
			return other.receivedSeasonRewardId == null;
		} else if (!receivedSeasonRewardId.equals(other.receivedSeasonRewardId)) {
			return false;
		}
		if (seasonName == null) {
			return other.seasonName == null;
		} else if (!seasonName.equals(other.seasonName)) {
			return false;
		}
		if (userId == null) {
			return other.userId == null;
		} else if (!userId.equals(other.userId)) {
			return false;
		}
		if (receivedAt == null) {
			return other.receivedAt == null;
		} else if (!receivedAt.equals(other.receivedAt)) {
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