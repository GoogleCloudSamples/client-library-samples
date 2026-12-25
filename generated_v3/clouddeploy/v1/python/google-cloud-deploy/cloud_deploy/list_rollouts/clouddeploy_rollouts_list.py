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

# [START clouddeploy_v1_clouddeploy_rollouts_list]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def list_rollouts(
    project_id: str,
    location_id: str,
    delivery_pipeline_id: str,
    release_id: str,
) -> None:
    """Use the list_rollouts method to list rollouts for a release.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, us-central1).
        delivery_pipeline_id: The ID of the Delivery Pipeline.
        release_id: The ID of the Release.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/deliveryPipelines/"
        f"{delivery_pipeline_id}/releases/{release_id}"
    )

    try:
        request = deploy_v1.ListRolloutsRequest(parent=parent)
        page_result = client.list_rollouts(request=request)

        for rollout in page_result:
            print(f"Rollout: {rollout.name}")
            print(f"Target ID: {rollout.target_id}")
            print(f"State: {rollout.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the release exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListRollouts request failed for release {release_id} "
            f"in delivery pipeline {delivery_pipeline_id} at {location_id} "
            f"in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_rollouts_list]