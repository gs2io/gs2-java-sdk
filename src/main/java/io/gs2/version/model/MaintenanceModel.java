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
public class MaintenanceModel implements IModel, Serializable, Comparable<MaintenanceModel> {
	private String maintenanceModelId;
	private String name;
	private String metadata;
	private String scheduleEventId;
	private String denySecurityPolicyId;
	private List<String> allowUserIds;
	public String getMaintenanceModelId() {
		return maintenanceModelId;
	}
	public void setMaintenanceModelId(String maintenanceModelId) {
		this.maintenanceModelId = maintenanceModelId;
	}
	public MaintenanceModel withMaintenanceModelId(String maintenanceModelId) {
		this.maintenanceModelId = maintenanceModelId;
		return this;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public MaintenanceModel withName(String name) {
		this.name = name;
		return this;
	}
	public String getMetadata() {
		return metadata;
	}
	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}
	public MaintenanceModel withMetadata(String metadata) {
		this.metadata = metadata;
		return this;
	}
	public String getScheduleEventId() {
		return scheduleEventId;
	}
	public void setScheduleEventId(String scheduleEventId) {
		this.scheduleEventId = scheduleEventId;
	}
	public MaintenanceModel withScheduleEventId(String scheduleEventId) {
		this.scheduleEventId = scheduleEventId;
		return this;
	}
	public String getDenySecurityPolicyId() {
		return denySecurityPolicyId;
	}
	public void setDenySecurityPolicyId(String denySecurityPolicyId) {
		this.denySecurityPolicyId = denySecurityPolicyId;
	}
	public MaintenanceModel withDenySecurityPolicyId(String denySecurityPolicyId) {
		this.denySecurityPolicyId = denySecurityPolicyId;
		return this;
	}
	public List<String> getAllowUserIds() {
		return allowUserIds;
	}
	public void setAllowUserIds(List<String> allowUserIds) {
		this.allowUserIds = allowUserIds;
	}
	public MaintenanceModel withAllowUserIds(List<String> allowUserIds) {
		this.allowUserIds = allowUserIds;
		return this;
	}

    public static MaintenanceModel fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new MaintenanceModel()
            .withMaintenanceModelId(data.get("maintenanceModelId") == null || data.get("maintenanceModelId").isNull() ? null : data.get("maintenanceModelId").asText())
            .withName(data.get("name") == null || data.get("name").isNull() ? null : data.get("name").asText())
            .withMetadata(data.get("metadata") == null || data.get("metadata").isNull() ? null : data.get("metadata").asText())
            .withScheduleEventId(data.get("scheduleEventId") == null || data.get("scheduleEventId").isNull() ? null : data.get("scheduleEventId").asText())
            .withDenySecurityPolicyId(data.get("denySecurityPolicyId") == null || data.get("denySecurityPolicyId").isNull() ? null : data.get("denySecurityPolicyId").asText())
            .withAllowUserIds(data.get("allowUserIds") == null || data.get("allowUserIds").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("allowUserIds").elements(), Spliterator.NONNULL), false).map(item -> {
                    return item.asText();
                }
            ).collect(Collectors.toList()));
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("maintenanceModelId", getMaintenanceModelId());
                put("name", getName());
                put("metadata", getMetadata());
                put("scheduleEventId", getScheduleEventId());
                put("denySecurityPolicyId", getDenySecurityPolicyId());
                put("allowUserIds", getAllowUserIds() == null ? null :
                    getAllowUserIds().stream().map(item -> {
                        return item;
                    }
                ).collect(Collectors.toList()));
            }}
        );
    }

	@Override
	public int compareTo(MaintenanceModel o) {
		return maintenanceModelId.compareTo(o.maintenanceModelId);
	}

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.maintenanceModelId == null) ? 0 : this.maintenanceModelId.hashCode());
        result = prime * result + ((this.name == null) ? 0 : this.name.hashCode());
        result = prime * result + ((this.metadata == null) ? 0 : this.metadata.hashCode());
        result = prime * result + ((this.scheduleEventId == null) ? 0 : this.scheduleEventId.hashCode());
        result = prime * result + ((this.denySecurityPolicyId == null) ? 0 : this.denySecurityPolicyId.hashCode());
        result = prime * result + ((this.allowUserIds == null) ? 0 : this.allowUserIds.hashCode());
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
		MaintenanceModel other = (MaintenanceModel) o;
		if (maintenanceModelId == null) {
			return other.maintenanceModelId == null;
		} else if (!maintenanceModelId.equals(other.maintenanceModelId)) {
			return false;
		}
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
		if (scheduleEventId == null) {
			return other.scheduleEventId == null;
		} else if (!scheduleEventId.equals(other.scheduleEventId)) {
			return false;
		}
		if (denySecurityPolicyId == null) {
			return other.denySecurityPolicyId == null;
		} else if (!denySecurityPolicyId.equals(other.denySecurityPolicyId)) {
			return false;
		}
		if (allowUserIds == null) {
			return other.allowUserIds == null;
		} else if (!allowUserIds.equals(other.allowUserIds)) {
			return false;
		}
		return true;
	}
}