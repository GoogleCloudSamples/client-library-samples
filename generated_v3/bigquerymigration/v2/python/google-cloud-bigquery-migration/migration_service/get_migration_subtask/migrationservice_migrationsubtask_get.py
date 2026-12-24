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

# [START bigquerymigration_v2_migrationservice_migrationsubtask_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2

client = bigquery_migration_v2.MigrationServiceClient()


def get_migration_subtask(
    project_id: str, location_id: str, workflow_id: str, subtask_id: str
) -> None:
    """Retrieves a migration subtask resource.

    Args:
        project_id: The Google Cloud project ID hosting the migration workflow.
        location_id: The location identifier where the workflow was created.
        workflow_id: The server-generated identifier of the parent migration workflow.
        subtask_id: The server-generated identifier of the migration subtask to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/workflows/{workflow_id}/subtasks/{subtask_id}"

    try:
        response = client.get_migration_subtask(name=name)
        print(f"Retrieved subtask name: {response.name}")
        print(f"Subtask state: {response.state.name}")
        print(f"Subtask type: {response.type_}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get migration subtask (project_id={project_id}, location_id={location_id}, workflow_id={workflow_id}, subtask_id={subtask_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END bigquerymigration_v2_migrationservice_migrationsubtask_get]