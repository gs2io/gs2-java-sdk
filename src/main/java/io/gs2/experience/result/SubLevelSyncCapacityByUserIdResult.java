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
import io.gs2.experience.model.AcquireAction;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class SubLevelSyncCapacityByUserIdResult implements IResult, Serializable {
    private LevelSync item;
    private ExperienceModel experienceModel;
    private List<AcquireAction> revertAcquireActions;

	public LevelSync getItem() {
		return item;
	}

	public void setItem(LevelSync item) {
		this.item = item;
	}

	public SubLevelSyncCapacityByUserIdResult withItem(LevelSync item) {
		this.item = item;
		return this;
	}

	public ExperienceModel getExperienceModel() {
		return experienceModel;
	}

	public void setExperienceModel(ExperienceModel experienceModel) {
		this.experienceModel = experienceModel;
	}

	public SubLevelSyncCapacityByUserIdResult withExperienceModel(ExperienceModel experienceModel) {
		this.experienceModel = experienceModel;
		return this;
	}

	public List<AcquireAction> getRevertAcquireActions() {
		return revertAcquireActions;
	}

	public void setRevertAcquireActions(List<AcquireAction> revertAcquireActions) {
		this.revertAcquireActions = revertAcquireActions;
	}

	public SubLevelSyncCapacityByUserIdResult withRevertAcquireActions(List<AcquireAction> revertAcquireActions) {
		this.revertAcquireActions = revertAcquireActions;
		return this;
	}

    public static SubLevelSyncCapacityByUserIdResult fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new SubLevelSyncCapacityByUserIdResult()
            .withItem(data.get("item") == null || data.get("item").isNull() ? null : LevelSync.fromJson(data.get("item")))
            .withExperienceModel(data.get("experienceModel") == null || data.get("experienceModel").isNull() ? null : ExperienceModel.fromJson(data.get("experienceModel")))
            .withRevertAcquireActions(data.get("revertAcquireActions") == null || data.get("revertAcquireActions").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("revertAcquireActions").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return AcquireAction.fromJson(item);
                }
            ).collect(Collectors.toList()));
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("item", getItem() != null ? getItem().toJson() : null);
                put("experienceModel", getExperienceModel() != null ? getExperienceModel().toJson() : null);
                put("revertAcquireActions", getRevertAcquireActions() == null ? null :
                    getRevertAcquireActions().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
            }}
        );
    }
}