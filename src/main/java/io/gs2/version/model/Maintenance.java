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

package io.gs2.version.model;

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
public class Maintenance implements IModel, Serializable {
	private String name;
	private String metadata;
	private Boolean stopsAllApis;
	private Long endAt;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Maintenance withName(String name) {
		this.name = name;
		return this;
	}
	public String getMetadata() {
		return metadata;
	}
	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}
	public Maintenance withMetadata(String metadata) {
		this.metadata = metadata;
		return this;
	}
	public Boolean getStopsAllApis() {
		return stopsAllApis;
	}
	public void setStopsAllApis(Boolean stopsAllApis) {
		this.stopsAllApis = stopsAllApis;
	}
	public Maintenance withStopsAllApis(Boolean stopsAllApis) {
		this.stopsAllApis = stopsAllApis;
		return this;
	}
	public Long getEndAt() {
		return endAt;
	}
	public void setEndAt(Long endAt) {
		this.endAt = endAt;
	}
	public Maintenance withEndAt(Long endAt) {
		this.endAt = endAt;
		return this;
	}

    public static Maintenance fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new Maintenance()
            .withName(data.get("name") == null || data.get("name").isNull() ? null : data.get("name").asText())
            .withMetadata(data.get("metadata") == null || data.get("metadata").isNull() ? null : data.get("metadata").asText())
            .withStopsAllApis(data.get("stopsAllApis") == null || data.get("stopsAllApis").isNull() ? null : data.get("stopsAllApis").booleanValue())
            .withEndAt(data.get("endAt") == null || data.get("endAt").isNull() ? null : data.get("endAt").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("name", getName());
                put("metadata", getMetadata());
                put("stopsAllApis", getStopsAllApis());
                put("endAt", getEndAt());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.name == null) ? 0 : this.name.hashCode());
        result = prime * result + ((this.metadata == null) ? 0 : this.metadata.hashCode());
        result = prime * result + ((this.stopsAllApis == null) ? 0 : this.stopsAllApis.hashCode());
        result = prime * result + ((this.endAt == null) ? 0 : this.endAt.hashCode());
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
		Maintenance other = (Maintenance) o;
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
		if (stopsAllApis == null) {
			return other.stopsAllApis == null;
		} else if (!stopsAllApis.equals(other.stopsAllApis)) {
			return false;
		}
		if (endAt == null) {
			return other.endAt == null;
		} else if (!endAt.equals(other.endAt)) {
			return false;
		}
		return true;
	}
}