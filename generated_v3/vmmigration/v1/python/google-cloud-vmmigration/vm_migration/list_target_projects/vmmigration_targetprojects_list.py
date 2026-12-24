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

# [START vmmigration_v1_vmmigration_targetprojects_list]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1

client = vmmigration_v1.VmMigrationClient()


def list_target_projects(project_id: str, location_id: str) -> None:
    """Use the list_target_projects method

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The Google Cloud location ID. TargetProject is a global resource; the only supported location value is 'global'.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = vmmigration_v1.ListTargetProjectsRequest(parent=parent)

    try:
        page_result = client.list_target_projects(request=request)
        for target_project in page_result:
            print(f"Target project name: {target_project.name}")
            print(f"Target project resource: {target_project.project}")
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Check that the required access credentials and permissions are configured: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListTargetProjects request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END vmmigration_v1_vmmigration_targetprojects_list]