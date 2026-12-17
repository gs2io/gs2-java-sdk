/*
 * Copyright 2016 Game Server Services, Inc. or its affiliates. All Rights
 * Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License").
 * You may not use this file except in compliance with the License.
 * A copy of the License is located at
 *
 *  http://aws.amazon.com/apache2.0
 *
 * or in the "license" file accompanying this file. This file is distributed
 * on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
 * express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */
package io.gs2.core.exception;

import java.util.List;

import io.gs2.core.model.RequestError;

/**
 * The client version is too old (status 426), when the project enforces GS2-Version's version check on all APIs.
 * The reason in the error details: "required" means the version check must be run again; "outdated" means the
 * app must be updated.
 */
@SuppressWarnings("serial")
public class UpgradeRequiredException extends Gs2Exception {

	public UpgradeRequiredException(String message) {
		super(message);
	}

	public UpgradeRequiredException(List<RequestError> errors) {
		super(errors);
	}

	/**
	 * The exception of a 426: MaintenanceException for a GS2-Version maintenance, UpgradeRequiredException otherwise.
	 */
	public static UpgradeRequiredException of(String message) {
		UpgradeRequiredException upgradeRequired = new UpgradeRequiredException(message);
		for (RequestError error : upgradeRequired.getErrors()) {
			if (error.getMessage() != null && error.getMessage().startsWith("version.maintenance.")) {
				return new MaintenanceException(message);
			}
		}
		return upgradeRequired;
	}
}
