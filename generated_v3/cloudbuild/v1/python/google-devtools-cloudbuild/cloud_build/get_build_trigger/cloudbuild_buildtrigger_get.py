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

# [START cloudbuild_v1_cloudbuild_buildtrigger_get]
import sys

import google.api_core.exceptions
from google.cloud.devtools import cloudbuild_v1

client = cloudbuild_v1.CloudBuildClient()


def get_build_trigger(project_id: str, trigger_id: str) -> None:
    """Retrieves a Cloud Build trigger by ID or name.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        trigger_id: Identifier (unique ID or user-assigned name) of the BuildTrigger to retrieve.
    """
    request = cloudbuild_v1.GetBuildTriggerRequest(
        project_id=project_id,
        trigger_id=trigger_id,
    )

    try:
        response = client.get_build_trigger(request=request)
        print(f"Retrieved build trigger: {response.name}")
        print(f"Trigger ID: {response.id}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve build trigger '{trigger_id}' in project '{project_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END cloudbuild_v1_cloudbuild_buildtrigger_get]