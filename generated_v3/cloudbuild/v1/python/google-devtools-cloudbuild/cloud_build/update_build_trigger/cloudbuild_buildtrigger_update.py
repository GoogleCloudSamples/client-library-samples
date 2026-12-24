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

# [START cloudbuild_v1_cloudbuild_buildtrigger_update]
import sys

import google.api_core.exceptions
from google.cloud.devtools import cloudbuild_v1
from google.protobuf import field_mask_pb2

client = cloudbuild_v1.CloudBuildClient()


def update_build_trigger(project_id: str, trigger_id: str) -> None:
    """Updates an existing Cloud Build trigger.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        trigger_id: The unique identifier of the BuildTrigger (for example, '44ff9eb2-1be4-432a-bc9f-16de09bb9900').
    """
    try:
        trigger = client.get_build_trigger(
            request=cloudbuild_v1.GetBuildTriggerRequest(
                project_id=project_id,
                trigger_id=trigger_id,
            )
        )
        trigger.description = "Updated trigger description"
        update_mask = field_mask_pb2.FieldMask(paths=["description"])
        request = cloudbuild_v1.UpdateBuildTriggerRequest(
            project_id=project_id,
            trigger_id=trigger_id,
            trigger=trigger,
            update_mask=update_mask,
        )
        response = client.update_build_trigger(request=request)
        print(f"Updated build trigger: {response.id}")
        print(f"Name: {response.name}")
        print(f"Created: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update build trigger {trigger_id} in project {project_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END cloudbuild_v1_cloudbuild_buildtrigger_update]