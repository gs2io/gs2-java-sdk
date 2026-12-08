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

package io.gs2.mission.result;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.model.*;
import io.gs2.mission.model.*;
import io.gs2.mission.model.ScopedValue;
import io.gs2.mission.model.Counter;
import io.gs2.mission.model.Complete;
import io.gs2.mission.model.CompletedMissionTask;
import io.gs2.mission.model.AcquireAction;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class DecreaseCounterByUserIdResult implements IResult, Serializable {
    private Counter item;
    private List<Complete> changedCompletes;
    private List<CompletedMissionTask> newlyCompletedMissionTasks;
    private List<AcquireAction> revertAcquireActions;

	public Counter getItem() {
		return item;
	}

	public void setItem(Counter item) {
		this.item = item;
	}

	public DecreaseCounterByUserIdResult withItem(Counter item) {
		this.item = item;
		return this;
	}

	public List<Complete> getChangedCompletes() {
		return changedCompletes;
	}

	public void setChangedCompletes(List<Complete> changedCompletes) {
		this.changedCompletes = changedCompletes;
	}

	public DecreaseCounterByUserIdResult withChangedCompletes(List<Complete> changedCompletes) {
		this.changedCompletes = changedCompletes;
		return this;
	}

	public List<CompletedMissionTask> getNewlyCompletedMissionTasks() {
		return newlyCompletedMissionTasks;
	}

	public void setNewlyCompletedMissionTasks(List<CompletedMissionTask> newlyCompletedMissionTasks) {
		this.newlyCompletedMissionTasks = newlyCompletedMissionTasks;
	}

	public DecreaseCounterByUserIdResult withNewlyCompletedMissionTasks(List<CompletedMissionTask> newlyCompletedMissionTasks) {
		this.newlyCompletedMissionTasks = newlyCompletedMissionTasks;
		return this;
	}

	public List<AcquireAction> getRevertAcquireActions() {
		return revertAcquireActions;
	}

	public void setRevertAcquireActions(List<AcquireAction> revertAcquireActions) {
		this.revertAcquireActions = revertAcquireActions;
	}

	public DecreaseCounterByUserIdResult withRevertAcquireActions(List<AcquireAction> revertAcquireActions) {
		this.revertAcquireActions = revertAcquireActions;
		return this;
	}

    public static DecreaseCounterByUserIdResult fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new DecreaseCounterByUserIdResult()
            .withItem(data.get("item") == null || data.get("item").isNull() ? null : Counter.fromJson(data.get("item")))
            .withChangedCompletes(data.get("changedCompletes") == null || data.get("changedCompletes").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("changedCompletes").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return Complete.fromJson(item);
                }
            ).collect(Collectors.toList()))
            .withNewlyCompletedMissionTasks(data.get("newlyCompletedMissionTasks") == null || data.get("newlyCompletedMissionTasks").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("newlyCompletedMissionTasks").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return CompletedMissionTask.fromJson(item);
                }
            ).collect(Collectors.toList()))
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
                put("changedCompletes", getChangedCompletes() == null ? null :
                    getChangedCompletes().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
                put("newlyCompletedMissionTasks", getNewlyCompletedMissionTasks() == null ? null :
                    getNewlyCompletedMissionTasks().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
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