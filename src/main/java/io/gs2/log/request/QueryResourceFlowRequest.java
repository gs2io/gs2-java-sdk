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

package io.gs2.log.request;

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
public class QueryResourceFlowRequest extends Gs2BasicRequest<QueryResourceFlowRequest> {
    private String namespaceName;
    private Long begin;
    private Long end;
    private String pivotType;
    private String pivotKey;
    private Integer maxNodesPerColumn;
	public String getNamespaceName() {
		return namespaceName;
	}
	public void setNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
	}
	public QueryResourceFlowRequest withNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
		return this;
	}
	public Long getBegin() {
		return begin;
	}
	public void setBegin(Long begin) {
		this.begin = begin;
	}
	public QueryResourceFlowRequest withBegin(Long begin) {
		this.begin = begin;
		return this;
	}
	public Long getEnd() {
		return end;
	}
	public void setEnd(Long end) {
		this.end = end;
	}
	public QueryResourceFlowRequest withEnd(Long end) {
		this.end = end;
		return this;
	}
	public String getPivotType() {
		return pivotType;
	}
	public void setPivotType(String pivotType) {
		this.pivotType = pivotType;
	}
	public QueryResourceFlowRequest withPivotType(String pivotType) {
		this.pivotType = pivotType;
		return this;
	}
	public String getPivotKey() {
		return pivotKey;
	}
	public void setPivotKey(String pivotKey) {
		this.pivotKey = pivotKey;
	}
	public QueryResourceFlowRequest withPivotKey(String pivotKey) {
		this.pivotKey = pivotKey;
		return this;
	}
	public Integer getMaxNodesPerColumn() {
		return maxNodesPerColumn;
	}
	public void setMaxNodesPerColumn(Integer maxNodesPerColumn) {
		this.maxNodesPerColumn = maxNodesPerColumn;
	}
	public QueryResourceFlowRequest withMaxNodesPerColumn(Integer maxNodesPerColumn) {
		this.maxNodesPerColumn = maxNodesPerColumn;
		return this;
	}

    public static QueryResourceFlowRequest fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new QueryResourceFlowRequest()
            .withNamespaceName(data.get("namespaceName") == null || data.get("namespaceName").isNull() ? null : data.get("namespaceName").asText())
            .withBegin(data.get("begin") == null || data.get("begin").isNull() ? null : data.get("begin").longValue())
            .withEnd(data.get("end") == null || data.get("end").isNull() ? null : data.get("end").longValue())
            .withPivotType(data.get("pivotType") == null || data.get("pivotType").isNull() ? null : data.get("pivotType").asText())
            .withPivotKey(data.get("pivotKey") == null || data.get("pivotKey").isNull() ? null : data.get("pivotKey").asText())
            .withMaxNodesPerColumn(data.get("maxNodesPerColumn") == null || data.get("maxNodesPerColumn").isNull() ? null : data.get("maxNodesPerColumn").intValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("namespaceName", getNamespaceName());
                put("begin", getBegin());
                put("end", getEnd());
                put("pivotType", getPivotType());
                put("pivotKey", getPivotKey());
                put("maxNodesPerColumn", getMaxNodesPerColumn());
            }}
        );
    }
}