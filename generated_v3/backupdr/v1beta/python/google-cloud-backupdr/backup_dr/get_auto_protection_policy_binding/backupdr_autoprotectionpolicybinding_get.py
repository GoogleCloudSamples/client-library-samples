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

# [START backupdr_v1beta_backupdr_autoprotectionpolicybinding_get]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta

client = backupdr_v1beta.BackupDRClient()


def get_auto_protection_policy_binding(
    project_id: str,
    location_id: str,
    auto_protection_policy_id: str,
    binding_id: str,
) -> None:
    """Retrieve an AutoProtectionPolicyBinding resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        auto_protection_policy_id: ID of the AutoProtectionPolicy (for example, 'example-autoprotectionpolicy-id').
        binding_id: ID of the Binding (for example, 'example-binding-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"autoProtectionPolicies/{auto_protection_policy_id}/bindings/{binding_id}"
    )

    request = backupdr_v1beta.GetAutoProtectionPolicyBindingRequest(name=name)

    try:
        response = client.get_auto_protection_policy_binding(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Scope: {response.scope}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get AutoProtectionPolicyBinding "
            f"(project_id={project_id}, location_id={location_id}, "
            f"auto_protection_policy_id={auto_protection_policy_id}, "
            f"binding_id={binding_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1beta_backupdr_autoprotectionpolicybinding_get]