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

# [START clouddeploy_v1_clouddeploy_rollback_target]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1


def rollback_target(
    project_id: str,
    target_id: str,
    rollout_id: str,
    delivery_pipeline_id: str,
    location_id: str,
) -> None:
    """Initiates a rollback for a Target in Google Cloud Deploy.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        target_id: The ID of the Target being rolled back (for example,
          'example-target-id'). Must match '^[a-z]([a-z0-9-]{0,61}[a-z0-9])?$'
          by length and character constraints.
        rollout_id: The caller-specified ID of the rollback Rollout to create
          (for example, 'example-rollout-id'). Must match
          '^[a-z]([a-z0-9-]{0,61}[a-z0-9])?$' by length and character
          constraints.
        delivery_pipeline_id: The ID of the DeliveryPipeline (for example,
          'example-pipeline-id'). Must match '^[a-z]([a-z0-9-]{0,61}[a-z0-9])?$'
          by length and character constraints.
        location_id: The Google Cloud region where the DeliveryPipeline is
          located (for example, 'us-central1').
    """
    client = deploy_v1.CloudDeployClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/deliveryPipelines/"
        f"{delivery_pipeline_id}"
    )

    request = deploy_v1.RollbackTargetRequest(
        name=name,
        target_id=target_id,
        rollout_id=rollout_id,
    )

    try:
        response = client.rollback_target(request=request)
        rollout = response.rollback_config.rollout
        print(f"Rollback initiated for target: {target_id}")
        print(f"Rollout created: {rollout.name}")
        print(f"Rollout target: {rollout.target_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to rollback target {target_id} in project "
            f"{project_id}, location {location_id}, pipeline "
            f"{delivery_pipeline_id}, rollout {rollout_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END clouddeploy_v1_clouddeploy_rollback_target]