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

# [START bigquerymigration_v2_migrationservice_migrationworkflows_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2

client = bigquery_migration_v2.MigrationServiceClient()


def list_migration_workflows(project_id: str, location_id: str) -> None:
    """Lists BigQuery migration workflows in a project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The BigQuery migration region or multi-region identifier (for example, 'us').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_migration_workflows(parent=parent)

        for workflow in response:
            print(f"Workflow name: {workflow.name}")
            print(f"Display name: {workflow.display_name}")
            print(f"State: {workflow.state.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListMigrationWorkflows failed for project {project_id} in location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END bigquerymigration_v2_migrationservice_migrationworkflows_list]