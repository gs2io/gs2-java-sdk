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

package io.gs2.globalCounter.request;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.control.Gs2BasicRequest;
import io.gs2.globalCounter.model.AcquireAction;
import io.gs2.globalCounter.model.CounterReward;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class UpdateCounterModelMasterRequest extends Gs2BasicRequest<UpdateCounterModelMasterRequest> {
    private String namespaceName;
    private String counterName;
    private String description;
    private String metadata;
    private Long perUserLimit;
    private String scheduleEventId;
    private Integer minimumShardCount;
    private List<CounterReward> rewards;
	public String getNamespaceName() {
		return namespaceName;
	}
	public void setNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
	}
	public UpdateCounterModelMasterRequest withNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
		return this;
	}
	public String getCounterName() {
		return counterName;
	}
	public void setCounterName(String counterName) {
		this.counterName = counterName;
	}
	public UpdateCounterModelMasterRequest withCounterName(String counterName) {
		this.counterName = counterName;
		return this;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public UpdateCounterModelMasterRequest withDescription(String description) {
		this.description = description;
		return this;
	}
	public String getMetadata() {
		return metadata;
	}
	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}
	public UpdateCounterModelMasterRequest withMetadata(String metadata) {
		this.metadata = metadata;
		return this;
	}
	public Long getPerUserLimit() {
		return perUserLimit;
	}
	public void setPerUserLimit(Long perUserLimit) {
		this.perUserLimit = perUserLimit;
	}
	public UpdateCounterModelMasterRequest withPerUserLimit(Long perUserLimit) {
		this.perUserLimit = perUserLimit;
		return this;
	}
	public String getScheduleEventId() {
		return scheduleEventId;
	}
	public void setScheduleEventId(String scheduleEventId) {
		this.scheduleEventId = scheduleEventId;
	}
	public UpdateCounterModelMasterRequest withScheduleEventId(String scheduleEventId) {
		this.scheduleEventId = scheduleEventId;
		return this;
	}
	public Integer getMinimumShardCount() {
		return minimumShardCount;
	}
	public void setMinimumShardCount(Integer minimumShardCount) {
		this.minimumShardCount = minimumShardCount;
	}
	public UpdateCounterModelMasterRequest withMinimumShardCount(Integer minimumShardCount) {
		this.minimumShardCount = minimumShardCount;
		return this;
	}
	public List<CounterReward> getRewards() {
		return rewards;
	}
	public void setRewards(List<CounterReward> rewards) {
		this.rewards = rewards;
	}
	public UpdateCounterModelMasterRequest withRewards(List<CounterReward> rewards) {
		this.rewards = rewards;
		return this;
	}

    public static UpdateCounterModelMasterRequest fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new UpdateCounterModelMasterRequest()
            .withNamespaceName(data.get("namespaceName") == null || data.get("namespaceName").isNull() ? null : data.get("namespaceName").asText())
            .withCounterName(data.get("counterName") == null || data.get("counterName").isNull() ? null : data.get("counterName").asText())
            .withDescription(data.get("description") == null || data.get("description").isNull() ? null : data.get("description").asText())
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
                put("namespaceName", getNamespaceName());
                put("counterName", getCounterName());
                put("description", getDescription());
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
}