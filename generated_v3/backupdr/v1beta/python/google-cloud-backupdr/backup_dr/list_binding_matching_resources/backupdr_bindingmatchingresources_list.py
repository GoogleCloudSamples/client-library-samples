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

# [START backupdr_v1beta_backupdr_bindingmatchingresources_list]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta


def list_binding_matching_resources(
    project_id: str,
    location_id: str,
    auto_protection_policy_id: str,
    binding_id: str,
) -> None:
    """Lists resources matching a Backup and DR auto protection policy binding.

    Args:
        project_id: The Google Cloud project ID that hosts the auto protection
            policy and binding (for example, 'example-project-id').
        location_id: The Google Cloud region where the auto protection policy
            and binding are deployed (for example, 'us-central1').
        auto_protection_policy_id: The identifier of the auto protection policy
            (for example, 'example-autoprotectionpolicy-id').
        binding_id: The identifier of the auto protection policy binding whose
            matching resources are to be listed (for example, 'example-binding-id').
    """
    client = backupdr_v1beta.BackupDRClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/autoProtectionPolicies/{auto_protection_policy_id}"
        f"/bindings/{binding_id}"
    )

    request = backupdr_v1beta.ListBindingMatchingResourcesRequest(
        parent=parent,
    )

    try:
        response = client.list_binding_matching_resources(request=request)
        count = 0
        for resource in response:
            count += 1
            print(
                f"Matching resource: name={resource.name}, "
                f"resource={resource.resource}"
            )
        print(f"Listed {count} binding matching resource(s).")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list binding matching resources for "
            f"project_id={project_id}, location_id={location_id}, "
            f"auto_protection_policy_id={auto_protection_policy_id}, "
            f"binding_id={binding_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1beta_backupdr_bindingmatchingresources_list]