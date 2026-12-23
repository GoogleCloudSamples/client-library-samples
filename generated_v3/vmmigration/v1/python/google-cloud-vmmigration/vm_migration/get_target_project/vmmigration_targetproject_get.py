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

# [START vmmigration_v1_vmmigration_targetproject_get]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1

client = vmmigration_v1.VmMigrationClient()


def get_target_project(project_id: str, location_id: str, target_project_id: str) -> None:
    """Retrieves details of a TargetProject resource.

    Args:
        project_id: The Google Cloud project ID hosting the target project.
        location_id: The location for the TargetProject. TargetProject is a global resource, so this must be 'global'.
        target_project_id: The ID of the target project resource to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/targetProjects/{target_project_id}"

    request = vmmigration_v1.GetTargetProjectRequest(name=name)

    try:
        response = client.get_target_project(request=request)
        print(f"Target project retrieved: {response.name}")
        print(f"Destination project: {response.project}")
    except google.api_core.exceptions.NotFound as e:
        print(f"Error: Check that the resource exists and the ID is correct: {e}", file=sys.stderr)
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: GetTargetProject request failed for target project {target_project_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END vmmigration_v1_vmmigration_targetproject_get]