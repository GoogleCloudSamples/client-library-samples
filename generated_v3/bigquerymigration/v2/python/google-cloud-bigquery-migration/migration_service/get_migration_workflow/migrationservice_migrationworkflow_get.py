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

# [START bigquerymigration_v2_migrationservice_migrationworkflow_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2

client = bigquery_migration_v2.MigrationServiceClient()


def get_migration_workflow(project_id: str, location_id: str, workflow_id: str) -> None:
    """Retrieves an existing BigQuery migration workflow.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us' or 'us-central1').
        workflow_id: The unique ID of the migration workflow.
    """
    name = f"projects/{project_id}/locations/{location_id}/workflows/{workflow_id}"

    try:
        response = client.get_migration_workflow(name=name)
        print(f"Workflow retrieved: {response.name}")
        print(f"Workflow display name: {response.display_name}")
        print(f"Workflow state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve migration workflow '{workflow_id}' "
            f"in project '{project_id}' location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerymigration_v2_migrationservice_migrationworkflow_get]