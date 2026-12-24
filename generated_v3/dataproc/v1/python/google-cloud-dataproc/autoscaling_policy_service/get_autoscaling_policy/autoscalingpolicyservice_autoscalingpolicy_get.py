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

# [START dataproc_v1_autoscalingpolicyservice_autoscalingpolicy_get]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def get_autoscaling_policy(
    project_id: str, location_id: str, autoscaling_policy_id: str
) -> None:
    """Use the get_autoscaling_policy method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud location (region) where the autoscaling policy resides (for example, 'us-central1').
        autoscaling_policy_id: The ID of the autoscaling policy to retrieve (for example, 'example-policy'). Must contain only letters (a-z, A-Z), numbers (0-9), underscores (_), and hyphens (-), cannot begin or end with an underscore or hyphen, and must consist of between 3 and 50 characters.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dataproc.googleapis.com:443"}
    client = dataproc_v1.AutoscalingPolicyServiceClient(client_options=client_options)

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"autoscalingPolicies/{autoscaling_policy_id}"
    )

    request = dataproc_v1.GetAutoscalingPolicyRequest(name=name)

    try:
        response = client.get_autoscaling_policy(request=request)
        print(f"Retrieved policy: {response.name}")
        print(f"Policy ID: {response.id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve autoscaling policy {autoscaling_policy_id} "
            f"in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END dataproc_v1_autoscalingpolicyservice_autoscalingpolicy_get]