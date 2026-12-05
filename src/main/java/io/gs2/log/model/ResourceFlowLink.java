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
public class ResourceFlowLink implements IModel, Serializable {
	private Integer source;
	private Integer target;
	private Double value;
	private Long units;
	private Double amount;
	public Integer getSource() {
		return source;
	}
	public void setSource(Integer source) {
		this.source = source;
	}
	public ResourceFlowLink withSource(Integer source) {
		this.source = source;
		return this;
	}
	public Integer getTarget() {
		return target;
	}
	public void setTarget(Integer target) {
		this.target = target;
	}
	public ResourceFlowLink withTarget(Integer target) {
		this.target = target;
		return this;
	}
	public Double getValue() {
		return value;
	}
	public void setValue(Double value) {
		this.value = value;
	}
	public ResourceFlowLink withValue(Double value) {
		this.value = value;
		return this;
	}
	public Long getUnits() {
		return units;
	}
	public void setUnits(Long units) {
		this.units = units;
	}
	public ResourceFlowLink withUnits(Long units) {
		this.units = units;
		return this;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public ResourceFlowLink withAmount(Double amount) {
		this.amount = amount;
		return this;
	}

    public static ResourceFlowLink fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new ResourceFlowLink()
            .withSource(data.get("source") == null || data.get("source").isNull() ? null : data.get("source").intValue())
            .withTarget(data.get("target") == null || data.get("target").isNull() ? null : data.get("target").intValue())
            .withValue(data.get("value") == null || data.get("value").isNull() ? null : data.get("value").doubleValue())
            .withUnits(data.get("units") == null || data.get("units").isNull() ? null : data.get("units").longValue())
            .withAmount(data.get("amount") == null || data.get("amount").isNull() ? null : data.get("amount").doubleValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("source", getSource());
                put("target", getTarget());
                put("value", getValue());
                put("units", getUnits());
                put("amount", getAmount());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.source == null) ? 0 : this.source.hashCode());
        result = prime * result + ((this.target == null) ? 0 : this.target.hashCode());
        result = prime * result + ((this.value == null) ? 0 : this.value.hashCode());
        result = prime * result + ((this.units == null) ? 0 : this.units.hashCode());
        result = prime * result + ((this.amount == null) ? 0 : this.amount.hashCode());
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
		ResourceFlowLink other = (ResourceFlowLink) o;
		if (source == null) {
			return other.source == null;
		} else if (!source.equals(other.source)) {
			return false;
		}
		if (target == null) {
			return other.target == null;
		} else if (!target.equals(other.target)) {
			return false;
		}
		if (value == null) {
			return other.value == null;
		} else if (!value.equals(other.value)) {
			return false;
		}
		if (units == null) {
			return other.units == null;
		} else if (!units.equals(other.units)) {
			return false;
		}
		if (amount == null) {
			return other.amount == null;
		} else if (!amount.equals(other.amount)) {
			return false;
		}
		return true;
	}
}