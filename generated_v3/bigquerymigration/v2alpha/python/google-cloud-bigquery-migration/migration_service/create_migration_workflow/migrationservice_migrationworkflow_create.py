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

# [START bigquerymigration_v2alpha_migrationservice_migrationworkflow_create]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2alpha


def create_migration_workflow(project_id: str, location_id: str) -> None:
    """Creates a migration workflow in the BigQuery Migration Service.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us').
    """
    client = bigquery_migration_v2alpha.MigrationServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    # BigQuery Migration Service workflows require at least one migration task.
    translation_task_details = bigquery_migration_v2alpha.TranslationTaskDetails(
        input_path="gs://example-bucket/source",
        output_path="gs://example-bucket/target",
        file_encoding=bigquery_migration_v2alpha.TranslationTaskDetails.FileEncoding.UTF_8,
        teradata_options=bigquery_migration_v2alpha.TeradataOptions(),
    )
    migration_task = bigquery_migration_v2alpha.MigrationTask(
        type="Translation_Teradata2BQ",
        translation_task_details=translation_task_details,
    )

    migration_workflow = bigquery_migration_v2alpha.MigrationWorkflow(
        display_name="example-migration-workflow",
        tasks={"example-task": migration_task},
    )

    try:
        response = client.create_migration_workflow(
            parent=parent,
            migration_workflow=migration_workflow,
        )
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create migration workflow in project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerymigration_v2alpha_migrationservice_migrationworkflow_create]