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

# [START clouddeploy_v1_clouddeploy_target_update]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1
from google.protobuf import field_mask_pb2

client = deploy_v1.CloudDeployClient()


def update_target(project_id: str, location_id: str, target_id: str) -> None:
    """Updates a Cloud Deploy target.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the target is located.
        target_id: The ID of the Target to update. This is a caller-chosen identifier matching [a-z]([a-z0-9-]{0,61}[a-z0-9])?.
    """
    target = deploy_v1.Target(
        name=f"projects/{project_id}/locations/{location_id}/targets/{target_id}",
        description="Updated description for deployment target",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_target(target=target, update_mask=update_mask)
        response = operation.result()
        print(f"Target updated: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateTarget request failed for target {target_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_target_update]