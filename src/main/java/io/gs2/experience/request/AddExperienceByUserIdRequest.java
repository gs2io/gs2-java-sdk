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

package io.gs2.experience.request;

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
public class AddExperienceByUserIdRequest extends Gs2BasicRequest<AddExperienceByUserIdRequest> {
    private String namespaceName;
    private String userId;
    private String experienceName;
    private String propertyId;
    private Long experienceValue;
    private Boolean truncateExperienceWhenRankUp;
    private Boolean ignoreBuff;
    private String timeOffsetToken;
    private String duplicationAvoider;
	public String getNamespaceName() {
		return namespaceName;
	}
	public void setNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
	}
	public AddExperienceByUserIdRequest withNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
		return this;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public AddExperienceByUserIdRequest withUserId(String userId) {
		this.userId = userId;
		return this;
	}
	public String getExperienceName() {
		return experienceName;
	}
	public void setExperienceName(String experienceName) {
		this.experienceName = experienceName;
	}
	public AddExperienceByUserIdRequest withExperienceName(String experienceName) {
		this.experienceName = experienceName;
		return this;
	}
	public String getPropertyId() {
		return propertyId;
	}
	public void setPropertyId(String propertyId) {
		this.propertyId = propertyId;
	}
	public AddExperienceByUserIdRequest withPropertyId(String propertyId) {
		this.propertyId = propertyId;
		return this;
	}
	public Long getExperienceValue() {
		return experienceValue;
	}
	public void setExperienceValue(Long experienceValue) {
		this.experienceValue = experienceValue;
	}
	public AddExperienceByUserIdRequest withExperienceValue(Long experienceValue) {
		this.experienceValue = experienceValue;
		return this;
	}
	public Boolean getTruncateExperienceWhenRankUp() {
		return truncateExperienceWhenRankUp;
	}
	public void setTruncateExperienceWhenRankUp(Boolean truncateExperienceWhenRankUp) {
		this.truncateExperienceWhenRankUp = truncateExperienceWhenRankUp;
	}
	public AddExperienceByUserIdRequest withTruncateExperienceWhenRankUp(Boolean truncateExperienceWhenRankUp) {
		this.truncateExperienceWhenRankUp = truncateExperienceWhenRankUp;
		return this;
	}
	public Boolean getIgnoreBuff() {
		return ignoreBuff;
	}
	public void setIgnoreBuff(Boolean ignoreBuff) {
		this.ignoreBuff = ignoreBuff;
	}
	public AddExperienceByUserIdRequest withIgnoreBuff(Boolean ignoreBuff) {
		this.ignoreBuff = ignoreBuff;
		return this;
	}
	public String getTimeOffsetToken() {
		return timeOffsetToken;
	}
	public void setTimeOffsetToken(String timeOffsetToken) {
		this.timeOffsetToken = timeOffsetToken;
	}
	public AddExperienceByUserIdRequest withTimeOffsetToken(String timeOffsetToken) {
		this.timeOffsetToken = timeOffsetToken;
		return this;
	}

	public String getDuplicationAvoider() {
		return duplicationAvoider;
	}

	public void setDuplicationAvoider(String duplicationAvoider) {
		this.duplicationAvoider = duplicationAvoider;
	}

	public AddExperienceByUserIdRequest withDuplicationAvoider(String duplicationAvoider) {
		this.duplicationAvoider = duplicationAvoider;
		return this;
	}

    public static AddExperienceByUserIdRequest fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new AddExperienceByUserIdRequest()
            .withNamespaceName(data.get("namespaceName") == null || data.get("namespaceName").isNull() ? null : data.get("namespaceName").asText())
            .withUserId(data.get("userId") == null || data.get("userId").isNull() ? null : data.get("userId").asText())
            .withExperienceName(data.get("experienceName") == null || data.get("experienceName").isNull() ? null : data.get("experienceName").asText())
            .withPropertyId(data.get("propertyId") == null || data.get("propertyId").isNull() ? null : data.get("propertyId").asText())
            .withExperienceValue(data.get("experienceValue") == null || data.get("experienceValue").isNull() ? null : data.get("experienceValue").longValue())
            .withTruncateExperienceWhenRankUp(data.get("truncateExperienceWhenRankUp") == null || data.get("truncateExperienceWhenRankUp").isNull() ? null : data.get("truncateExperienceWhenRankUp").booleanValue())
            .withIgnoreBuff(data.get("ignoreBuff") == null || data.get("ignoreBuff").isNull() ? null : data.get("ignoreBuff").booleanValue())
            .withTimeOffsetToken(data.get("timeOffsetToken") == null || data.get("timeOffsetToken").isNull() ? null : data.get("timeOffsetToken").asText());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("namespaceName", getNamespaceName());
                put("userId", getUserId());
                put("experienceName", getExperienceName());
                put("propertyId", getPropertyId());
                put("experienceValue", getExperienceValue());
                put("truncateExperienceWhenRankUp", getTruncateExperienceWhenRankUp());
                put("ignoreBuff", getIgnoreBuff());
                put("timeOffsetToken", getTimeOffsetToken());
            }}
        );
    }
}