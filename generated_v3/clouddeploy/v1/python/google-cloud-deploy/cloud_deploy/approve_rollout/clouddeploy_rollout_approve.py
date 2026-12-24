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

# [START clouddeploy_v1_clouddeploy_approve_rollout]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def approve_rollout(
    project_id: str,
    location_id: str,
    delivery_pipeline_id: str,
    release_id: str,
    rollout_id: str,
) -> None:
    """Approve a Cloud Deploy rollout requiring manual intervention.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the delivery pipeline is located.
        delivery_pipeline_id: The ID of the delivery pipeline.
        release_id: The ID of the release.
        rollout_id: The ID of the rollout.
    """
    approved: bool = True
    name: str = (
        f"projects/{project_id}/locations/{location_id}/deliveryPipelines/"
        f"{delivery_pipeline_id}/releases/{release_id}/rollouts/{rollout_id}"
    )

    request = deploy_v1.ApproveRolloutRequest(
        name=name,
        approved=approved,
    )

    try:
        client.approve_rollout(request=request)
        print(f"Approved rollout: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Verify that the rollout is in a state requiring approval: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ApproveRollout request failed for rollout {rollout_id} in release {release_id} "
            f"within project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_approve_rollout]