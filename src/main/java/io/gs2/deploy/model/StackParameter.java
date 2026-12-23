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

package io.gs2.deploy.model;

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
public class StackParameter implements IModel, Serializable {
	private String name;
	private String value;
	private Boolean usePreviousValue;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public StackParameter withName(String name) {
		this.name = name;
		return this;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public StackParameter withValue(String value) {
		this.value = value;
		return this;
	}
	public Boolean getUsePreviousValue() {
		return usePreviousValue;
	}
	public void setUsePreviousValue(Boolean usePreviousValue) {
		this.usePreviousValue = usePreviousValue;
	}
	public StackParameter withUsePreviousValue(Boolean usePreviousValue) {
		this.usePreviousValue = usePreviousValue;
		return this;
	}

    public static StackParameter fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new StackParameter()
            .withName(data.get("name") == null || data.get("name").isNull() ? null : data.get("name").asText())
            .withValue(data.get("value") == null || data.get("value").isNull() ? null : data.get("value").asText())
            .withUsePreviousValue(data.get("usePreviousValue") == null || data.get("usePreviousValue").isNull() ? null : data.get("usePreviousValue").booleanValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("name", getName());
                put("value", getValue());
                put("usePreviousValue", getUsePreviousValue());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.name == null) ? 0 : this.name.hashCode());
        result = prime * result + ((this.value == null) ? 0 : this.value.hashCode());
        result = prime * result + ((this.usePreviousValue == null) ? 0 : this.usePreviousValue.hashCode());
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
		StackParameter other = (StackParameter) o;
		if (name == null) {
			return other.name == null;
		} else if (!name.equals(other.name)) {
			return false;
		}
		if (value == null) {
			return other.value == null;
		} else if (!value.equals(other.value)) {
			return false;
		}
		if (usePreviousValue == null) {
			return other.usePreviousValue == null;
		} else if (!usePreviousValue.equals(other.usePreviousValue)) {
			return false;
		}
		return true;
	}
}