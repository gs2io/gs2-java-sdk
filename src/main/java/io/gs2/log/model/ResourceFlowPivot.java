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
public class ResourceFlowPivot implements IModel, Serializable {
	private String pivotType;
	private String key;
	private Long units;
	public String getPivotType() {
		return pivotType;
	}
	public void setPivotType(String pivotType) {
		this.pivotType = pivotType;
	}
	public ResourceFlowPivot withPivotType(String pivotType) {
		this.pivotType = pivotType;
		return this;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public ResourceFlowPivot withKey(String key) {
		this.key = key;
		return this;
	}
	public Long getUnits() {
		return units;
	}
	public void setUnits(Long units) {
		this.units = units;
	}
	public ResourceFlowPivot withUnits(Long units) {
		this.units = units;
		return this;
	}

    public static ResourceFlowPivot fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new ResourceFlowPivot()
            .withPivotType(data.get("pivotType") == null || data.get("pivotType").isNull() ? null : data.get("pivotType").asText())
            .withKey(data.get("key") == null || data.get("key").isNull() ? null : data.get("key").asText())
            .withUnits(data.get("units") == null || data.get("units").isNull() ? null : data.get("units").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("pivotType", getPivotType());
                put("key", getKey());
                put("units", getUnits());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.pivotType == null) ? 0 : this.pivotType.hashCode());
        result = prime * result + ((this.key == null) ? 0 : this.key.hashCode());
        result = prime * result + ((this.units == null) ? 0 : this.units.hashCode());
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
		ResourceFlowPivot other = (ResourceFlowPivot) o;
		if (pivotType == null) {
			return other.pivotType == null;
		} else if (!pivotType.equals(other.pivotType)) {
			return false;
		}
		if (key == null) {
			return other.key == null;
		} else if (!key.equals(other.key)) {
			return false;
		}
		if (units == null) {
			return other.units == null;
		} else if (!units.equals(other.units)) {
			return false;
		}
		return true;
	}
}