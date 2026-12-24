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

# [START clouddeploy_v1_clouddeploy_rollout_create]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def create_rollout(
    project_id: str,
    rollout_id: str,
    target_id: str,
    release_id: str,
    delivery_pipeline_id: str,
    location_id: str,
) -> None:
    """Creates a Cloud Deploy rollout for a release.

    Args:
        project_id: The Google Cloud project ID.
        rollout_id: The caller-chosen ID to assign to the new rollout.
        target_id: The ID of the target in the delivery pipeline to which this
          rollout is deploying.
        release_id: The ID of the release to roll out.
        delivery_pipeline_id: The ID of the delivery pipeline.
        location_id: The Google Cloud region (for example, 'us-central1').
    """
    parent = client.release_path(
        project_id, location_id, delivery_pipeline_id, release_id
    )
    rollout = deploy_v1.Rollout(
        target_id=target_id,
        description="Standard deployment rollout",
    )

    try:
        operation = client.create_rollout(
            parent=parent,
            rollout_id=rollout_id,
            rollout=rollout,
        )
        response = operation.result()
        print(f"Rollout created successfully: {response.name}")
        print(f"Rollout state: {response.state.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Ensure the rollout ID is unique and not already in use: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the delivery pipeline, target, and release exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateRollout request failed for rollout '{rollout_id}' on release '{release_id}' in delivery pipeline '{delivery_pipeline_id}' (project '{project_id}', location '{location_id}'): {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_rollout_create]