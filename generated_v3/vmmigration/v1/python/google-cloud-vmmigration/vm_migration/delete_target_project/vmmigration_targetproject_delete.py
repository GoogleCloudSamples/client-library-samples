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

# [START vmmigration_v1_vmmigration_targetproject_delete]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1

client = vmmigration_v1.VmMigrationClient()


def delete_target_project(project_id: str, location_id: str, target_project_id: str) -> None:
    """Use the delete_target_project method to remove a target project.

    Args:
        project_id: The ID of the Google Cloud project containing the target project.
        location_id: The location of the target project. TargetProject is a global resource; use 'global'.
        target_project_id: The identifier of the target project to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/targetProjects/{target_project_id}"

    try:
        operation = client.delete_target_project(name=name)
        operation.result()
        print(f"Deleted target project: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the target project exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteTargetProject operation failed for target project {target_project_id} in project {project_id} at location {location_id}: {e}",
            file=sys.stderr,
        )
# [END vmmigration_v1_vmmigration_targetproject_delete]