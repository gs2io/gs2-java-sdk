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

package io.gs2.money2.result;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.model.*;
import io.gs2.money2.model.*;
import io.gs2.money2.model.WalletSummary;
import io.gs2.money2.model.DepositTransaction;
import io.gs2.money2.model.Wallet;
import io.gs2.money2.model.AcquireAction;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class WithdrawByUserIdResult implements IResult, Serializable {
    private Wallet item;
    private List<DepositTransaction> withdrawTransactions;
    private List<AcquireAction> revertAcquireActions;

	public Wallet getItem() {
		return item;
	}

	public void setItem(Wallet item) {
		this.item = item;
	}

	public WithdrawByUserIdResult withItem(Wallet item) {
		this.item = item;
		return this;
	}

	public List<DepositTransaction> getWithdrawTransactions() {
		return withdrawTransactions;
	}

	public void setWithdrawTransactions(List<DepositTransaction> withdrawTransactions) {
		this.withdrawTransactions = withdrawTransactions;
	}

	public WithdrawByUserIdResult withWithdrawTransactions(List<DepositTransaction> withdrawTransactions) {
		this.withdrawTransactions = withdrawTransactions;
		return this;
	}

	public List<AcquireAction> getRevertAcquireActions() {
		return revertAcquireActions;
	}

	public void setRevertAcquireActions(List<AcquireAction> revertAcquireActions) {
		this.revertAcquireActions = revertAcquireActions;
	}

	public WithdrawByUserIdResult withRevertAcquireActions(List<AcquireAction> revertAcquireActions) {
		this.revertAcquireActions = revertAcquireActions;
		return this;
	}

    public static WithdrawByUserIdResult fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new WithdrawByUserIdResult()
            .withItem(data.get("item") == null || data.get("item").isNull() ? null : Wallet.fromJson(data.get("item")))
            .withWithdrawTransactions(data.get("withdrawTransactions") == null || data.get("withdrawTransactions").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("withdrawTransactions").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return DepositTransaction.fromJson(item);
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
                put("withdrawTransactions", getWithdrawTransactions() == null ? null :
                    getWithdrawTransactions().stream().map(item -> {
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