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

# [START cloudbuild_v1_cloudbuild_buildtrigger_delete]
import sys

import google.api_core.exceptions
from google.cloud.devtools import cloudbuild_v1

client = cloudbuild_v1.CloudBuildClient()


def delete_build_trigger(project_id: str, trigger_id: str) -> None:
    """Delete a Cloud Build trigger.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        trigger_id: The unique identifier of the BuildTrigger to delete (for example, 'cb8c87f2-1a4b-4b10-85f2-90f7f32997e3').
    """
    request = cloudbuild_v1.DeleteBuildTriggerRequest(
        project_id=project_id,
        trigger_id=trigger_id,
    )

    try:
        client.delete_build_trigger(request=request)
        print(f"Deleted build trigger: {trigger_id}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: build trigger {trigger_id} not found in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete build trigger {trigger_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END cloudbuild_v1_cloudbuild_buildtrigger_delete]