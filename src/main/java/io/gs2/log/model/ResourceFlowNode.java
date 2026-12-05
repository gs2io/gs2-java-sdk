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

package io.gs2.log.model;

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
public class ResourceFlowNode implements IModel, Serializable {
	private Integer column;
	private String kind;
	private String key;
	public Integer getColumn() {
		return column;
	}
	public void setColumn(Integer column) {
		this.column = column;
	}
	public ResourceFlowNode withColumn(Integer column) {
		this.column = column;
		return this;
	}
	public String getKind() {
		return kind;
	}
	public void setKind(String kind) {
		this.kind = kind;
	}
	public ResourceFlowNode withKind(String kind) {
		this.kind = kind;
		return this;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public ResourceFlowNode withKey(String key) {
		this.key = key;
		return this;
	}

    public static ResourceFlowNode fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new ResourceFlowNode()
            .withColumn(data.get("column") == null || data.get("column").isNull() ? null : data.get("column").intValue())
            .withKind(data.get("kind") == null || data.get("kind").isNull() ? null : data.get("kind").asText())
            .withKey(data.get("key") == null || data.get("key").isNull() ? null : data.get("key").asText());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("column", getColumn());
                put("kind", getKind());
                put("key", getKey());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.column == null) ? 0 : this.column.hashCode());
        result = prime * result + ((this.kind == null) ? 0 : this.kind.hashCode());
        result = prime * result + ((this.key == null) ? 0 : this.key.hashCode());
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
		ResourceFlowNode other = (ResourceFlowNode) o;
		if (column == null) {
			return other.column == null;
		} else if (!column.equals(other.column)) {
			return false;
		}
		if (kind == null) {
			return other.kind == null;
		} else if (!kind.equals(other.kind)) {
			return false;
		}
		if (key == null) {
			return other.key == null;
		} else if (!key.equals(other.key)) {
			return false;
		}
		return true;
	}
}