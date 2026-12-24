# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START backupdr_v1beta_backupdr_initiate_delete_auto_protection_policy_binding]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta


def initiate_delete_auto_protection_policy_binding(
    project_id: str,
    location_id: str,
    auto_protection_policy_id: str,
    binding_id: str,
) -> None:
    """Initiates the deletion of an AutoProtectionPolicyBinding.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the AutoProtectionPolicyBinding resides (for example, 'us-central1').
        auto_protection_policy_id: The ID of the target AutoProtectionPolicy (for example, 'example-policy-id').
        binding_id: The ID of the AutoProtectionPolicyBinding to delete (for example, 'example-binding-id').
    """
    client = backupdr_v1beta.BackupDRClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"autoProtectionPolicies/{auto_protection_policy_id}/bindings/{binding_id}"
    )

    request = backupdr_v1beta.InitiateDeleteAutoProtectionPolicyBindingRequest(
        name=name,
    )

    try:
        operation = client.initiate_delete_auto_protection_policy_binding(
            request=request
        )
        operation.result()
        print(f"Deleted auto protection policy binding: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: AutoProtectionPolicyBinding not found "
            f"(project_id={project_id}, location_id={location_id}, "
            f"auto_protection_policy_id={auto_protection_policy_id}, "
            f"binding_id={binding_id}): {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to delete AutoProtectionPolicyBinding "
            f"(project_id={project_id}, location_id={location_id}, "
            f"auto_protection_policy_id={auto_protection_policy_id}, "
            f"binding_id={binding_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1beta_backupdr_initiate_delete_auto_protection_policy_binding]