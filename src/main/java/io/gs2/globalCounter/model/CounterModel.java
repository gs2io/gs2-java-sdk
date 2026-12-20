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
public class CounterModel implements IModel, Serializable, Comparable<CounterModel> {
	private String counterModelId;
	private String name;
	private String metadata;
	private Long perUserLimit;
	private String scheduleEventId;
	private Integer minimumShardCount;
	private List<CounterReward> rewards;
	public String getCounterModelId() {
		return counterModelId;
	}
	public void setCounterModelId(String counterModelId) {
		this.counterModelId = counterModelId;
	}
	public CounterModel withCounterModelId(String counterModelId) {
		this.counterModelId = counterModelId;
		return this;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public CounterModel withName(String name) {
		this.name = name;
		return this;
	}
	public String getMetadata() {
		return metadata;
	}
	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}
	public CounterModel withMetadata(String metadata) {
		this.metadata = metadata;
		return this;
	}
	public Long getPerUserLimit() {
		return perUserLimit;
	}
	public void setPerUserLimit(Long perUserLimit) {
		this.perUserLimit = perUserLimit;
	}
	public CounterModel withPerUserLimit(Long perUserLimit) {
		this.perUserLimit = perUserLimit;
		return this;
	}
	public String getScheduleEventId() {
		return scheduleEventId;
	}
	public void setScheduleEventId(String scheduleEventId) {
		this.scheduleEventId = scheduleEventId;
	}
	public CounterModel withScheduleEventId(String scheduleEventId) {
		this.scheduleEventId = scheduleEventId;
		return this;
	}
	public Integer getMinimumShardCount() {
		return minimumShardCount;
	}
	public void setMinimumShardCount(Integer minimumShardCount) {
		this.minimumShardCount = minimumShardCount;
	}
	public CounterModel withMinimumShardCount(Integer minimumShardCount) {
		this.minimumShardCount = minimumShardCount;
		return this;
	}
	public List<CounterReward> getRewards() {
		return rewards;
	}
	public void setRewards(List<CounterReward> rewards) {
		this.rewards = rewards;
	}
	public CounterModel withRewards(List<CounterReward> rewards) {
		this.rewards = rewards;
		return this;
	}

    public static CounterModel fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new CounterModel()
            .withCounterModelId(data.get("counterModelId") == null || data.get("counterModelId").isNull() ? null : data.get("counterModelId").asText())
            .withName(data.get("name") == null || data.get("name").isNull() ? null : data.get("name").asText())
            .withMetadata(data.get("metadata") == null || data.get("metadata").isNull() ? null : data.get("metadata").asText())
            .withPerUserLimit(data.get("perUserLimit") == null || data.get("perUserLimit").isNull() ? null : data.get("perUserLimit").longValue())
            .withScheduleEventId(data.get("scheduleEventId") == null || data.get("scheduleEventId").isNull() ? null : data.get("scheduleEventId").asText())
            .withMinimumShardCount(data.get("minimumShardCount") == null || data.get("minimumShardCount").isNull() ? null : data.get("minimumShardCount").intValue())
            .withRewards(data.get("rewards") == null || data.get("rewards").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("rewards").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return CounterReward.fromJson(item);
                }
            ).collect(Collectors.toList()));
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("counterModelId", getCounterModelId());
                put("name", getName());
                put("metadata", getMetadata());
                put("perUserLimit", getPerUserLimit());
                put("scheduleEventId", getScheduleEventId());
                put("minimumShardCount", getMinimumShardCount());
                put("rewards", getRewards() == null ? null :
                    getRewards().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
            }}
        );
    }

	@Override
	public int compareTo(CounterModel o) {
		return counterModelId.compareTo(o.counterModelId);
	}

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.counterModelId == null) ? 0 : this.counterModelId.hashCode());
        result = prime * result + ((this.name == null) ? 0 : this.name.hashCode());
        result = prime * result + ((this.metadata == null) ? 0 : this.metadata.hashCode());
        result = prime * result + ((this.perUserLimit == null) ? 0 : this.perUserLimit.hashCode());
        result = prime * result + ((this.scheduleEventId == null) ? 0 : this.scheduleEventId.hashCode());
        result = prime * result + ((this.minimumShardCount == null) ? 0 : this.minimumShardCount.hashCode());
        result = prime * result + ((this.rewards == null) ? 0 : this.rewards.hashCode());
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
		CounterModel other = (CounterModel) o;
		if (counterModelId == null) {
			return other.counterModelId == null;
		} else if (!counterModelId.equals(other.counterModelId)) {
			return false;
		}
		if (name == null) {
			return other.name == null;
		} else if (!name.equals(other.name)) {
			return false;
		}
		if (metadata == null) {
			return other.metadata == null;
		} else if (!metadata.equals(other.metadata)) {
			return false;
		}
		if (perUserLimit == null) {
			return other.perUserLimit == null;
		} else if (!perUserLimit.equals(other.perUserLimit)) {
			return false;
		}
		if (scheduleEventId == null) {
			return other.scheduleEventId == null;
		} else if (!scheduleEventId.equals(other.scheduleEventId)) {
			return false;
		}
		if (minimumShardCount == null) {
			return other.minimumShardCount == null;
		} else if (!minimumShardCount.equals(other.minimumShardCount)) {
			return false;
		}
		if (rewards == null) {
			return other.rewards == null;
		} else if (!rewards.equals(other.rewards)) {
			return false;
		}
		return true;
	}
}