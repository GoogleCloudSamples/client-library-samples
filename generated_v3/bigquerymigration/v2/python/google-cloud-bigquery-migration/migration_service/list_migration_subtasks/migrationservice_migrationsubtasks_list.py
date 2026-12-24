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

# [START bigquerymigration_v2_migrationservice_migrationsubtasks_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2

client = bigquery_migration_v2.MigrationServiceClient()


def list_migration_subtasks(
    project_id: str, location_id: str, workflow_id: str
) -> None:
    """Lists migration subtasks for a specific migration workflow.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region for the migration workflow.
        workflow_id: The server-generated ID of the parent migration workflow.
    """
    parent = f"projects/{project_id}/locations/{location_id}/workflows/{workflow_id}"

    try:
        request = bigquery_migration_v2.ListMigrationSubtasksRequest(
            parent=parent,
        )
        subtasks = client.list_migration_subtasks(request=request)

        for subtask in subtasks:
            print(f"Subtask name: {subtask.name}")
            print(f"Subtask state: {subtask.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the migration workflow exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListMigrationSubtasks request failed for workflow {workflow_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END bigquerymigration_v2_migrationservice_migrationsubtasks_list]