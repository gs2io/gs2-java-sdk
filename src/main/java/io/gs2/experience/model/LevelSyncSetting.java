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

package io.gs2.experience.model;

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
public class LevelSyncSetting implements IModel, Serializable {
	private Integer sourceCount;
	private Integer initialCapacity;
	private Integer maxCapacity;
	private String exceedRankCap;
	public Integer getSourceCount() {
		return sourceCount;
	}
	public void setSourceCount(Integer sourceCount) {
		this.sourceCount = sourceCount;
	}
	public LevelSyncSetting withSourceCount(Integer sourceCount) {
		this.sourceCount = sourceCount;
		return this;
	}
	public Integer getInitialCapacity() {
		return initialCapacity;
	}
	public void setInitialCapacity(Integer initialCapacity) {
		this.initialCapacity = initialCapacity;
	}
	public LevelSyncSetting withInitialCapacity(Integer initialCapacity) {
		this.initialCapacity = initialCapacity;
		return this;
	}
	public Integer getMaxCapacity() {
		return maxCapacity;
	}
	public void setMaxCapacity(Integer maxCapacity) {
		this.maxCapacity = maxCapacity;
	}
	public LevelSyncSetting withMaxCapacity(Integer maxCapacity) {
		this.maxCapacity = maxCapacity;
		return this;
	}
	public String getExceedRankCap() {
		return exceedRankCap;
	}
	public void setExceedRankCap(String exceedRankCap) {
		this.exceedRankCap = exceedRankCap;
	}
	public LevelSyncSetting withExceedRankCap(String exceedRankCap) {
		this.exceedRankCap = exceedRankCap;
		return this;
	}

    public static LevelSyncSetting fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new LevelSyncSetting()
            .withSourceCount(data.get("sourceCount") == null || data.get("sourceCount").isNull() ? null : data.get("sourceCount").intValue())
            .withInitialCapacity(data.get("initialCapacity") == null || data.get("initialCapacity").isNull() ? null : data.get("initialCapacity").intValue())
            .withMaxCapacity(data.get("maxCapacity") == null || data.get("maxCapacity").isNull() ? null : data.get("maxCapacity").intValue())
            .withExceedRankCap(data.get("exceedRankCap") == null || data.get("exceedRankCap").isNull() ? null : data.get("exceedRankCap").asText());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("sourceCount", getSourceCount());
                put("initialCapacity", getInitialCapacity());
                put("maxCapacity", getMaxCapacity());
                put("exceedRankCap", getExceedRankCap());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.sourceCount == null) ? 0 : this.sourceCount.hashCode());
        result = prime * result + ((this.initialCapacity == null) ? 0 : this.initialCapacity.hashCode());
        result = prime * result + ((this.maxCapacity == null) ? 0 : this.maxCapacity.hashCode());
        result = prime * result + ((this.exceedRankCap == null) ? 0 : this.exceedRankCap.hashCode());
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
		LevelSyncSetting other = (LevelSyncSetting) o;
		if (sourceCount == null) {
			return other.sourceCount == null;
		} else if (!sourceCount.equals(other.sourceCount)) {
			return false;
		}
		if (initialCapacity == null) {
			return other.initialCapacity == null;
		} else if (!initialCapacity.equals(other.initialCapacity)) {
			return false;
		}
		if (maxCapacity == null) {
			return other.maxCapacity == null;
		} else if (!maxCapacity.equals(other.maxCapacity)) {
			return false;
		}
		if (exceedRankCap == null) {
			return other.exceedRankCap == null;
		} else if (!exceedRankCap.equals(other.exceedRankCap)) {
			return false;
		}
		return true;
	}
}