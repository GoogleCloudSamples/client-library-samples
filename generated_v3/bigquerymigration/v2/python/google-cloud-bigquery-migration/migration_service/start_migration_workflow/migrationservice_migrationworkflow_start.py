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

# [START bigquerymigration_v2_migrationservice_start_migration_workflow]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2

client = bigquery_migration_v2.MigrationServiceClient()


def start_migration_workflow(
    project_id: str, location_id: str, workflow_id: str
) -> None:
    """Starts an existing migration workflow.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the migration
          workflow (for example, "us").
        workflow_id: The server-generated ID of the migration workflow.
    """
    name = f"projects/{project_id}/locations/{location_id}/workflows/{workflow_id}"

    request = bigquery_migration_v2.StartMigrationWorkflowRequest(name=name)

    try:
        client.start_migration_workflow(request=request)
        print(f"Started migration workflow: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to start migration workflow (project_id={project_id}, location_id={location_id}, workflow_id={workflow_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END bigquerymigration_v2_migrationservice_start_migration_workflow]