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

package io.gs2.experience.result;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.model.*;
import io.gs2.experience.model.*;
import io.gs2.experience.model.LevelSync;
import io.gs2.experience.model.Threshold;
import io.gs2.experience.model.LevelSyncSetting;
import io.gs2.experience.model.AcquireActionRate;
import io.gs2.experience.model.ExperienceModel;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class SubLevelSyncCapacityByStampTaskResult implements IResult, Serializable {
    private LevelSync item;
    private ExperienceModel experienceModel;
    private String newContextStack;

	public LevelSync getItem() {
		return item;
	}

	public void setItem(LevelSync item) {
		this.item = item;
	}

	public SubLevelSyncCapacityByStampTaskResult withItem(LevelSync item) {
		this.item = item;
		return this;
	}

	public ExperienceModel getExperienceModel() {
		return experienceModel;
	}

	public void setExperienceModel(ExperienceModel experienceModel) {
		this.experienceModel = experienceModel;
	}

	public SubLevelSyncCapacityByStampTaskResult withExperienceModel(ExperienceModel experienceModel) {
		this.experienceModel = experienceModel;
		return this;
	}

	public String getNewContextStack() {
		return newContextStack;
	}

	public void setNewContextStack(String newContextStack) {
		this.newContextStack = newContextStack;
	}

	public SubLevelSyncCapacityByStampTaskResult withNewContextStack(String newContextStack) {
		this.newContextStack = newContextStack;
		return this;
	}

    public static SubLevelSyncCapacityByStampTaskResult fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new SubLevelSyncCapacityByStampTaskResult()
            .withItem(data.get("item") == null || data.get("item").isNull() ? null : LevelSync.fromJson(data.get("item")))
            .withExperienceModel(data.get("experienceModel") == null || data.get("experienceModel").isNull() ? null : ExperienceModel.fromJson(data.get("experienceModel")))
            .withNewContextStack(data.get("newContextStack") == null || data.get("newContextStack").isNull() ? null : data.get("newContextStack").asText());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("item", getItem() != null ? getItem().toJson() : null);
                put("experienceModel", getExperienceModel() != null ? getExperienceModel().toJson() : null);
                put("newContextStack", getNewContextStack());
            }}
        );
    }
}