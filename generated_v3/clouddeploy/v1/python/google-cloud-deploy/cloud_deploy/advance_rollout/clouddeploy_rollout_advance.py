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

# [START clouddeploy_v1_clouddeploy_advance_rollout]
import sys

from google.api_core import exceptions
from google.cloud import deploy_v1


def advance_rollout(
    project_id: str,
    location_id: str,
    delivery_pipeline_id: str,
    release_id: str,
    rollout_id: str,
    phase_id: str,
) -> None:
    """Advances a Cloud Deploy rollout to the specified phase.

    Args:
        project_id: Google Cloud project ID (for example, 'example-project-id').
        location_id: Google Cloud region (for example, 'us-central1').
        delivery_pipeline_id: The delivery pipeline ID (for example, 'example-pipeline').
        release_id: The release ID (for example, 'example-release').
        rollout_id: The rollout ID (for example, 'example-rollout').
        phase_id: The phase ID to advance the rollout to (for example, 'stable').
    """
    client = deploy_v1.CloudDeployClient()

    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/deliveryPipelines/{delivery_pipeline_id}"
        f"/releases/{release_id}/rollouts/{rollout_id}"
    )

    request = deploy_v1.AdvanceRolloutRequest(
        name=name,
        phase_id=phase_id,
    )

    try:
        client.advance_rollout(request=request)
        print(f"Delivery Pipeline ID: {delivery_pipeline_id}")
        print(f"Phase ID: {phase_id}")
        print(f"Release ID: {release_id}")
        print(f"Rollout ID: {rollout_id}")
    except exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to advance rollout {rollout_id} to phase {phase_id} "
            f"(project_id={project_id}, location_id={location_id}, "
            f"delivery_pipeline_id={delivery_pipeline_id}, release_id={release_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END clouddeploy_v1_clouddeploy_advance_rollout]