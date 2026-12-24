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

# [START datamigration_v1_datamigrationservice_migrationjob_update]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1
from google.protobuf import field_mask_pb2

client = clouddms_v1.DataMigrationServiceClient()


def update_migration_job(
    project_id: str, location_id: str, migration_job_id: str
) -> None:
    """Updates the display name of an existing Database Migration Service job.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Cloud region of the migration job (for example, us-central1).
        migration_job_id: The ID of the migration job to update.
    """
    job_name = f"projects/{project_id}/locations/{location_id}/migrationJobs/{migration_job_id}"

    migration_job = clouddms_v1.MigrationJob(
        name=job_name,
        display_name="Updated Migration Job",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        operation = client.update_migration_job(
            migration_job=migration_job,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated migration job: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update migration job project_id={project_id} location_id={location_id} migration_job_id={migration_job_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END datamigration_v1_datamigrationservice_migrationjob_update]