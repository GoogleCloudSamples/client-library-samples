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

# [START cloudbuild_v1_cloudbuild_buildtriggers_list]
import sys

import google.api_core.exceptions
from google.cloud.devtools import cloudbuild_v1

client = cloudbuild_v1.CloudBuildClient()


def list_build_triggers(project_id: str) -> None:
    """Lists build triggers for the specified Google Cloud project.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
    """
    request = cloudbuild_v1.ListBuildTriggersRequest(project_id=project_id)

    try:
        triggers = client.list_build_triggers(request=request)
        for trigger in triggers:
            print(f"Trigger ID: {trigger.id}")
            print(f"Trigger Name: {trigger.name}")
            print(f"Trigger Description: {trigger.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list build triggers for project_id={project_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END cloudbuild_v1_cloudbuild_buildtriggers_list]