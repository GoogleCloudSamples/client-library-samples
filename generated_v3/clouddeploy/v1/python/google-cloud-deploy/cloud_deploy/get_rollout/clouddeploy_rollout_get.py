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

# [START clouddeploy_v1_clouddeploy_rollout_get]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def get_rollout(
    project_id: str,
    delivery_pipeline_id: str,
    release_id: str,
    location_id: str,
    rollout_id: str,
) -> None:
    """Retrieves details of a Cloud Deploy Rollout resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        delivery_pipeline_id: The ID of the DeliveryPipeline.
        release_id: The ID of the Release.
        location_id: The Google Cloud region where the delivery pipeline and rollout are located (for example, 'us-central1').
        rollout_id: The ID of the Rollout.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/deliveryPipelines/{delivery_pipeline_id}"
        f"/releases/{release_id}/rollouts/{rollout_id}"
    )

    request = deploy_v1.GetRolloutRequest(name=name)

    try:
        response = client.get_rollout(request=request)
        print(f"Rollout name: {response.name}")
        print(f"Rollout state: {response.state.name}")
        print(f"Target ID: {response.target_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve rollout {rollout_id} in release {release_id} "
            f"of pipeline {delivery_pipeline_id} (project={project_id}, "
            f"location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END clouddeploy_v1_clouddeploy_rollout_get]