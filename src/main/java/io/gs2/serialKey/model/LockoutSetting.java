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

package io.gs2.serialKey.model;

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
public class LockoutSetting implements IModel, Serializable {
	private Integer maxFailedAttempts;
	private Integer countingPeriodMinutes;
	private Integer lockoutMinutes;
	public Integer getMaxFailedAttempts() {
		return maxFailedAttempts;
	}
	public void setMaxFailedAttempts(Integer maxFailedAttempts) {
		this.maxFailedAttempts = maxFailedAttempts;
	}
	public LockoutSetting withMaxFailedAttempts(Integer maxFailedAttempts) {
		this.maxFailedAttempts = maxFailedAttempts;
		return this;
	}
	public Integer getCountingPeriodMinutes() {
		return countingPeriodMinutes;
	}
	public void setCountingPeriodMinutes(Integer countingPeriodMinutes) {
		this.countingPeriodMinutes = countingPeriodMinutes;
	}
	public LockoutSetting withCountingPeriodMinutes(Integer countingPeriodMinutes) {
		this.countingPeriodMinutes = countingPeriodMinutes;
		return this;
	}
	public Integer getLockoutMinutes() {
		return lockoutMinutes;
	}
	public void setLockoutMinutes(Integer lockoutMinutes) {
		this.lockoutMinutes = lockoutMinutes;
	}
	public LockoutSetting withLockoutMinutes(Integer lockoutMinutes) {
		this.lockoutMinutes = lockoutMinutes;
		return this;
	}

    public static LockoutSetting fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new LockoutSetting()
            .withMaxFailedAttempts(data.get("maxFailedAttempts") == null || data.get("maxFailedAttempts").isNull() ? null : data.get("maxFailedAttempts").intValue())
            .withCountingPeriodMinutes(data.get("countingPeriodMinutes") == null || data.get("countingPeriodMinutes").isNull() ? null : data.get("countingPeriodMinutes").intValue())
            .withLockoutMinutes(data.get("lockoutMinutes") == null || data.get("lockoutMinutes").isNull() ? null : data.get("lockoutMinutes").intValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("maxFailedAttempts", getMaxFailedAttempts());
                put("countingPeriodMinutes", getCountingPeriodMinutes());
                put("lockoutMinutes", getLockoutMinutes());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.maxFailedAttempts == null) ? 0 : this.maxFailedAttempts.hashCode());
        result = prime * result + ((this.countingPeriodMinutes == null) ? 0 : this.countingPeriodMinutes.hashCode());
        result = prime * result + ((this.lockoutMinutes == null) ? 0 : this.lockoutMinutes.hashCode());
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
		LockoutSetting other = (LockoutSetting) o;
		if (maxFailedAttempts == null) {
			return other.maxFailedAttempts == null;
		} else if (!maxFailedAttempts.equals(other.maxFailedAttempts)) {
			return false;
		}
		if (countingPeriodMinutes == null) {
			return other.countingPeriodMinutes == null;
		} else if (!countingPeriodMinutes.equals(other.countingPeriodMinutes)) {
			return false;
		}
		if (lockoutMinutes == null) {
			return other.lockoutMinutes == null;
		} else if (!lockoutMinutes.equals(other.lockoutMinutes)) {
			return false;
		}
		return true;
	}
}