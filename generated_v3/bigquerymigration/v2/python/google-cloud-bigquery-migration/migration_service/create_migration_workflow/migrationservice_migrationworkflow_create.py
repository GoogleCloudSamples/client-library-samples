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

# [START bigquerymigration_v2_migrationservice_migrationworkflow_create]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_migration_v2


def create_migration_workflow(project_id: str, location_id: str) -> None:
    """Create a migration workflow in BigQuery Migration Service.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID (for example, "us" or
          "us-central1").
    """
    client = bigquery_migration_v2.MigrationServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    source_dialect = bigquery_migration_v2.Dialect(
        teradata_dialect=bigquery_migration_v2.TeradataDialect(
            mode=bigquery_migration_v2.TeradataDialect.Mode.SQL
        )
    )
    target_dialect = bigquery_migration_v2.Dialect(
        bigquery_dialect=bigquery_migration_v2.BigQueryDialect()
    )
    translation_config = bigquery_migration_v2.TranslationConfigDetails(
        gcs_source_path="gs://example-bucket/source/",
        gcs_target_path="gs://example-bucket/target/",
        source_dialect=source_dialect,
        target_dialect=target_dialect,
    )
    task = bigquery_migration_v2.MigrationTask(
        type_="Translation_Teradata2BQ",
        translation_config_details=translation_config,
    )

    migration_workflow = bigquery_migration_v2.MigrationWorkflow(
        display_name="example-migration-workflow",
        tasks={"example-task": task},
    )

    try:
        response = client.create_migration_workflow(
            parent=parent,
            migration_workflow=migration_workflow,
        )
        print(f"Created migration workflow: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create migration workflow in project '{project_id}' "
            f"location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END bigquerymigration_v2_migrationservice_migrationworkflow_create]