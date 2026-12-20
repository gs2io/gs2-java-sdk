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
public class CounterReward implements IModel, Serializable {
	private Long threshold;
	private List<AcquireAction> acquireActions;
	private Long minimumContribution;
	public Long getThreshold() {
		return threshold;
	}
	public void setThreshold(Long threshold) {
		this.threshold = threshold;
	}
	public CounterReward withThreshold(Long threshold) {
		this.threshold = threshold;
		return this;
	}
	public List<AcquireAction> getAcquireActions() {
		return acquireActions;
	}
	public void setAcquireActions(List<AcquireAction> acquireActions) {
		this.acquireActions = acquireActions;
	}
	public CounterReward withAcquireActions(List<AcquireAction> acquireActions) {
		this.acquireActions = acquireActions;
		return this;
	}
	public Long getMinimumContribution() {
		return minimumContribution;
	}
	public void setMinimumContribution(Long minimumContribution) {
		this.minimumContribution = minimumContribution;
	}
	public CounterReward withMinimumContribution(Long minimumContribution) {
		this.minimumContribution = minimumContribution;
		return this;
	}

    public static CounterReward fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new CounterReward()
            .withThreshold(data.get("threshold") == null || data.get("threshold").isNull() ? null : data.get("threshold").longValue())
            .withAcquireActions(data.get("acquireActions") == null || data.get("acquireActions").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("acquireActions").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return AcquireAction.fromJson(item);
                }
            ).collect(Collectors.toList()))
            .withMinimumContribution(data.get("minimumContribution") == null || data.get("minimumContribution").isNull() ? null : data.get("minimumContribution").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("threshold", getThreshold());
                put("acquireActions", getAcquireActions() == null ? null :
                    getAcquireActions().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
                put("minimumContribution", getMinimumContribution());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.threshold == null) ? 0 : this.threshold.hashCode());
        result = prime * result + ((this.acquireActions == null) ? 0 : this.acquireActions.hashCode());
        result = prime * result + ((this.minimumContribution == null) ? 0 : this.minimumContribution.hashCode());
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
		CounterReward other = (CounterReward) o;
		if (threshold == null) {
			return other.threshold == null;
		} else if (!threshold.equals(other.threshold)) {
			return false;
		}
		if (acquireActions == null) {
			return other.acquireActions == null;
		} else if (!acquireActions.equals(other.acquireActions)) {
			return false;
		}
		if (minimumContribution == null) {
			return other.minimumContribution == null;
		} else if (!minimumContribution.equals(other.minimumContribution)) {
			return false;
		}
		return true;
	}
}