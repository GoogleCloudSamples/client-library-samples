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

# [START bigquerymigration_v2alpha_migrationservice_migrationsubtasks_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2alpha

client = bigquery_migration_v2alpha.MigrationServiceClient()


def list_migration_subtasks(
    project_id: str, location_id: str, migration_workflow_id: str
) -> None:
    """Use the list_migration_subtasks method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the migration workflow is
          located.
        migration_workflow_id: The server-generated identifier of the migration
          workflow.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/workflows/{migration_workflow_id}"
    )

    request = bigquery_migration_v2alpha.ListMigrationSubtasksRequest(
        parent=parent,
    )

    try:
        page_result = client.list_migration_subtasks(request=request)
        for subtask in page_result:
            print(f"Subtask name: {subtask.name}")
            print(f"Subtask state: {subtask.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the migration workflow exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListMigrationSubtasks request failed for workflow {migration_workflow_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigquerymigration_v2alpha_migrationservice_migrationsubtasks_list]