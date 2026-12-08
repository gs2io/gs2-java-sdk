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
import io.gs2.mission.model.Complete;
import io.gs2.mission.model.CompletedMissionTask;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class EvaluateCompleteByUserIdResult implements IResult, Serializable {
    private Complete item;
    private List<CompletedMissionTask> newlyCompletedMissionTasks;

	public Complete getItem() {
		return item;
	}

	public void setItem(Complete item) {
		this.item = item;
	}

	public EvaluateCompleteByUserIdResult withItem(Complete item) {
		this.item = item;
		return this;
	}

	public List<CompletedMissionTask> getNewlyCompletedMissionTasks() {
		return newlyCompletedMissionTasks;
	}

	public void setNewlyCompletedMissionTasks(List<CompletedMissionTask> newlyCompletedMissionTasks) {
		this.newlyCompletedMissionTasks = newlyCompletedMissionTasks;
	}

	public EvaluateCompleteByUserIdResult withNewlyCompletedMissionTasks(List<CompletedMissionTask> newlyCompletedMissionTasks) {
		this.newlyCompletedMissionTasks = newlyCompletedMissionTasks;
		return this;
	}

    public static EvaluateCompleteByUserIdResult fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new EvaluateCompleteByUserIdResult()
            .withItem(data.get("item") == null || data.get("item").isNull() ? null : Complete.fromJson(data.get("item")))
            .withNewlyCompletedMissionTasks(data.get("newlyCompletedMissionTasks") == null || data.get("newlyCompletedMissionTasks").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("newlyCompletedMissionTasks").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return CompletedMissionTask.fromJson(item);
                }
            ).collect(Collectors.toList()));
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("item", getItem() != null ? getItem().toJson() : null);
                put("newlyCompletedMissionTasks", getNewlyCompletedMissionTasks() == null ? null :
                    getNewlyCompletedMissionTasks().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
            }}
        );
    }
}