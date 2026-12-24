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

# [START dataproc_v1_autoscalingpolicyservice_autoscalingpolicy_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def delete_autoscaling_policy(
    project_id: str, location_id: str, autoscaling_policy_id: str
) -> None:
    """Deletes an existing Dataproc autoscaling policy.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud location or region of the autoscaling
          policy (for example, 'us-central1').
        autoscaling_policy_id: The ID of the autoscaling policy to delete (for
          example, 'example-policy-id').
    """
    client = dataproc_v1.AutoscalingPolicyServiceClient(
        client_options={"api_endpoint": f"{location_id}-dataproc.googleapis.com:443"}
    )

    # Format the resource name. Active Dataproc clusters cannot be attached to the policy.
    name = f"projects/{project_id}/locations/{location_id}/autoscalingPolicies/{autoscaling_policy_id}"

    request = dataproc_v1.DeleteAutoscalingPolicyRequest(
        name=name,
    )

    try:
        client.delete_autoscaling_policy(request=request)
        print(f"Deleted autoscaling policy: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete autoscaling policy {autoscaling_policy_id} "
            f"in project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_autoscalingpolicyservice_autoscalingpolicy_delete]