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

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class GetCountersRequest extends Gs2BasicRequest<GetCountersRequest> {
    private String namespaceName;
    private String counterName;
    private List<String> targetIds;
    private Long season;
	public String getNamespaceName() {
		return namespaceName;
	}
	public void setNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
	}
	public GetCountersRequest withNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
		return this;
	}
	public String getCounterName() {
		return counterName;
	}
	public void setCounterName(String counterName) {
		this.counterName = counterName;
	}
	public GetCountersRequest withCounterName(String counterName) {
		this.counterName = counterName;
		return this;
	}
	public List<String> getTargetIds() {
		return targetIds;
	}
	public void setTargetIds(List<String> targetIds) {
		this.targetIds = targetIds;
	}
	public GetCountersRequest withTargetIds(List<String> targetIds) {
		this.targetIds = targetIds;
		return this;
	}
	public Long getSeason() {
		return season;
	}
	public void setSeason(Long season) {
		this.season = season;
	}
	public GetCountersRequest withSeason(Long season) {
		this.season = season;
		return this;
	}

    public static GetCountersRequest fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new GetCountersRequest()
            .withNamespaceName(data.get("namespaceName") == null || data.get("namespaceName").isNull() ? null : data.get("namespaceName").asText())
            .withCounterName(data.get("counterName") == null || data.get("counterName").isNull() ? null : data.get("counterName").asText())
            .withTargetIds(data.get("targetIds") == null || data.get("targetIds").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("targetIds").elements(), Spliterator.NONNULL), false).map(item -> {
                    return item.asText();
                }
            ).collect(Collectors.toList()))
            .withSeason(data.get("season") == null || data.get("season").isNull() ? null : data.get("season").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("namespaceName", getNamespaceName());
                put("counterName", getCounterName());
                put("targetIds", getTargetIds() == null ? null :
                    getTargetIds().stream().map(item -> {
                        return item;
                    }
                ).collect(Collectors.toList()));
                put("season", getSeason());
            }}
        );
    }
}