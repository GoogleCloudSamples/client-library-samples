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

# [START bigquerymigration_v2alpha_migrationservice_migrationworkflows_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2alpha

client = bigquery_migration_v2alpha.MigrationServiceClient()


def list_migration_workflows(project_id: str, location_id: str) -> None:
    """Lists BigQuery migration workflows in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The BigQuery migration location (for example, 'us' or
          'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = bigquery_migration_v2alpha.ListMigrationWorkflowsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_migration_workflows(request=request)
        for workflow in page_result:
            print(f"Workflow Name: {workflow.name}")
            print(f"Display Name: {workflow.display_name}")
            print(f"Create Time: {workflow.create_time}")
            print(f"State: {workflow.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list migration workflows for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerymigration_v2alpha_migrationservice_migrationworkflows_list]