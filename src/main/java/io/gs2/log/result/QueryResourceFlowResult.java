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

package io.gs2.log.result;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.model.*;
import io.gs2.log.model.*;
import io.gs2.log.model.ResourceFlowNode;
import io.gs2.log.model.ResourceFlowLink;
import io.gs2.log.model.ResourceFlowTrigger;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class QueryResourceFlowResult implements IResult, Serializable {
    private List<ResourceFlowNode> nodes;
    private List<ResourceFlowLink> links;
    private List<ResourceFlowTrigger> triggers;
    private Double acquired;
    private Double consumed;
    private Long units;

	public List<ResourceFlowNode> getNodes() {
		return nodes;
	}

	public void setNodes(List<ResourceFlowNode> nodes) {
		this.nodes = nodes;
	}

	public QueryResourceFlowResult withNodes(List<ResourceFlowNode> nodes) {
		this.nodes = nodes;
		return this;
	}

	public List<ResourceFlowLink> getLinks() {
		return links;
	}

	public void setLinks(List<ResourceFlowLink> links) {
		this.links = links;
	}

	public QueryResourceFlowResult withLinks(List<ResourceFlowLink> links) {
		this.links = links;
		return this;
	}

	public List<ResourceFlowTrigger> getTriggers() {
		return triggers;
	}

	public void setTriggers(List<ResourceFlowTrigger> triggers) {
		this.triggers = triggers;
	}

	public QueryResourceFlowResult withTriggers(List<ResourceFlowTrigger> triggers) {
		this.triggers = triggers;
		return this;
	}

	public Double getAcquired() {
		return acquired;
	}

	public void setAcquired(Double acquired) {
		this.acquired = acquired;
	}

	public QueryResourceFlowResult withAcquired(Double acquired) {
		this.acquired = acquired;
		return this;
	}

	public Double getConsumed() {
		return consumed;
	}

	public void setConsumed(Double consumed) {
		this.consumed = consumed;
	}

	public QueryResourceFlowResult withConsumed(Double consumed) {
		this.consumed = consumed;
		return this;
	}

	public Long getUnits() {
		return units;
	}

	public void setUnits(Long units) {
		this.units = units;
	}

	public QueryResourceFlowResult withUnits(Long units) {
		this.units = units;
		return this;
	}

    public static QueryResourceFlowResult fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new QueryResourceFlowResult()
            .withNodes(data.get("nodes") == null || data.get("nodes").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("nodes").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return ResourceFlowNode.fromJson(item);
                }
            ).collect(Collectors.toList()))
            .withLinks(data.get("links") == null || data.get("links").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("links").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return ResourceFlowLink.fromJson(item);
                }
            ).collect(Collectors.toList()))
            .withTriggers(data.get("triggers") == null || data.get("triggers").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("triggers").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return ResourceFlowTrigger.fromJson(item);
                }
            ).collect(Collectors.toList()))
            .withAcquired(data.get("acquired") == null || data.get("acquired").isNull() ? null : data.get("acquired").doubleValue())
            .withConsumed(data.get("consumed") == null || data.get("consumed").isNull() ? null : data.get("consumed").doubleValue())
            .withUnits(data.get("units") == null || data.get("units").isNull() ? null : data.get("units").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("nodes", getNodes() == null ? null :
                    getNodes().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
                put("links", getLinks() == null ? null :
                    getLinks().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
                put("triggers", getTriggers() == null ? null :
                    getTriggers().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
                put("acquired", getAcquired());
                put("consumed", getConsumed());
                put("units", getUnits());
            }}
        );
    }
}